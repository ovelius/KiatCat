package kiacathost

import com.google.protobuf.ByteString
import junit.framework.Assert.assertEquals
import org.hamcrest.CoreMatchers
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import se.locutus.kiacat.proto.Messages
import java.net.Socket

class GlobalMessageSinkTest {

    val KAT_ID = "good_cat"
    private lateinit var socket : SocketInterface
    private lateinit var clientSocket : Socket
    private lateinit var sink : GlobalMessageSink

    @Before
    fun setup() {
        socket = CatServerSocket(0)
        socket.init()
        sink = socket.getMessageSink()
        clientSocket = Socket("localhost", socket.getLocalPort())
        waitFor(200) { clientSocket.isConnected}
        val msg = Messages.BaseCatUpload.newBuilder().setCatId(KAT_ID).build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())
        waitFor(200) { socket.getAllConnections().isNotEmpty()}
    }

    @After
    fun after() {
        socket.destroy()
    }

    private fun writeIviResponse(ivi : Messages.RawIVIMessage.Builder) {
        val msg = Messages.BaseCatUpload.newBuilder()
                .setCatId(KAT_ID)
                .setListenerMessage(ivi)
                .build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())
    }

    @Test
    fun testBaseSink() {
        val rawMessage = Messages.RawIVIMessage.newBuilder()
                .setListenerId("abc")
                .setListenerIdBytes(ByteString.copyFromUtf8("aaa"))
                .setId(123)
        writeIviResponse(rawMessage)
        waitFor(300) { sink.getMessages(KAT_ID).isNotEmpty()}

        val messages = sink.getMessages(KAT_ID)
        assertThat(messages.size, `is`(1))
        assertThat(messages[0].message, `is`(rawMessage.build()))
    }

    @Test
    fun testActiveListeners() {
        val msg = Messages.BaseCatUpload.newBuilder()
                .setCatId(KAT_ID)
                .addActiveListeners(Messages.ActiveListener.newBuilder()
                        .setListenerId("a")
                        .addMessageIds(1)
                        .addMessageIds(2))
                .addActiveListeners(Messages.ActiveListener.newBuilder()
                        .setListenerId("b")
                        .addMessageIds(3)
                        .addMessageIds(4))
                .build()
        msg.writeDelimitedTo(clientSocket.getOutputStream())
        waitFor(300) { sink.getListeners(KAT_ID).isNotEmpty()}

        val expectedListeners = hashMapOf("a" to hashSetOf(1, 2), "b" to hashSetOf(3, 4))
        val listeners = sink.getListeners(KAT_ID)
        assertEquals(listeners, expectedListeners)
        assertEquals(sink.getAllMessagesListenedTo(KAT_ID), hashSetOf(1, 2, 3, 4))
    }
}