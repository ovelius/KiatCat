package kiacathost

import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.notNullValue
import org.junit.After
import org.junit.Assert.assertThat
import org.junit.Before
import org.junit.Test

class CatServerSocketTest {

    private lateinit var socket : CatServerSocket;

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
}