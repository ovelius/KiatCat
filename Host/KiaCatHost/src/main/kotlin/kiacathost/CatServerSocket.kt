package kiacathost

import com.google.protobuf.ByteString
import com.lge.ivi.IVIMessage
import org.slf4j.LoggerFactory
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.lang.IllegalStateException
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.*
import kotlin.collections.HashMap

class CatServerSocket(val serverPort : Int = SERVER_PORT) {
    private lateinit var socketThread : SocketThread
    companion object{
        const val SERVER_PORT = 8899
        var log = LoggerFactory.getLogger(CatServerSocket::class.java)
    }
    private lateinit var serverSocket : ServerSocket
    private val connections = ConcurrentHashMap<String, ConnectionThread>()
    private val listeners = ConcurrentHashMap<String, CopyOnWriteArrayList<MessageListener>>()

    interface MessageListener {
        fun onMessage(message : Messages.BaseCatUpload);
    }

    fun registerListener(catId : String, listener : MessageListener) {
        verifyKey(catId)
        listeners[catId]!!.add(listener)
    }

    fun removeListener(catId : String, listener : MessageListener) : Boolean {
        return listeners[catId]?.remove(listener) != null
    }

    fun verifyKey(catId : String) : ConnectionThread {
        return connections[catId] ?: throw IllegalStateException("No connection to $catId")
    }

    fun sendIVIMessage(catId: String, message : IVIMessage) : String {
        val data = message.compose()
        val msg = Messages.BaseCatDownload.newBuilder()
                .setTransactId(System.currentTimeMillis().toInt())
                .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                        .setId(message.messageID())
                        .setData(ByteString.copyFrom(data)))
                .build()
        return sendRequest(catId, msg, true)
    }

    fun sendPing(catId : String) : String {
        return sendRequest(catId, Messages.BaseCatDownload.newBuilder()
                .setPing(true)
                .setTransactId(System.currentTimeMillis().toInt()).build(), true)
    }

    fun sendRequest(catId : String, request : Messages.BaseCatDownload, waiForReply: Boolean = false) : String {
        check(request.transactId != 0) { "TransactionID required!" }
        val thread = verifyKey(catId)
        if (waiForReply) {
            val queue = LinkedBlockingQueue<String>()
            thread.transactionCallbacks[request.transactId] = queue
            thread.sendRequest(request)
            return queue.poll(10, TimeUnit.SECONDS) ?: return "Timed out waiting for reply!"
        } else {
            thread.sendRequest(request)
        }
        return ""
    }

    fun getAllConnections() : Map<String, ConnectionThread> {
        return HashMap(connections)
    }

    fun init() {
        serverSocket = ServerSocket(serverPort)
        if (!serverSocket.isBound) {
            serverSocket.bind(null)
        }
        log.info("Main socket open at ${serverSocket.inetAddress}")
        socketThread = SocketThread()
        socketThread.start()
    }

    fun getLocalPort() : Int {
        return serverSocket.localPort
    }

    fun destroy() {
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
        val transactionCallbacks = ConcurrentHashMap<Int, BlockingQueue<String>>()

        override fun run() {
            while (running) {
                val message = Messages.BaseCatUpload.parseDelimitedFrom(socket.getInputStream())
                if (message == null) {
                    log.info("Closing connection $this")
                    connections.remove(catId)
                    // TODO: Signal removal.
                    listeners.remove(catId)
                    running = false
                } else {
                    messagesIn++
                    lastMessage = System.currentTimeMillis()
                    if (catId != message.catId && message.catId.isNotEmpty()) {
                        catId = message.catId
                    }
                    if (!connections.containsKey(catId)) {
                        connections[catId] = this
                        listeners[catId] = CopyOnWriteArrayList<MessageListener>()
                    }
                    log.info("Got message $message")
                    for (listener in listeners[catId]!!) {
                        listener.onMessage(message)
                    }
                    transactionCallbacks[message.transactId]?.add(message.errorResponse)
                }
            }
        }

        fun sendRequest(req : Messages.BaseCatDownload) {
            messagesOut++
            req.writeDelimitedTo(socket.getOutputStream())
        }
    }
}