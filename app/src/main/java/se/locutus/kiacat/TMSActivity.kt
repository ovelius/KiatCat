package se.locutus.kiacat

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.lge.ivi.tms.IviTmsManager
import com.lge.ivi.tms.TelematicsManager

class TMSActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tms)

        val statusText = findViewById<TextView>(R.id.status_text_view)

        findViewById<Button>(R.id.sync_ev_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            mgr.syncEVStatus()
        }

        findViewById<Button>(R.id.sync_ve_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            mgr.syncVehicleStatus()
        }

        findViewById<Button>(R.id.sync_datc_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            mgr.syncMessageDATC()
        }


        findViewById<Button>(R.id.sync_tpms_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            mgr.syncMessageTPMS11()
        }


        findViewById<Button>(R.id.GwEvP05_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "GwEVP05: ${mgr.gwEvP05}"
        }

        findViewById<Button>(R.id.Tpms11_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "Tpms11: ${mgr.tmuEventCCanDataTpms11}"
        }

        findViewById<Button>(R.id.get_ev_status_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "GetEv: ${mgr.evStatus}"
        }

        findViewById<Button>(R.id.ign_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "IGN: ${mgr.ign}"
        }

        findViewById<Button>(R.id.bms5_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "BMS5: ${mgr.tmuEventCCanDataBMS5}"
        }

        findViewById<Button>(R.id.datcp5_btn).setOnClickListener {
            val mgr = TelematicsManager.getInstance()
            statusText.text = "DATCP5: ${mgr.gwDatcP5}"
        }

    }
}
