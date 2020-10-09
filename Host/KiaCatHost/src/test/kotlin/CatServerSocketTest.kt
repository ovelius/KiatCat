package kiacathost

import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.notNullValue
import org.junit.After
import org.junit.Assert
import org.junit.Assert.assertThat
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import se.locutus.kiacat.proto.Messages
import java.net.Socket

class CatServerSocketTest {

    val KAT_ID = "good_cat"
    private lateinit var socket : CatServerSocket;
    private lateinit var clientSocket : Socket;

    @Before
    fun setup() {
        socket = CatServerSocket(0)
        socket.init()
    }

    @After
    fun after() {
        socket.destroy()
    }

    @Test
    fun testCreateSocket() {
        assertThat(socket, notNullValue())
    }

    private fun connectClientSocket() {
        clientSocket = Socket("localhost", socket.getLocalPort())
        waitFor(200) { clientSocket.isConnected}
    }

    @Test
    fun testCreateConnectionDestroyConnection() {
        connectClientSocket()
        val msg = Messages.BaseCatUpload.newBuilder()
                .setCatId(KAT_ID).build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())

        waitFor(200) { socket.getAllConnections().isNotEmpty()}

        assertTrue(socket.getAllConnections().containsKey(KAT_ID))

        clientSocket.close()
        waitFor(200) { socket.getAllConnections().isEmpty()}
    }

    @Test
    fun testPreserveHeader() {
        connectClientSocket()
        val msg = Messages.BaseCatUpload.newBuilder()
                .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(11))
                .setCatId(KAT_ID).build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())

        waitFor(200) { socket.getAllConnections().isNotEmpty()}

        assertTrue(socket.getAllConnections().containsKey(KAT_ID))

        waitFor(200) { socket.getAllConnections()[KAT_ID]?.lastHeader != null }
        assertThat(socket.getAllConnections()[KAT_ID]?.lastHeader, notNullValue())
    }

    @Test
    fun testCreateTwoSockets() {
        val clientSocket1 = Socket("localhost", socket.getLocalPort())
        waitFor(200) { clientSocket1.isConnected}

        val clientSocket2 = Socket("localhost", socket.getLocalPort())
        waitFor(200) { clientSocket2.isConnected}

        val msg = Messages.BaseCatUpload.newBuilder().setCatId(KAT_ID).build()
        msg.writeDelimitedTo(clientSocket1.getOutputStream())

        waitFor(200) { socket.getAllConnections().isNotEmpty()}

        var clientConnection = socket.getAllConnections()[KAT_ID]
        assertThat(clientConnection!!.remotePort(), `is`(clientSocket1.localPort))

        msg.writeDelimitedTo(clientSocket2.getOutputStream())
        // This closes the first connection.
        waitFor(200) { clientSocket1.getInputStream().read() != 0 }

        // Second connection now the active one :)
        waitFor(200) { socket.getAllConnections().isNotEmpty() }
        clientConnection = socket.getAllConnections()[KAT_ID]
        assertThat(clientConnection!!.remotePort(), `is`(clientSocket2.localPort))
    }

    @Test
    fun testListenForMessages() {
        connectClientSocket()

        val msg = Messages.BaseCatUpload.newBuilder().setCatId(KAT_ID).build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())

        waitFor(200) { socket.getAllConnections().isNotEmpty()}

        var request : Messages.BaseCatUpload? = null
        val listener = object : CatServerSocket.MessageListener {
            override fun onMessage(message: Messages.BaseCatUpload) {
                request = message
            }
        }
        socket.registerListener(KAT_ID, listener)

        msg.writeDelimitedTo(clientSocket.getOutputStream())
        waitFor(200) { request != null }
        assertThat(request, `is`(msg))

        assertTrue(socket.removeListener(KAT_ID))
    }


}