package se.locutus.kiacat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class MyMenuEvCallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val newIntent = Intent(context, MainActivity::class.java)
        context.startActivity(newIntent)
    }
}
