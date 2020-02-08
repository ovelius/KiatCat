package se.locutus.kiacat

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import android.os.IBinder
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.lang.Exception
import java.net.Socket
import java.util.*
import java.util.logging.Level
import java.util.logging.Logger

class BackgroundManager : Service() {
    companion object{
        const val PREFS = "default"
        const val WIFI_KEY = "wifi_key"
        const val SERVER_ADDRESS_KEY = "server_address"
        const val SERVER_PORT_KEY = "server_port"
        const val FILE_LOGGER_KEY = "use_file_logger"
        const val TIME_DELAY_KEY = "time_delay"
        const val KAT_ID_KEY = "kat_id_key"

        const val DEFAULT_SERVER_ADDRESS = "anka.locutus.se"
        const val DEFAULT_TIME_DELAY = 10000L
        const val DEFAULT_SERVER_PORT = 445

        val LOG = Logger.getLogger(BackgroundManager::class.java.name)
    }
    private val timer = Timer()
    private var timerTask : TimerTask? = null
    private var socketThread : SocketThread? = null
    private var apkVersion : Int = 0
    private var catId = ""
    private lateinit var prefs : SharedPreferences

    override fun onCreate() {
        prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        catId = getOrCreateKatId()
        apkVersion = packageManager.getPackageInfo(packageName, 0).versionCode
        Log("Service created :)")
    }

    private fun getOrCreateKatId() : String {
        if (!prefs.contains(KAT_ID_KEY)) {
            val id = Random().nextLong().toString()
            prefs.edit().putString(KAT_ID_KEY, id).apply()
        }
        return prefs.getString(KAT_ID_KEY, "")!!
    }

    override fun onDestroy() {
        cancelSafe()
    }

    private fun checkWifi(){
        if (!prefs.getBoolean(WIFI_KEY, false)) {
            return
        }
        Log("Service Looper running")
        val wifiManager = this.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
        if (wifiManager == null) {
            Log("No wifi manager :/")
        } else {
            FileLogger.logToFile("Wifi state ${wifiManager.isWifiEnabled}")
            if (!wifiManager.isWifiEnabled) {
                wifiManager.isWifiEnabled = true
                Log("Enabled wifi :)")
            }
        }
    }

    private fun hasInternetConnection() : Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        return cm.activeNetworkInfo?.isConnected == true
    }

    private fun checkServerConnection() {
        if (socketThread?.isSocketHealthy() != true) {
            if (hasInternetConnection()) {
                Log("Server connection unhealthy, restarting")
                // TODO: Check network status before connect?
                socketThread = SocketThread().apply {
                    start()
                }
            }
        }
    }

    private inner class SocketThread : Thread("KiaCatNetworkThread") {

        private fun createHeader() : Messages.CatHeader.Builder {
            return Messages.CatHeader.newBuilder()
                .setApkVersion(apkVersion)
        }

        private fun sendHello() {
            val response =
                Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setCatId(catId)
                    .build()
            response.writeDelimitedTo(serverConnection.getOutputStream())
        }

        private lateinit var serverConnection : Socket
        var running = false
        override fun run() {
            val address = prefs.getString(SERVER_ADDRESS_KEY, DEFAULT_SERVER_ADDRESS)
            val port = prefs.getInt(SERVER_PORT_KEY, DEFAULT_SERVER_PORT)
            Log("Connecting to $address:$port")
            try {
                serverConnection = Socket(address, port)
                serverConnection.keepAlive = true
            } catch (e: IOException) {
                Log("Failed to connect to $address : ${e.message}")
                return
            }
            Log("Connected to $address:$port")
            sendHello()
            running = true
            while (running) {
                try {
                    val request = Messages.BaseCatDownload.parseDelimitedFrom(serverConnection.getInputStream())
                    if (request == null) {
                        Log("Failed to read request")
                        running = false
                    } else {
                        Log("Got request $request")
                        // TODO: Trigger some handler ?
                        val response =
                            Messages.BaseCatUpload.newBuilder()
                                .setCatHeader(createHeader())
                                .setPingId(request.pingId).build()
                        response.writeDelimitedTo(serverConnection.getOutputStream())
                    }
                } catch (e: IOException) {
                    Log("Socket IO ${e.message} error. Recycling socket.")
                    recycleSocket()
                }
            }
        }

        fun isSocketHealthy() : Boolean {
            return (running && serverConnection.isConnected && !serverConnection.isClosed)
        }

        private fun recycleSocket() {
            try {
                serverConnection.close()
            } catch (ignore : Exception) {

            }
            running = false
        }
    }

    private fun cancelSafe() {
        timerTask?.cancel()
        timerTask = null
        socketThread?.running = false
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (timerTask == null) {
            timerTask = object : TimerTask() {
                override fun run() {
                    checkWifi()
                    checkServerConnection()
                }
            }
            val delay = prefs.getLong(TIME_DELAY_KEY, DEFAULT_TIME_DELAY)
            timer.scheduleAtFixedRate(timerTask, delay, delay)
            Log("Scheduled new timer task at $delay millis")
        }
        return START_STICKY
    }

    fun Log(msg : String) {
        Log(Level.INFO, msg)
    }

    fun Log(level : Level, msg : String) {
        if (prefs.getBoolean(FILE_LOGGER_KEY, false)) {
            FileLogger.logToFile(msg)
        } else {
            LOG.log(level, msg)
        }
    }

    override fun onBind(intent: Intent): IBinder {
        TODO("Return the communication channel to the service.")
    }
}
