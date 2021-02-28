package se.locutus.kiacat

import android.Manifest
import android.app.Service
import android.content.*
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.wifi.WifiManager
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.support.v4.app.ActivityCompat
import se.locutus.kiacat.proto.Messages
import java.lang.Exception
import android.util.Base64
import com.lge.ivi.IVIMessageManager
import com.lge.ivi.eIVIMessage
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.Tele.TeleUtils
import com.lge.ivi.greencar.utils.SendHuMessageUtils
import com.lge.ivi.message.AskCarIf
import com.lge.ivi.message.HuGwE00
import se.locutus.kiacat.NetworkSocketThread.Companion.createChargeData
import java.lang.IllegalArgumentException
import java.lang.RuntimeException
import java.util.*
import java.util.logging.Level
import java.util.logging.Logger

//    ModeManager.getInstance(this).setKeepAlive(true); ?
class BackgroundManager : Service() {
    companion object{
        const val PREFS = "default"
        const val SERVER_ADDRESS_KEY = "server_address"
        const val SERVER_PORT_KEY = "server_port"
        const val ACCOUNT_ID_KEY = "account_id"
        const val FILE_LOGGER_KEY = "use_file_logger"
        const val BATTERY_CHECK_KEY = "battery_check_key"
        const val BATTERY_OFFLINE_CHECK_KEY = "battery_check_key"

        const val LISTEN_BATTERY_CHARGE = "listen_battery_charge"
        const val SET_KEEP_ALIVE = "set_keep_alive"

        const val TIME_DELAY_KEY = "time_delay"
        const val FAST_TIME_DELAY_KEY = "fast_time_delay"
        const val KAT_ID_KEY = "kat_id_key"

        const val LAST_BAT_DATA_SENT_KEY = "last_bat_data_sent_key"
        const val LAST_BAT_DATA_STORED_KEY = "last_bat_data_stored_key"
        const val PENDING_BAT_DATA_KEY = "pending_bat_data_stored_key"
        const val HAS_PENDING_BAT_DATA_KEY = "has_pending_bat_data_stored_key"

        const val LISTEN_FOR_EVENTS = "listen_for_events"
        const val REGISTER_SHUTDOWN_RECEIVE = "register_shutdown_receiver"
        const val SEND_LOCATION_IN_HEADER = "send_location_in_header"

        const val MUTE_KEY_POPUP = "mute_key_popup"

        const val DEFAULT_SERVER_ADDRESS = "anka.locutus.se"
        const val DEFAULT_TIME_DELAY = 10000L
        const val DEFAULT_FAST_TIME_DELAY = 1000L
        const val DEFAULT_SERVER_PORT = 445

        const val ACTION_PREPARE_SYSTEM_OFF = "com.lge.ivi.action.PREPARE_SYSTEM_OFF"

        val LOG = Logger.getLogger(BackgroundManager::class.java.name)


        fun getOrCreateKatId(prefs : SharedPreferences) : String {
            if (!prefs.contains(KAT_ID_KEY)) {
                val id = Random().nextLong().toString()
                prefs.edit().putString(KAT_ID_KEY, id).apply()
            }
            return prefs.getString(KAT_ID_KEY, "")!!
        }
    }
    private val timer = Timer()
    private var timerTask : TimerTask? = null
    private var socketThread : NetworkSocketThread? = null
    var catId = ""
    lateinit var prefs : SharedPreferences
    private val handler = Handler(Looper.getMainLooper())
    var eventListener : KatEventListener? = null

    private val shutdownReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            Log("Received intent ${intent}")
            if (intent?.action.equals(ACTION_PREPARE_SYSTEM_OFF)) {
                cancelSafe()
                stopSelf()
            }
        }
    }

    override fun onCreate() {
        prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!prefs.contains(REGISTER_SHUTDOWN_RECEIVE)) {
            prefs.edit().putBoolean(REGISTER_SHUTDOWN_RECEIVE, false).apply()
        }
        if (!prefs.contains(SEND_LOCATION_IN_HEADER)) {
            prefs.edit().putBoolean(SEND_LOCATION_IN_HEADER, false).apply()
        }
        if (prefs.getBoolean(REGISTER_SHUTDOWN_RECEIVE, false)) {
            registerReceiver(shutdownReceiver, IntentFilter(ACTION_PREPARE_SYSTEM_OFF))
        }
        catId = getOrCreateKatId(prefs)
        Log("Service created with settings ${prefs.all}:)")
    }

    fun populateHeaderExtraInfo(header : Messages.CatHeader.Builder) {
        eventListener?.setHeaderInfo(header)
        if (prefs.contains(ACCOUNT_ID_KEY)) {
          header.accountHash = prefs.getString(ACCOUNT_ID_KEY, "")
        }
        if (prefs.getBoolean(SEND_LOCATION_IN_HEADER, false)) {
            try {
                val manager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                    val location = manager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                    if (location != null) {
                        header.setLocation(Messages.Location.newBuilder()
                            .setLat(location.latitude)
                            .setLng(location.longitude)
                            .setBearing(location.bearing.toDouble()))
                            .build()
                    }

                } else {
                    Logw("Permission to access location denied!")
                }

            } catch (e : Throwable) {
                Log("Failed location lookup! $e")
                e.printStackTrace()
            }
        }
    }

    override fun onDestroy() {
        val manager = IVIMessageManager.getInstance(this)
        if (this.eventListener != null) {
            manager.unregisterIVIMessageListener(this.eventListener)
        }
        cancelSafe()
        if (prefs.getBoolean(REGISTER_SHUTDOWN_RECEIVE, false)) {
            unregisterReceiver(shutdownReceiver)
        }
    }

    /**
     * Canonical method for setting charge data.
     */
    public fun setChargeData(setChargeData : Messages.SetChargeData) {
        val manager = GreenCarManager.getInstance(this)
        storePendingChargeData(setChargeData)
        if (checkGreenCarManagerOnline(manager)) {
            actuallySetChargeData(setChargeData)
        } else {
            prefs.edit().apply{
                putBoolean(HAS_PENDING_BAT_DATA_KEY, true)
                apply()
            }
        }
    }

    private fun actuallySetChargeData(setChargeData : Messages.SetChargeData) {
        val iviMsg = HuGwE00()
        iviMsg.huEvWinterMode = -1
        iviMsg.HuTgSocScChgSet = 255
        iviMsg.HuTgSocQcChgSet = 255
        iviMsg.huTgSocGpsChgSet = 255
        iviMsg.setHuTgSocScChgSet(setChargeData.acPercent * 2)
        iviMsg.setHuTgSocQcChgSet(setChargeData.dcPercent * 2)
        TeleUtils.sendEVC_20(this, setChargeData.dcPercent, setChargeData.acPercent );
        SendHuMessageUtils.sendHuGwE00(this, iviMsg, "backgroundManager")
    }

    private fun checkWifi(){
        try {
            val wifiManager =
                this.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
            if (wifiManager == null) {
                Log("No wifi manager :/")
            } else {
                if (!wifiManager.isWifiEnabled) {
                    wifiManager.isWifiEnabled = true
                    Log("Enabled wifi :)")
                }
            }
        } catch (e : Exception) {
            Log("Failed to enable wifi ${e.message} - ${e.stackTrace}")
        }
    }

    private fun getLastBatteryReport(key : String) : Messages.ChargeData {
        if (prefs.contains(key)) {
            val decoded = Base64.decode(prefs.getString(key, ""), 0)
            return Messages.ChargeData.parseFrom(decoded)
        }
        return Messages.ChargeData.getDefaultInstance()
    }

    private fun storeBatteryReport(data : Messages.ChargeData, key : String) {
        val encoded = Base64.encodeToString(data.toByteArray(), 0)
        prefs.edit().apply{
            putString(key, encoded)
            apply()
        }
    }

    fun getLastSetChargeData() : Messages.SetChargeData {
        if (prefs.contains(PENDING_BAT_DATA_KEY)) {
            val decoded = Base64.decode(prefs.getString(PENDING_BAT_DATA_KEY, ""), 0)
            return Messages.SetChargeData.parseFrom(decoded)
        }
        return Messages.SetChargeData.getDefaultInstance()
    }

    private fun storePendingChargeData(setChargeData : Messages.SetChargeData) {
        val encoded = Base64.encodeToString(setChargeData.toByteArray(), 0)
        prefs.edit().apply{
            putString(PENDING_BAT_DATA_KEY, encoded)
            apply()
        }
    }

    private fun checkGreenCarManagerOnline(manager : GreenCarManager) : Boolean {
        // TODO: This is not accurate.
        return manager.canCluPe00CfVcuRdy == 1
    }

    private fun checkShouldReportBattery() {
        val manager = GreenCarManager.getInstance(this)
        if (prefs.getBoolean(BATTERY_CHECK_KEY, false)) {
            val thread = socketThread
            if (thread?.running == true && thread.isSocketHealthy()) {
                val lastSent = getLastBatteryReport(LAST_BAT_DATA_SENT_KEY)
                // getCanCluPe00CfVcuRdy
                val current = if (checkGreenCarManagerOnline(manager)) createChargeData(this) else getLastBatteryReport(LAST_BAT_DATA_STORED_KEY)
                // Don't send if this was the same report we've sent before.
                if (lastSent != current) {
                    thread.sendUpBatteryData(current.hashCode(), current)
                    storeBatteryReport(current, LAST_BAT_DATA_SENT_KEY)
                    storeBatteryReport(current, LAST_BAT_DATA_STORED_KEY)
                }
            } else {
                if (checkGreenCarManagerOnline(manager)) {
                    val current = createChargeData(this)
                    storeBatteryReport(current, LAST_BAT_DATA_STORED_KEY)
                }
            }
        }
    }

    private fun maybeRegisterListener() {
        if (prefs.getBoolean(MUTE_KEY_POPUP, false)) {
            val manager = IVIMessageManager.getInstance(this)
            if (!manager.isIVIMessageReady) {
                return
            }
            val extraListeners = prefs.getBoolean(LISTEN_FOR_EVENTS, false)
            if (this.eventListener == null) {
                //  eIVIMessage.ETC_STATUS_CHANGE_EVENT.id, eIVIMessage.ASK_CAR_IF.id
                this.eventListener = KatEventListener(this)
                val messageIDs = if (extraListeners) intArrayOf(eIVIMessage.MICOM_KEY_EVENT.id, eIVIMessage.GW_EV_P_05.id, eIVIMessage.PERIODIC_AVN_STATUS.id)
                    else intArrayOf(eIVIMessage.MICOM_KEY_EVENT.id)
                manager.registerIVIMessageListener(messageIDs, this.eventListener)
            }
        }
        /*
        val manager = IVIMessageManager.getInstance(this)
        if (!manager.isIVIMessageReady) {
            return
        }
        if (this.eventListener == null) {
            eventListener = KatEventListener(this)
            val messageIDs = intArrayOf(eIVIMessage.ASK_CAR_IF.id)
            //  this.mMicom.registerIVIMessageListener(new int[]{eIVIMessage.ASK_CAR_IF.getID(), eIVIMessage.ETC_STATUS_CHANGE_EVENT.getID(), eIVIMessage.ETC_ACC_SIGNAL_EVENT.getID(), eIVIMessage.PERIODIC_AVN_STATUS.getID(), eIVIMessage.TCU_TYPE_EVENT.getID(), eIVIMessage.ASK_TCU_TYPE_RESPONSE.getID(), eIVIMessage.ASK_DRIVING_RESTRICTION_INFO_RESPONSE.getID(), eIVIMessage.TRANS_MISSION_INFO_EVENT.getID(), eIVIMessage.TMU_EVENT_RHEOSTAT_STATE.getID(), eIVIMessage.CAN_GW_CHASSIS_PE_1.getID()}, this.f99aV);
            manager.registerIVIMessageListener(messageIDs, this.eventListener)
        }*/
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
                socketThread = NetworkSocketThread(this).apply {
                    start()
                }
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

    fun maybeFastReconnect() {
        if (hasInternetConnection()) {
            handler.post {
                Log("Doing fast reconnect...")
                cancelSafe()
                scheduleTimer()
            }
        }
    }

    private fun checkMaybeApplyPendingData() {
        if (prefs.getBoolean(HAS_PENDING_BAT_DATA_KEY, false)) {
            val manager = GreenCarManager.getInstance(this)
            if (checkGreenCarManagerOnline(manager)) {
                prefs.edit().remove(HAS_PENDING_BAT_DATA_KEY).apply()
                val data = getLastSetChargeData()
                if (data.acPercent != 0 && data.dcPercent != 0) {
                    actuallySetChargeData(data)
                }
            }
        }
    }

    private fun scheduleTimer() {
        if (timerTask == null) {
            timerTask = object : TimerTask() {
                override fun run() {
                    checkWifi()
                    checkServerConnection()
                    checkShouldReportBattery()
                    maybeRegisterListener()
                    checkMaybeApplyPendingData()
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
