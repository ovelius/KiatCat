package se.locutus.kiacat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.lge.ivi.PowerStateManager
import android.net.wifi.WifiManager
import se.locutus.kiacat.Util.Companion.formatStackTrace
import java.lang.Exception


class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        FileLogger.logToFile("${Util.formattedTime()}: Received : ${intent.action} extras: ${intent.extras} ")
        val serviceIntent = Intent(context, BackgroundManager::class.java)
        context.startService(serviceIntent)
    }


}
