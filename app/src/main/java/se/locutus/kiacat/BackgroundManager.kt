package se.locutus.kiacat

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.wifi.WifiManager
import android.os.IBinder
import java.util.*

class BackgroundManager : Service() {
    companion object{
        const val PREFS = "default"
        const val LOOPER_KEY = "run_looper"
        const val LOOPER_DELAY = 5000L
    }
    private val timer = Timer()
    private var timerTask : TimerTask? = null
    private lateinit var prefs : SharedPreferences

    override fun onCreate() {
        prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        FileLogger.LogToFile("Service created :)")
    }

    override fun onDestroy() {
        cancelSafe()
    }

    private val wifiRunnable = Runnable{
        FileLogger.LogToFile("Service Looper running")
        val wifiManager = this.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
        if (wifiManager == null) {
            FileLogger.LogToFile("No wifi manager :/")
        } else {
            FileLogger.LogToFile("Wifi state ${wifiManager.isWifiEnabled}")
            if (!wifiManager.isWifiEnabled) {
                wifiManager.isWifiEnabled = true
                FileLogger.LogToFile("Enabled wifi :)")
            }
        }

        if (!prefs.getBoolean(LOOPER_KEY, false)) {
            cancelSafe()
        }
    }

    private fun cancelSafe() {
        val task = timerTask
        if (task != null) {
            task.cancel()
            timerTask = null
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (timerTask == null && prefs.getBoolean(LOOPER_KEY, false)) {
            timerTask = object : TimerTask() {
                override fun run() {
                    wifiRunnable.run()
                }
            }
            timer.scheduleAtFixedRate(timerTask, LOOPER_DELAY, LOOPER_DELAY)
        }
        return START_STICKY
    }

    override fun onBind(intent: Intent): IBinder {
        TODO("Return the communication channel to the service.")
    }
}
