package se.locutus.kiacat

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.Looper
import com.google.protobuf.ByteString
import com.lge.ivi.IVIMessageFactory
import com.lge.ivi.IVIMessageManager
import com.lge.ivi.OnIVIMessageListener
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.utils.ChargeLimitUtils
import se.locutus.kiacat.FileLogger.Companion.readLog
import se.locutus.kiacat.Util.Companion.downloadAndInstallPackage
import se.locutus.kiacat.Util.Companion.formatStackTrace
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.lang.Exception
import java.net.Socket
import java.util.*
import java.util.logging.Level
import java.util.logging.Logger
import kotlin.collections.HashMap

class BackgroundManager : Service() {
    companion object{
        const val PREFS = "default"
        const val WIFI_KEY = "wifi_key"
        const val SERVER_ADDRESS_KEY = "server_address"
        const val SERVER_PORT_KEY = "server_port"
        const val FILE_LOGGER_KEY = "use_file_logger"
        const val TIME_DELAY_KEY = "time_delay"
        const val FAST_TIME_DELAY_KEY = "fast_time_delay"
        const val KAT_ID_KEY = "kat_id_key"

        const val DEFAULT_SERVER_ADDRESS = "anka.locutus.se"
        const val DEFAULT_TIME_DELAY = 10000L
        const val DEFAULT_FAST_TIME_DELAY = 1000L
        const val DEFAULT_SERVER_PORT = 445

        val LOG = Logger.getLogger(BackgroundManager::class.java.name)
    }
    private val timer = Timer()
    private var timerTask : TimerTask? = null
    private var socketThread : SocketThread? = null
    private var apkVersion : Int = 0
    private var catId = ""
    private lateinit var prefs : SharedPreferences
    private val handler = Handler(Looper.getMainLooper())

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
        try {
            val wifiManager =
                this.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
            if (wifiManager == null) {
                Log("No wifi manager :/")
            } else {
                if (!wifiManager.isWifiEnabled && prefs.getBoolean(WIFI_KEY, false)) {
                    wifiManager.isWifiEnabled = true
                    Log("Enabled wifi :)")
                }
            }
        } catch (e : Exception) {
            Log("Failed to enable wifi ${e.message} - ${e.stackTrace}")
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

    inner class SocketThread : Thread("KiaCatNetworkThread") {

        private lateinit var mHandler : Handler
        val callbackHandler = HandlerThread("ListenerHandler", NORM_PRIORITY)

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
            callbackHandler.start()
            mHandler = Handler(callbackHandler.looper)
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
                        if (request.ping) {
                            val response =
                                Messages.BaseCatUpload.newBuilder()
                                    .setCatHeader(createHeader())
                                    .setPingResponse(true)
                                    .setTransactId(request.transactId)
                                    .build()
                            response.writeDelimitedTo(serverConnection.getOutputStream())
                        } else {
                            Log("Handling $request")
                            try {
                                if (!handleMessage(request)) {
                                    Logw("Unable to handle message $request")
                                    errorReply(request.transactId, "Unable to handle message $request")
                                }
                            } catch (e: Exception) {
                                // Be super defensive here.
                                Logw("Exception handling message $e : ${formatStackTrace(e.stackTrace)}")
                                errorReply(request.transactId,
                                    "Failed to handle message $e trace: ${formatStackTrace(e.stackTrace)}")
                            }
                        }
                    }
                } catch (e: IOException) {
                    Log("Socket IO ${e.message} error.")
                    running = false
                }
            }
            recycleSocket()
            maybeFastReconnect()
        }

        fun errorReply(transId : Int, msg : String) {
            val response =
                Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setTransactId(transId)
                    .setErrorResponse(msg)
                    .build()
            try {
                response.writeDelimitedTo(serverConnection.getOutputStream())
            } catch (e : Exception) {
                // Super defensive!
                Logw("Failed to send error reply: $e ${formatStackTrace(e.stackTrace)}")
            }
        }

        fun goodReply(transId: Int) {
            val response =
                Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setTransactId(transId)
                    .setErrorResponse("")
                    .build()
            sendReply(response)
        }

        fun sendReply(msg : Messages.BaseCatUpload) {
            try {
                msg.writeDelimitedTo(serverConnection.getOutputStream())
            } catch (e : Exception) {
                // Super defensive!
                Logw("Failed to send reply: $e ${formatStackTrace(e.stackTrace)}")
            }
        }

        fun handleMessage(msg : Messages.BaseCatDownload) : Boolean {
            if (msg.rawIviMessage.id != 0) {
                val message = IVIMessageFactory.getInstance(msg.rawIviMessage.id)
                val data = msg.rawIviMessage.data.toByteArray()
                if (message == null) {
                    Logw("Received unknown IVIMessage ${msg.rawIviMessage.id}")
                    errorReply(msg.transactId, "Unknown IVIMessage  ${msg.rawIviMessage.id}")
                } else if (!message.parse(data, data.size)) {
                    Logw("Received malformed IVIMessage ${msg.rawIviMessage}")
                    errorReply(msg.transactId, "Message ${message.javaClass} failed to parse ${data.size} bytes")
                } else {
                    val manager = IVIMessageManager.getInstance(this@BackgroundManager)
                    manager.send(message)
                    goodReply(msg.transactId)
                }
                return true
            }
            if (msg.apkUpdate.url.isNotEmpty()) {
                Log("Attempting to download APK update")
                try {
                    Thread {
                        try {
                            downloadAndInstallPackage(this@BackgroundManager, msg.apkUpdate.url)
                        } catch (e : Exception) {
                            e.printStackTrace()
                            Logw("Background updater thread failed with ${e}:${e.message}")
                        }
                    }.start()
                    goodReply(msg.transactId)
                } catch (e : Exception) {
                    errorReply(msg.transactId, "Upgrade failed: ${e.message} : ${formatStackTrace(e.stackTrace)}")
                }
                return true
            }
            if (msg.queryIviMessage != 0) {
                val manager = IVIMessageManager.getInstance(this@BackgroundManager)
                val iviMessage = manager.getLastMessage(msg.queryIviMessage)
                val response =
                    Messages.BaseCatUpload.newBuilder()
                        .setCatHeader(createHeader())
                        .setTransactId(msg.transactId)
                        .setQueryResponse(Messages.RawIVIMessage.newBuilder()
                            .setId(iviMessage.messageID()))
                val data = iviMessage.compose()
                if (data != null) {
                    response.queryResponseBuilder.data = ByteString.copyFrom(data)
                }
                sendReply(response.build())
                return true

            }
            if (msg.askChargeData) {
                val manager = GreenCarManager.getInstance(this@BackgroundManager)
                val bmsData = ChargeLimitUtils.getChargeLimitBMSData(this@BackgroundManager)
                val response =
                    Messages.BaseCatUpload.newBuilder()
                        .setCatHeader(createHeader())
                        .setTransactId(msg.transactId)
                        .setChargeData(Messages.ChargeData.newBuilder()
                            .setDcPercent(bmsData.fast)
                            .setBatteryPercent(manager.batteryChargePersent)
                            .setAcPercent(bmsData.normal))
                sendReply(response.build())
                return true
            }
            if (msg.askFileLog) {
                val log = readLog()
                val response =
                    Messages.BaseCatUpload.newBuilder()
                        .setCatHeader(createHeader())
                        .setTransactId(msg.transactId)
                        .setFileLog(log)
                sendReply(response.build())
                return true
            }
            if (msg.listenForMessages.listenerId.isNotEmpty()) {
                return handleMessageListenerRequest(msg)
            }
            return false
        }

        val messageListeners = HashMap<String, RemoteIviMessageListener>()

        fun handleMessageListenerRequest(msg : Messages.BaseCatDownload) : Boolean {
            val listenMsg = msg.listenForMessages
            val manager = IVIMessageManager.getInstance(
                this@BackgroundManager)

            if (listenMsg.stopListener) {
                val listener = messageListeners.remove(listenMsg.listenerId)
                if (listener != null) {
                    manager.unregisterIVIMessageListener(listener)
                }
            } else {
                val listener = RemoteIviMessageListener(listenMsg.listenerId, this)
                manager.registerIVIMessageListener(listenMsg.messageIdsList.toIntArray(), listener)
                messageListeners[listenMsg.listenerId] = listener
            }
            goodReply(msg.transactId)
            return true
        }


        fun isSocketHealthy() : Boolean {
            return (running && serverConnection.isConnected && !serverConnection.isClosed)
        }

        private fun recycleSocket() {
            Log("Recycling socket. Have ${messageListeners.size} listeners.")
            running = false
            try {
                serverConnection.close()
            } catch (ignore : Exception) {

            }
            try {
                val manager = IVIMessageManager.getInstance(
                    this@BackgroundManager
                )
                for (listener in messageListeners.values) {
                    manager.unregisterIVIMessageListener(listener)
                }
            } catch (ignore : Exception) {

            }
            try {
                callbackHandler.quit()
            } catch (ignore : Exception) {

            }
        }

        inner class RemoteIviMessageListener(val listenerId : String, val thread : SocketThread) : OnIVIMessageListener() {
            override fun onIVIRawMessage(cmd: Int, data: ByteArray?, len: Int) {
                Log("onIVIRawMessage ${cmd} ${callbackHandler} ${callbackHandler.isAlive} ${callbackHandler.state}")
                mHandler.post {
                    Log("onIVIRawMessage ${cmd} OOGA")
                    val iviMessage = Messages.RawIVIMessage.newBuilder()
                        .setListenerId(listenerId)
                        .setId(cmd)
                    if (data != null) {
                        iviMessage.setData(ByteString.copyFrom(data))
                    }
                    val msg = Messages.BaseCatUpload.newBuilder()
                        .setCatHeader(createHeader())
                        .setTransactId(listenerId.hashCode())
                        .setListenerMessage(iviMessage)
                        .build()
                    thread.sendReply(msg)
                }
                Thread.sleep(200)
                Log("onIVIRawMessage ${cmd} ${callbackHandler} ${callbackHandler.isAlive} ${callbackHandler.state} ")
                // mHandler.
            }

        }
    }

    private fun cancelSafe() {
        timerTask?.cancel()
        timerTask = null
        socketThread?.running = false
    }

    private fun initialRunDelay() : Long {
        if (hasInternetConnection()) {
            return prefs.getLong(FAST_TIME_DELAY_KEY, DEFAULT_FAST_TIME_DELAY)
        }
        return prefs.getLong(TIME_DELAY_KEY, DEFAULT_TIME_DELAY)
    }

    private fun maybeFastReconnect() {
        if (hasInternetConnection()) {
            handler.post {
                Log("Doing fast reconnect...")
                cancelSafe()
                scheduleTimer()
            }
        }
    }

    private fun scheduleTimer() {
        if (timerTask == null) {
            timerTask = object : TimerTask() {
                override fun run() {
                    checkWifi()
                    checkServerConnection()
                }
            }
            val delay = prefs.getLong(TIME_DELAY_KEY, DEFAULT_TIME_DELAY)
            val initialDelay = initialRunDelay()
            timer.scheduleAtFixedRate(timerTask, initialDelay, delay)
            Log("Scheduled new timer task at initial $initialDelay with interval $delay millis")
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        scheduleTimer()
        return START_STICKY
    }

    fun Log(msg : String) {
        Log(Level.INFO, msg)
    }

    fun Logw(msg : String) {
        Log(Level.WARNING, msg)
    }

    fun Log(level : Level, msg : String) {
        if (prefs.getBoolean(FILE_LOGGER_KEY, false)) {
            if (level == Level.WARNING) {
                FileLogger.logToFile("WARNING: $msg")
            } else {
                FileLogger.logToFile(msg)
            }
        } else {
            LOG.log(level, msg)
        }
    }

    fun getInternalLooperForTest() : Looper {
        return socketThread!!.callbackHandler.looper
    }

    override fun onBind(intent: Intent): IBinder {
        TODO("Return the communication channel to the service.")
    }
}
