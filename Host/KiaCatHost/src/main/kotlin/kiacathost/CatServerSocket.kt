package kiacathost

import org.slf4j.LoggerFactory
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.ConcurrentHashMap


class CatServerSocket(val serverPort : Int = SERVER_PORT) {
    private lateinit var socketThread : SocketThread
    companion object{
        const val SERVER_PORT = 8899
        var log = LoggerFactory.getLogger(CatServerSocket::class.java)
    }
    private lateinit var serverSocket : ServerSocket
    private val connections : ConcurrentHashMap<String, Socket>()

    fun init() {
        serverSocket = ServerSocket(serverPort)
        if (!serverSocket.isBound) {
            serverSocket.bind(null)
        }
        log.info("Main socket open at ${serverSocket.inetAddress}")
        socketThread = SocketThread()
        socketThread.start()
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

    inner class ConnectionThread(val socket : Socket, val hostname : String) : Thread("ConnectionThread[$hostname]") {
        var catId : String = ""
        override fun run() {
            val message = Messages.BaseCatResponse.parseDelimitedFrom(socket.getInputStream())
            if (catId == message.catId && message.catId.isNotEmpty()) {
                catId = message.catId
            }
            if (!connections.containsKey(catId)) {
                connections[catId] = socket
            }
            log.info("Got message $message")
            // TODO: Trigger handlers etc.
        }
    }
}