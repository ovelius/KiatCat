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
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_service_settings.*
import se.locutus.kiacat.BackgroundManager.Companion.ACCOUNT_ID_KEY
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
import se.locutus.kiacat.BackgroundManager.Companion.getOrCreateKatId
import java.security.MessageDigest

class ServiceSettings : Activity() {
    private lateinit var serverAddressTex : TextView
    private lateinit var serverPortTex : TextView
    private lateinit var accountIdTex : TextView
    private lateinit var prefs : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_settings)

        serverAddressTex = findViewById(R.id.server_address_text)
        serverPortTex = findViewById(R.id.server_port_text)
        accountIdTex = findViewById(R.id.account_id)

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
        val catId = getOrCreateKatId(prefs)
        val accountEmail = accountIdTex.text
        val accountId = sha256(catId + accountIdTex.text)
        prefs.edit().apply{
            putString(SERVER_ADDRESS_KEY, serverAddressTex.text.toString())
            if (accountEmail.contains("@")) {
                putString(ACCOUNT_ID_KEY, accountId)
            }
            putInt(SERVER_PORT_KEY, serverPortTex.text.toString().toInt())
            apply()
        }
    }

    override fun onPause() {
        saveSettings()
        super.onPause()
    }

    override fun onResume() {
        serverAddressTex.text = prefs.getString(SERVER_ADDRESS_KEY, DEFAULT_SERVER_ADDRESS)
        serverPortTex.text = prefs.getInt(SERVER_PORT_KEY, DEFAULT_SERVER_PORT).toString()
        if (prefs.contains(ACCOUNT_ID_KEY)) {
            accountIdTex.hint = "<hidden>"
            accountIdTex.text = ""
        } else {
            accountIdTex.hint = "example@gmail.com"
        }
        super.onResume()
    }

    private fun sha256(input: String): String {
        val HEX_CHARS = "0123456789ABCDEF"
        val bytes = MessageDigest
            .getInstance("SHA-256")
            .digest(input.toByteArray())
        val result = StringBuilder(bytes.size * 2)

        bytes.forEach {
            val i = it.toInt()
            result.append(HEX_CHARS[i shr 4 and 0x0f])
            result.append(HEX_CHARS[i and 0x0f])
        }
        return result.toString()
    }
}
