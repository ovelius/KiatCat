package se.locutus.kiacat

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import com.lge.ivi.carinfo.CarInfoManager
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.utils.ChargeLimitUtils.getChargeLimitBMSData
import com.lge.ivi.greencar.utils.Utils
import java.lang.Exception

class MainActivity : Activity() {

    private lateinit var mainTextView : TextView
    private lateinit var refreshButton : Button
    private lateinit var forceCheck : CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mainTextView = findViewById(R.id.main_text)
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
                mainTextView.text = "Failed to get data: ${e.toString()}"
            }
        }
    }

    private fun formatText() : String {
        val manager = GreenCarManager.getInstance(this)
        val carIF = CarInfoManager.getInstance().carIF
        val canIF = CarInfoManager.getInstance().canif
        val bmsData = getChargeLimitBMSData(this)
        return "Battery: ${manager.batteryChargePersent} \n BootType:${manager.bootingType} \n " +
                "ChargeLevelNormal: ${bmsData.normal} ChargeLevelFast:${bmsData.fast} \n" +
                "ChargeStatus: ${manager.chargeStatus} CarIF: $carIF \n" +
                "VCUReady: ${manager.canCluPe00CfVcuRdy} \n EvReady: ${manager.canCluPe00CfVcuEvRdy} \n" +
                "CANIF: $canIF"
    }
}
