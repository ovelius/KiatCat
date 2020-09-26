package se.locutus.kiacat

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import kotlinx.android.synthetic.main.activity_service_settings.*
import se.locutus.kiacat.BackgroundManager.Companion.BATTERY_CHECK_KEY
import se.locutus.kiacat.BackgroundManager.Companion.BATTERY_OFFLINE_CHECK_KEY
import se.locutus.kiacat.BackgroundManager.Companion.DEFAULT_SERVER_ADDRESS
import se.locutus.kiacat.BackgroundManager.Companion.DEFAULT_SERVER_PORT
import se.locutus.kiacat.BackgroundManager.Companion.FILE_LOGGER_KEY
import se.locutus.kiacat.BackgroundManager.Companion.LISTEN_BATTERY_CHARGE
import se.locutus.kiacat.BackgroundManager.Companion.LISTEN_FOR_EVENTS
import se.locutus.kiacat.BackgroundManager.Companion.MUTE_KEY_POPUP
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_ADDRESS_KEY
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_PORT_KEY
import se.locutus.kiacat.BackgroundManager.Companion.SET_KEEP_ALIVE

class ServiceSettings : Activity() {
    private lateinit var fileLogCheck : CheckBox
    private lateinit var batteryLevelCheck : CheckBox
    private lateinit var batteryOfflineCheck : CheckBox
    private lateinit var listenBatteryCheck : CheckBox
    private lateinit var listenForEvents : CheckBox
    private lateinit var keepAliveWhileCharging : CheckBox
    private lateinit var muteButtonShortcut : CheckBox
    private lateinit var serverAddressTex : TextView
    private lateinit var serverPortTex : TextView
    private lateinit var prefs : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_settings)

        fileLogCheck = findViewById(R.id.log_to_file_check)
        batteryLevelCheck = findViewById(R.id.report_battery_check)
        batteryOfflineCheck = findViewById(R.id.report_battery_offline_check)
        serverAddressTex = findViewById(R.id.server_address_text)
        serverPortTex = findViewById(R.id.server_port_text)
        listenBatteryCheck = findViewById(R.id.listen_for_charging)
        keepAliveWhileCharging = findViewById(R.id.set_keep_alive)
        listenForEvents = findViewById(R.id.listen_events)
        muteButtonShortcut = findViewById(R.id.set_mute_shortcut)

        prefs = getSharedPreferences(BackgroundManager.PREFS, Context.MODE_PRIVATE)

        findViewById<Button>(R.id.service_btn).setOnClickListener{
            saveSettings()
            val intent = Intent(this, BackgroundManager::class.java)
            startService(intent)
        }

        findViewById<Button>(R.id.start_debug).setOnClickListener{
            saveSettings()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun saveSettings() {
        prefs.edit().apply{
            putBoolean(FILE_LOGGER_KEY, fileLogCheck.isChecked)
            putBoolean(BATTERY_CHECK_KEY, batteryLevelCheck.isChecked)
            putBoolean(BATTERY_OFFLINE_CHECK_KEY, batteryOfflineCheck.isChecked)
            putBoolean(LISTEN_BATTERY_CHARGE, listenBatteryCheck.isChecked)
            putBoolean(LISTEN_FOR_EVENTS, listenForEvents.isChecked)
            putBoolean(SET_KEEP_ALIVE, keepAliveWhileCharging.isChecked)
            putBoolean(MUTE_KEY_POPUP, muteButtonShortcut.isChecked)
            putString(SERVER_ADDRESS_KEY, serverAddressTex.text.toString())
            putInt(SERVER_PORT_KEY, serverPortTex.text.toString().toInt())
            apply()
        }
    }

    override fun onPause() {
        saveSettings()
        super.onPause()
    }

    override fun onResume() {
        fileLogCheck.isChecked = prefs.getBoolean(FILE_LOGGER_KEY, false)
        batteryLevelCheck.isChecked = prefs.getBoolean(BATTERY_CHECK_KEY, false)
        batteryOfflineCheck.isChecked = prefs.getBoolean(BATTERY_OFFLINE_CHECK_KEY, false)
        listenBatteryCheck.isChecked = prefs.getBoolean(LISTEN_BATTERY_CHARGE, false)
        keepAliveWhileCharging.isChecked = prefs.getBoolean(SET_KEEP_ALIVE, false)
        listenForEvents.isChecked = prefs.getBoolean(LISTEN_FOR_EVENTS, false)
        serverAddressTex.text = prefs.getString(SERVER_ADDRESS_KEY, DEFAULT_SERVER_ADDRESS)
        muteButtonShortcut.isChecked = prefs.getBoolean(MUTE_KEY_POPUP, false)
        serverPortTex.text = prefs.getInt(SERVER_PORT_KEY, DEFAULT_SERVER_PORT).toString()
        super.onResume()
    }
}
