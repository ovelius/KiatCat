package se.locutus.kiacat

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.lge.ivi.tms.IviTmsManager

class TMSActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tms)

        val statusText = findViewById<TextView>(R.id.status_text_view)

        findViewById<Button>(R.id.sync_ev_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            mgr.serviceInterface.syncEVStatus()
        }

        findViewById<Button>(R.id.sync_ve_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            mgr.serviceInterface.syncVehicleStatus()
        }

        findViewById<Button>(R.id.sync_datc_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            mgr.serviceInterface.syncMessageDATC()
        }


        findViewById<Button>(R.id.sync_tpms_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            mgr.serviceInterface.syncMessageTPMS11()
        }


        findViewById<Button>(R.id.GwEvP05_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "GwEVP05: ${mgr.serviceInterface.gwEvP05}"
        }

        findViewById<Button>(R.id.Tpms11_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "Tpms11: ${mgr.serviceInterface.tmuEventCCanDataTpms11}"
        }

        findViewById<Button>(R.id.get_ev_status_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "GetEv: ${mgr.serviceInterface.evStatus}"
        }

        findViewById<Button>(R.id.ign_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "IGN: ${mgr.serviceInterface.ign}"
        }

        findViewById<Button>(R.id.bms5_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "BMS5: ${mgr.serviceInterface.tmuEventCCanDataBMS5}"
        }

        findViewById<Button>(R.id.datcp5_btn).setOnClickListener {
            val mgr = IviTmsManager.getInstance()
            statusText.text = "DATCP5: ${mgr.serviceInterface.gwDatcP5}"
        }

    }
}
