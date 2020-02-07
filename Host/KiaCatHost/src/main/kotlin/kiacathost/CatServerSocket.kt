package kiacathost

import org.slf4j.LoggerFactory
import java.net.ServerSocket


class CatServerSocket() {
    companion object{
        const val SERVER_PORT = 8899
        var log = LoggerFactory.getLogger(CatServerSocket::class.java)
    }
    private lateinit var serverSocket : ServerSocket

    fun init() {
        serverSocket = ServerSocket(SERVER_PORT)
        log.info("Main socket open at ${serverSocket.inetAddress}")
    }

    fun destroy() {
        log.info("Killing main socket")
        serverSocket.close()
    }

}