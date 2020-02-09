package se.locutus.kiacat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.lge.ivi.PowerStateManager
import android.net.wifi.WifiManager
import se.locutus.kiacat.Util.Companion.formatStackTrace
import java.lang.Exception


class MyMenuEvCallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        FileLogger.logToFile("${Util.formattedTime()}: Received : ${intent.action} extras: ${intent.extras} LogExtra: ${extraInfo(context)}")
    }


    fun extraInfo(context : Context) : String {
        try {
            val wifiManager =
                context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
            val ps  = PowerStateManager.STATE.UNKNOWN // PowerStateManager.getInstance(context).powerState
            return "PowerState: $ps Wifi: ${wifiManager?.isWifiEnabled}"
        } catch (e : Exception) {
            FileLogger.logToFile("Error receiving $e : ${formatStackTrace(e.stackTrace)} ")
            return ""
        }
    }

}
