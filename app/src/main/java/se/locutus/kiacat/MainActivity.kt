package se.locutus.kiacat

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.os.PowerManager
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import com.lge.ivi.carinfo.CarInfoManager
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.utils.ChargeLimitUtils.getChargeLimitBMSData
import com.lge.ivi.greencar.utils.Utils
import java.lang.Exception
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.support.v4.content.ContextCompat.getSystemService
import android.icu.lang.UCharacter.GraphemeClusterBreak.T
import android.text.method.ScrollingMovementMethod
import android.support.v4.content.ContextCompat.getSystemService
import android.icu.lang.UCharacter.GraphemeClusterBreak.T
import com.lge.ivi.*
import com.lge.ivi.message.AudioVolumeUpdateEvent
import java.io.File


class MainActivity : Activity() {
    private lateinit var mainTextView : TextView
    private lateinit var refreshButton : Button
    private lateinit var forceCheck : CheckBox

    val msgListener = object : OnIVIMessageListener() {
            override fun onIVIMessage(m: IVIMessage?) {
                if (m is AudioVolumeUpdateEvent) {
                    FileLogger.LogToFile("Volume event src ${m.source} step ${m.step}")
                }
            }
    }
    var listenerAdded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mainTextView = findViewById(R.id.main_text)
        mainTextView.movementMethod = ScrollingMovementMethod()
        refreshButton = findViewById(R.id.refresh_button)
        forceCheck = findViewById(R.id.force_check)

        findViewById<Button>(R.id.log_button).setOnClickListener {
            mainTextView.text = FileLogger.ReadLog()
        }
        findViewById<Button>(R.id.test_log_button).setOnClickListener {
            FileLogger.LogToFile("${Util.FormattedTime()}: test line :)")
        }


        refreshButton.setOnClickListener {
            try {
            if (!Utils.ignInvalid() || forceCheck.isChecked) {
                mainTextView.text = formatText()
            } else {
                mainTextView.text = "Not available!"
            }
            } catch (e : Exception) {
                mainTextView.text = "${e.message} ${e.stackTrace}"
                e.printStackTrace()
            }
        }

        val mm = IVIMessageManager.getInstance(this)
        findViewById<Button>(R.id.listener_test).setOnClickListener {
            if (mm.isIVIMessageReady) {
                listenerAdded = if (listenerAdded) {
                    mm.unregisterIVIMessageListener(msgListener)
                    false
                } else {
                    mm.registerIVIMessageListener(
                        intArrayOf(eIVIMessage.AUDIO_VOLUME_UPDATE_EVENT.id), msgListener
                    )
                    true
                }
            } else {
                mainTextView.text = "IVIMessageManager not read!"
            }
        }
    }

    private fun formatText() : String {
        val manager = GreenCarManager.getInstance(this)
        val carIF = CarInfoManager.getInstance().carIF
        val canIF = CarInfoManager.getInstance().canif
        val ps = PowerStateManager.getInstance(this).powerState
        val bmsData = getChargeLimitBMSData(this)
        return "Battery: ${manager.batteryChargePersent} \n BootType:${manager.bootingType} \n " +
                "ChargeLevelNormal: ${bmsData.normal} ChargeLevelFast:${bmsData.fast} \n" +
                "ChargeStatus: ${manager.chargeStatus} CarIF: $carIF \n" +
                "VCUReady: ${manager.canCluPe00CfVcuRdy} \n EvReady: ${manager.canCluPe00CfVcuEvRdy} \n" +
                "CANIF: $canIF PowerState: $ps"
    }

    override fun onPause() {
        if (listenerAdded) {
            val mm = IVIMessageManager.getInstance(this)
            mm.unregisterIVIMessageListener(msgListener)
        }
        super.onPause()
    }
}
