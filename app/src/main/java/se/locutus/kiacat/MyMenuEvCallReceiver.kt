package se.locutus.kiacat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class MyMenuEvCallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        FileLogger.LogToFile("${Util.FormattedTime()}: Received : ${intent.action} extras: ${intent.extras}")
    }
}
