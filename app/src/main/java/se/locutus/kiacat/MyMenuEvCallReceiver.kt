package se.locutus.kiacat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.PowerManager
import android.support.v4.content.ContextCompat.getSystemService
import com.lge.ivi.PowerStateManager
import android.support.v4.content.ContextCompat.getSystemService
import android.net.wifi.WifiManager




class MyMenuEvCallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        FileLogger.LogToFile("${Util.FormattedTime()}: Received : ${intent.action} extras: ${intent.extras} LogExtra: ${extraInfo(context)}")
    }


    fun extraInfo(context : Context) : String {
        val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager?
        val ps = PowerStateManager.getInstance(context).powerState
        return "PowerState: $ps Wifi: ${wifiManager?.isWifiEnabled}"
    }

}
