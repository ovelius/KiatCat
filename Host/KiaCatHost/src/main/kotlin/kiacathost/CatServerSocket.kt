package kiacathost

import com.google.protobuf.ByteString
import com.lge.ivi.IVIMessage
import org.codehaus.groovy.runtime.InvokerHelper;
import org.slf4j.LoggerFactory
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.lang.IllegalStateException
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.*
import kotlin.collections.HashMap

class CatServerSocket(val serverPort : Int = SERVER_PORT) : SocketInterface {
    private lateinit var socketThread : SocketThread
    companion object{
        const val SERVER_PORT = 8899
        var log = LoggerFactory.getLogger(CatServerSocket::class.java)
    }
    private lateinit var serverSocket : ServerSocket
    private val connections = ConcurrentHashMap<String, ConnectionThread>()
    private val listeners = ConcurrentHashMap<String, MessageListener>()
    private val messageSink = GlobalMessageSink()

    interface MessageListener {
        fun onMessage(message : Messages.BaseCatUpload);
    }

    fun registerListener(catId : String, listener : MessageListener) {
        verifyKey(catId)
        listeners[catId] = listener
    }

    fun removeListener(catId : String) : Boolean {
        return listeners.remove(catId) != null
    }

    private fun verifyKey(catId : String) : ConnectionThread {
        return connections[catId] ?: throw IllegalStateException("No connection to $catId")
    }

    override fun sendIVIMessage(catId: String, message : IVIMessage, useTMU : Boolean) : Messages.BaseCatUpload? {
        val data = message.compose()
        val msg = Messages.BaseCatDownload.newBuilder()
                .setTransactId(System.currentTimeMillis().toInt())
                .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                        .setUseTmu(useTMU)
                        .setId(message.messageID()))
        if (data != null) {
            msg.rawIviMessageBuilder.data = ByteString.copyFrom(data)
        }
        return sendRequest(catId, msg.build(), true)
    }

    override fun sendPing(catId : String) : Messages.BaseCatUpload? {
        return sendRequest(catId, Messages.BaseCatDownload.newBuilder()
                .setPing(true)
                .setTransactId(System.currentTimeMillis().toInt()).build(), true)
    }

    override fun sendRequest(catId : String, request : Messages.BaseCatDownload, waiForReply: Boolean) : Messages.BaseCatUpload? {
        return sendRequestTimeout(catId, request, waiForReply, 8000)
    }
    override fun sendRequestTimeout(catId : String, request : Messages.BaseCatDownload, waiForReply: Boolean, timeoutMillis : Long) : Messages.BaseCatUpload? {
        check(request.transactId != 0) { "TransactionID required!" }
        val thread = verifyKey(catId)
        if (waiForReply) {
            val queue = LinkedBlockingQueue<Messages.BaseCatUpload>()
            thread.transactionCallbacks[request.transactId] = queue
            thread.sendRequest(request)
            return queue.poll(timeoutMillis, TimeUnit.MILLISECONDS) ?: return errorResponse("Timed out waiting for reply!")
        } else {
            thread.sendRequest(request)
        }
        return null
    }

    override fun getAllConnections() : Map<String, ConnectionThread> {
        return HashMap(connections)
    }

    override fun hasConnectionTo(catId : String) : Boolean {
        return connections.containsKey(catId)
    }

    override fun init() {
        serverSocket = ServerSocket(serverPort)
        if (!serverSocket.isBound) {
            serverSocket.bind(null)
        }
        log.info("Main socket open at ${serverSocket.inetAddress}")
        socketThread = SocketThread()
        socketThread.start()
    }

    override fun getLocalPort() : Int {
        return serverSocket.localPort
    }

    override fun destroy() {
        log.info("Killing main socket")
        serverSocket.close()
        socketThread.running = false
    }

    inner class SocketThread : Thread("CatSocketThread") {
        var running = true;
        override fun run() {
            while (running && !serverSocket.isClosed) {
                try {
                    val connection = serverSocket.accept()
                    ConnectionThread(connection, connection.remoteSocketAddress.toString()).start()
                } catch (e : IOException) {
                    log.warn("Socket IO error ${e}")
                }
            }
        }
    }

    inner class ConnectionThread(val socket : Socket, val hostname : String, val connectedAt : Long = System.currentTimeMillis()) : Thread("ConnectionThread[$hostname]") {
        var running = true
        var catId : String = ""
        var messagesIn = 0
        var messagesOut = 0
        var lastMessage = System.currentTimeMillis()
        var lastProtoMessage : Messages.BaseCatUpload? = null
        val transactionCallbacks = ConcurrentHashMap<Int, BlockingQueue<Messages.BaseCatUpload>>()

        fun remotePort() : Int {
            return socket.port
        }

        override fun run() {
            socket.keepAlive = true
            while (running) {
                try {
                    val message = Messages.BaseCatUpload.parseDelimitedFrom(socket.getInputStream())
                    if (message == null) {
                        close()
                    } else {
                        messagesIn++
                        lastMessage = System.currentTimeMillis()
                        if (catId != message.catId && message.catId.isNotEmpty()) {
                            catId = message.catId
                        }
                        val existing = connections[catId]
                        if (catId.isNotEmpty() && existing != this) {
                            // Close any existing connection with the same ID.
                            existing?.close()
                            connections[catId] = this

                            Thread {
                                try {
                                    // Ugly reflection :)
                                    InvokerHelper.invokeMethod(Class.forName("kiacathost.KiaCatController"),
                                            "reportOpenConnection", message)
                                } catch (e : Exception) {
                                    log.error("Failed to report new connection!", e)
                                }

                                try {
                                    InvokerHelper.invokeMethod(Class.forName("kiacathost.CatService"),
                                            "deliverPendingMessagesStatic", catId)
                                } catch (e: Exception) {
                                    log.error("Failed to deliver pending messages!", e)
                                }
                            }.start()
                        }
                        // Store battery percentage.
                        if (message.chargeData.batteryPercent != 0 && message.chargeData.batteryPercent != 127)  {
                            reflectToGrails(message, "reportChargeData")
                        }
                        // Store last known settings
                        if (message.hasSettingsResponse())  {
                            reflectToGrails(message, "reportLastSettings")
                        }
                        log.info("Got message $message")
                        lastProtoMessage = message
                        messageSink.messageTo(catId, message)
                        listeners[catId]?.onMessage(message)
                        transactionCallbacks[message.transactId]?.add(message)
                    }
                } catch (e : IOException) {
                    log.warn("Socket error", e)
                    running = false
                }
            }

            // We're getting shutdown here.
            if (lastProtoMessage != null)  {
                reflectToGrails(lastProtoMessage!!, "reportLastHeader")
            }
        }

        fun reflectToGrails(msg : Messages.BaseCatUpload, methodName : String) {
            try {
                // Ugly reflection, again :)
                val arg = arrayOf(catId, msg)
                InvokerHelper.invokeMethod(Class.forName("kiacathost.CatStatusController"),
                        methodName, arg)
            } catch (e : Exception) {
                log.error("Failed to execute ${methodName}", e)
            }
        }

        override fun toString() : String {
            return "ConnectionThread [${socket.inetAddress}:${socket.port}]"
        }

        fun close() {
            running = false
            log.info("Closing connection $this")
            val existing = connections.remove(catId)
            // Race?
            if (existing != null && existing != this) {
                log.warn("A new connection with same ID already exists..")
                connections[catId] = existing
            }
            // TODO: Signal removal.
            listeners.remove(catId)
            try {
                socket.close()
            } catch (e : IOException) {
                log.warn("Socket error during close", e)
            }
        }

        fun sendRequest(req : Messages.BaseCatDownload) {
            messagesOut++
            try {
                req.writeDelimitedTo(socket.getOutputStream())
            } catch (e : java.net.SocketException) {
                close()
                throw e
            }
        }
    }

    public override fun getMessageSink() : GlobalMessageSink {
        return messageSink
    }
}