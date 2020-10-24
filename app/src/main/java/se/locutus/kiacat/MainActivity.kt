package se.locutus.kiacat

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Bundle
import android.support.v4.app.ActivityCompat
import android.widget.Button
import android.widget.TextView
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.utils.ChargeLimitUtils.getChargeLimitBMSData
import android.text.method.ScrollingMovementMethod
import com.lge.ivi.*
import com.lge.ivi.carinfo.CarInfoManager
import com.lge.ivi.message.EtcPowerControl
import com.lge.ivi.tms.IviTmsManager
import com.lge.ivi.tms.TelematicsManager
import java.io.PrintWriter
import java.io.StringWriter
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.net.SocketAddress


class MainActivity : Activity() {
    private lateinit var mainTextView : TextView
    private lateinit var refreshButton : Button
    private lateinit var prefs : SharedPreferences

    private fun formatTrace(t:Throwable) : String {
        val sw = StringWriter()
        t.printStackTrace(PrintWriter(sw))
        return "$t $sw"
    }

    private var keepAlive = true;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mainTextView = findViewById(R.id.main_text)
        mainTextView.movementMethod = ScrollingMovementMethod()
        refreshButton = findViewById(R.id.refresh_button)
        prefs = getSharedPreferences(BackgroundManager.PREFS, Context.MODE_PRIVATE)
        findViewById<Button>(R.id.log_button).setOnClickListener {
            mainTextView.text = FileLogger.readLog()
        }
        findViewById<Button>(R.id.test_tele_button).setOnClickListener {
            try {
                val manager = GreenCarManager.getInstance(this)
                mainTextView.text = "Type: ${manager.bootingType}"
            } catch (e : Throwable) {
                mainTextView.text = formatTrace(e)
                e.printStackTrace()
            }
        }
        findViewById<Button>(R.id.kill_log).setOnClickListener{
            FileLogger.removeLog()
        }
        findViewById<Button>(R.id.vcu_test).setOnClickListener{
            val manager = GreenCarManager.getInstance(this)
            mainTextView.text = "VCU rdy:${manager.canCluPe00CfVcuRdy} \n EV: ${manager.canCluPe00CfVcuEvRdy} \n PC: ${manager.batteryChargePersent} "
        }
        findViewById<Button>(R.id.listen_test).setOnClickListener{
            Thread {
                try {
                    val socket = Socket()
                    val addr = InetSocketAddress(InetAddress.getLocalHost(), 5555)
                    socket.connect(addr)

                    runOnUiThread {
                        mainTextView.text = "Connected to localhost :) $addr - $socket"
                    }

                    socket.close()
                } catch (e: Throwable) {
                    runOnUiThread {
                        mainTextView.text = formatTrace(e)
                        e.printStackTrace()
                    }
                }
            }.start()
        }

        findViewById<Button>(R.id.service_start).setOnClickListener{
            val intent = Intent(this, ServiceSettings::class.java)
            startActivity(intent)
        }

        refreshButton.setOnClickListener {
            try {
                val intent = Intent(this, TMSActivity::class.java)
                startActivity(intent)
                // mainTextView.text =  formatText()
            } catch (e : Throwable) {
                mainTextView.text = formatTrace(e)
            }
        }

        val mm = IVIMessageManager.getInstance(this)
        findViewById<Button>(R.id.tele2_test).setOnClickListener {
            try {
                val serv = getSystemService(Context.LOCATION_SERVICE) as LocationManager
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                    val location = serv.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                    mainTextView.text = "Location ${location.accuracy} L:${location.latitude} L:${location.longitude} alt ${location.altitude}"
                }
            } catch (e : Throwable) {
                mainTextView.text = formatTrace(e)
            }
        }
    }

    private fun formatText() : String {
        val manager = GreenCarManager.getInstance(this)

        val carIF = CarInfoManager.getInstance().carIF
        //val ps = PowerStateManager.getInstance(this).findPowerState()
        val bmsData = getChargeLimitBMSData(this)
        return "Battery: ${manager.batteryChargePersent} \n  \n " +
                "ChargeLevelNormal: ${bmsData.normal} ChargeLevelFast:${bmsData.fast} \n" +
                "ChargeStatus: ${manager.chargeStatus} CarIF: $carIF \n" +
                "CfObcsRdy : ${manager.cfObcRdy} \n" +
                "HcuRdy : ${manager.hcuRdy} \n" +
                "EvReady: ${manager.canCluPe00CfVcuEvRdy} \n"
    }

}
