package se.locutus.kiacat

import android.content.Context
import android.content.SharedPreferences
import android.net.wifi.WifiManager
import junit.framework.Assert.assertFalse
import junit.framework.Assert.assertTrue
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.android.controller.ServiceController
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_ADDRESS_KEY
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_PORT_KEY
import se.locutus.kiacat.BackgroundManager.Companion.TIME_DELAY_KEY
import se.locutus.kiacat.BackgroundManager.Companion.WIFI_KEY
import java.io.IOException
import java.lang.Exception
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException

@RunWith(RobolectricTestRunner::class)
class BackgroundManagerTest {
    private lateinit var service : BackgroundManager
    private lateinit var serviceController : ServiceController<BackgroundManager>
    private lateinit var serverSocket : ServerSocket
    private lateinit var prefs : SharedPreferences
    private lateinit var wifiManager : WifiManager
    private val socketThread = SocketThread()

    @Before
    fun createService() {
        serverSocket = ServerSocket()
        serverSocket.bind(null)
        serviceController = Robolectric.buildService(BackgroundManager::class.java)
        service = serviceController.create().get()
        wifiManager =
            service.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        prefs = service.getSharedPreferences(BackgroundManager.PREFS,  Context.MODE_PRIVATE)
        prefs.edit().apply{
            putInt(SERVER_PORT_KEY, serverSocket.localPort)
            putString(SERVER_ADDRESS_KEY, "localhost")
            putLong(TIME_DELAY_KEY, 20)
            apply()
        }
        socketThread.start()
    }

    @After
    fun tearDown() {
        serverSocket.close()
        prefs.edit().clear().apply()
        serviceController.destroy()
    }

    @Test
    fun testCreateServerConnectionAndReconnect() {
        serviceController.startCommand(0,0)
        waitFor(100) { socketThread.hasConnection() }
        assertTrue(socketThread.hasConnection())
        socketThread.closeConnection()
        waitFor(10) { !socketThread.hasConnection() }
        assertFalse(socketThread.hasConnection())
        // We reconnect again!
        waitFor(100) { socketThread.hasConnection() }
        assertTrue(socketThread.hasConnection())
    }

    @Test
    fun testEnabledWifi() {
        prefs.edit().putBoolean(WIFI_KEY, true).commit()
        wifiManager.isWifiEnabled = false
        serviceController.startCommand(0, 0)
        waitFor(100) { wifiManager.isWifiEnabled }
    }

    private fun waitFor(millis : Long, condition : () -> Boolean) {
        val giveUpTime = System.currentTimeMillis() + millis
        while (true) {
            if (condition()) {
                break
            }
            Thread.sleep(1)
            if (System.currentTimeMillis() > giveUpTime) {
                assertTrue("Failed to wait for $condition in $millis",false)
                break
            }
        }
    }

    inner class SocketThread : Thread("TestSocketThread") {
        var byteReadCounter = 0
        var connection : Socket? = null

        fun hasConnection() : Boolean {
          return connection?.isConnected == true
        }

        fun closeConnection() {
            connection?.close()
        }

        override fun run() {
            while (!serverSocket.isClosed) {
                try {
                    connection = serverSocket.accept()
                } catch (e : SocketException) {
                    break
                }
                byteReadCounter = 0
                if (connection != null) {
                    while (true) {
                        try {
                            val bytes = connection?.getInputStream()?.readBytes()
                            if (bytes == null || bytes.isEmpty()) {
                                break
                            }
                            byteReadCounter += bytes.size
                        } catch (e : IOException) {
                            break
                        }
                    }
                    connection = null
                }
            }
        }
    }
}