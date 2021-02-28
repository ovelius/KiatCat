package se.locutus.kiacat

import android.Manifest
import android.content.Context
import android.content.SharedPreferences
import android.location.Location
import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.net.wifi.WifiManager
import android.util.Base64
import com.google.common.base.CharMatcher.isNot
import com.google.protobuf.ByteString
import com.lge.ivi.FakeIIVIMessageService
import com.lge.ivi.IVIMessageManager
import com.lge.ivi.eIVIMessage
import com.lge.ivi.greencar.FakeIGreenCar
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.message.*
import com.lge.ivi.tms.FakeITmsManager
import com.lge.ivi.tms.ITmsManager
import com.lge.ivi.tms.IviTmsManager
import com.lge.ivi.tms.TelematicsManager
import org.hamcrest.Matchers.`is`
import org.hamcrest.Matchers.not
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.Robolectric.flushBackgroundThreadScheduler
import org.robolectric.Robolectric.flushForegroundThreadScheduler
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.Shadows.shadowOf
import org.robolectric.android.controller.ServiceController
import org.robolectric.shadows.ShadowApplication
import org.robolectric.shadows.ShadowLocationManager
import org.robolectric.shadows.ShadowNetworkInfo
import se.locutus.kiacat.BackgroundManager.Companion.ACCOUNT_ID_KEY
import se.locutus.kiacat.BackgroundManager.Companion.BATTERY_CHECK_KEY
import se.locutus.kiacat.BackgroundManager.Companion.BATTERY_OFFLINE_CHECK_KEY
import se.locutus.kiacat.BackgroundManager.Companion.FAST_TIME_DELAY_KEY
import se.locutus.kiacat.BackgroundManager.Companion.HAS_PENDING_BAT_DATA_KEY
import se.locutus.kiacat.BackgroundManager.Companion.LAST_BAT_DATA_SENT_KEY
import se.locutus.kiacat.BackgroundManager.Companion.LAST_BAT_DATA_STORED_KEY
import se.locutus.kiacat.BackgroundManager.Companion.LISTEN_FOR_EVENTS
import se.locutus.kiacat.BackgroundManager.Companion.MUTE_KEY_POPUP
import se.locutus.kiacat.BackgroundManager.Companion.SEND_LOCATION_IN_HEADER
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_ADDRESS_KEY
import se.locutus.kiacat.BackgroundManager.Companion.SERVER_PORT_KEY
import se.locutus.kiacat.BackgroundManager.Companion.TIME_DELAY_KEY
import se.locutus.kiacat.FileLogger.Companion.logToFile
import se.locutus.kiacat.FileLogger.Companion.removeLog
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import java.util.*

@RunWith(RobolectricTestRunner::class)
class BackgroundManagerTest {
    private lateinit var service : BackgroundManager
    private lateinit var serviceController : ServiceController<BackgroundManager>
    private lateinit var serverSocket : ServerSocket
    private lateinit var prefs : SharedPreferences
    private lateinit var wifiManager : WifiManager
    private lateinit var connectivityManager: ConnectivityManager
    private lateinit var iVIMessageManager : IVIMessageManager
    private lateinit var fakeService : FakeIIVIMessageService
    private lateinit var fakeIGreenCar: FakeIGreenCar
    private lateinit var fakeITmsManager : FakeITmsManager
    private lateinit var locationManager: ShadowLocationManager
    private val socketThread = SocketThread()
    private var apkVersion = 0

    @Before
    fun createService() {
        serverSocket = ServerSocket()
        serverSocket.bind(null)
        serviceController = Robolectric.buildService(BackgroundManager::class.java)
        service = serviceController.create().get()
        locationManager = shadowOf(service.applicationContext.getSystemService(Context.LOCATION_SERVICE) as LocationManager)
        wifiManager =
            service.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        connectivityManager =
            service.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        prefs = service.getSharedPreferences(BackgroundManager.PREFS,  Context.MODE_PRIVATE)
        prefs.edit().apply{
            remove(LAST_BAT_DATA_STORED_KEY)
            remove(LAST_BAT_DATA_SENT_KEY)
            putInt(SERVER_PORT_KEY, serverSocket.localPort)
            putString(SERVER_ADDRESS_KEY, "localhost")
            putLong(TIME_DELAY_KEY, 100)
            putLong(FAST_TIME_DELAY_KEY, 100)
            putBoolean(BATTERY_CHECK_KEY, false)
            apply()
        }
        val application: ShadowApplication = Shadows.shadowOf(service.application)
        application.grantPermissions(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION)
        apkVersion = service.packageManager.getPackageInfo(service.packageName, 0).versionCode
        iVIMessageManager = IVIMessageManager.getInstance(service)
        fakeService = iVIMessageManager.getOrBindService() as FakeIIVIMessageService
        fakeIGreenCar = GreenCarManager.getInstance(service).serviceInterface as FakeIGreenCar
        fakeService.clearMessages()
        fakeITmsManager = TelematicsManager.getInstance().getServiceForTesting() as FakeITmsManager
        socketThread.start()
    }

    private fun connectToBackend() {
        serviceController.startCommand(0,0)
        waitFor(300) { socketThread.hasConnection() }
        // Wait for initial response.
        waitFor(300) { socketThread.hasResponse() }
    }

    @After
    fun tearDown() {
        serverSocket.close()
        // We can't clear between tests here :/
        // prefs.edit().clear().apply()
        serviceController.destroy()
    }

    @Test
    fun testCreateServerConnectionAndReconnect() {
        connectToBackend()
        assertTrue(socketThread.hasConnection())
        socketThread.closeConnection()
        waitFor(100) { !socketThread.hasConnection() }
        assertFalse(socketThread.hasConnection())
        // We reconnect again!
        waitFor(200) { socketThread.hasConnection() }
        assertTrue(socketThread.hasConnection())
    }

    @Test
    fun testFastReconnect() {
        prefs.edit().apply{
            putLong(TIME_DELAY_KEY, 100000)
            putLong(FAST_TIME_DELAY_KEY, 100)
            commit()
        }

        connectToBackend()
        assertTrue(socketThread.hasConnection())
        socketThread.closeConnection()

        waitFor(100) { !socketThread.hasConnection() }
        assertFalse(socketThread.hasConnection())

        waitFor(300) { socketThread.hasConnection() }
        assertTrue(socketThread.hasConnection())
    }

    @Test
    fun testSendPing() {
        connectToBackend()

        prefs.edit().apply{
            putString(ACCOUNT_ID_KEY, "sha256")
            commit()
        }

        val msg = Messages.BaseCatDownload.newBuilder()
            .setPing(true)
            .setTransactId(123).build()
        socketThread.sendRequest(msg)
        waitFor(400) { socketThread.hasResponse() }

        val response = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion)
                .setAccountHash("sha256"))
            .setPingResponse(true)
            .setTransactId(123).build()
        assertEquals(response, socketThread.lastResponse)
    }

    @Test
    fun testGetLog() {
        connectToBackend()
        val transId = 123

        logToFile("test1")

        val expectedResponse = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(transId)
            .setFileLog("test1\n")
            .build()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setAskFileLog(true)
            .build()

        socketThread.sendRequest(msg)

        waitFor(200) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse, `is`(expectedResponse))

        removeLog()
    }

    @Test
    fun testGetDirAndContents() {
        connectToBackend()
        val transId = 123

        logToFile("test1")

        val expectedResponse = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(transId)
            .setFileOperationResponse(Messages.FileOperationResponse.newBuilder()
                .addDirectoryItem(Messages.DirectoryItem.newBuilder().setIsDirectory(false)
                    .setName("kia_cat_app_log.txt")
                    .setSize(6L)))
            .build()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setFileOperationRequest(Messages.FileOperationRequest.newBuilder()
                .setListDir("."))
            .build()

        socketThread.sendRequest(msg)

        waitFor(200) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse, `is`(expectedResponse))

        // Now download it :)
        val msg2 = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setFileOperationRequest(Messages.FileOperationRequest.newBuilder()
                .setDownloadFile("kia_cat_app_log.txt"))
            .build()

        val expectedResponse2 = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(transId)
            .setFileOperationResponse(Messages.FileOperationResponse.newBuilder()
                .setFileData(ByteString.copyFrom("test1\n".toByteArray())))
            .build()

        socketThread.sendRequest(msg2)

        waitFor(200) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse, `is`(expectedResponse2))

        removeLog()
    }

    @Test
    fun testGetSettings() {
        connectToBackend()
        val transId = 123

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setAskSettings(true)
            .build()

        socketThread.sendRequest(msg)

        waitFor(200) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse!!.transactId, `is`(123))

        val settings = HashMap<String, String>()
        for (setting in socketThread.lastResponse!!.settingsResponse.settingsMap) {
            settings[setting.key] = setting.value
        }
        settings.apply {
            remove("kat_id_key")
            remove("server_port")
        }

        val expectedSettings = hashMapOf("battery_check_key" to  "false",
                                         "time_delay" to "100",
                                         "fast_time_delay" to "100",
                                         "send_location_in_header" to "false",
                                         "register_shutdown_receiver" to "false",
                                         "server_address" to "localhost")
        assertThat(settings, `is`(expectedSettings))
    }

    @Test
    fun testSetSettings() {
        connectToBackend()
        val transId = 123

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setSetSettings(Messages.SetSettings.newBuilder()
                .putIntSettings("time_delay", 101)
                .putBoolSettings("battery_check_key", true)
                .putStringSettings("server_address", "localhost2"))
            .build()

        socketThread.sendRequest(msg)

        waitFor(200) { socketThread.hasResponse() }

        assertThat(prefs.getInt("time_delay", 0), `is`(101))
        assertThat(prefs.getBoolean("battery_check_key", false), `is`(true))
        assertThat(prefs.getString("server_address", ""), `is`("localhost2"))
    }

    @Test
    fun testListenForMessage() {
        connectToBackend()
        val transId = 123
        val listenerId = "test1"

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setListenForMessages(Messages.ListenForMessage.newBuilder()
                .setListenerId(listenerId)
                .addMessageIds(134).addMessageIds(456))
            .build()

        socketThread.sendRequest(msg)

        val expectedSubscribeResponse = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .addActiveListeners(Messages.ActiveListener.newBuilder()
                .setListenerId(listenerId)
                .addMessageIds(134)
                .addMessageIds(456))
            .setTransactId(transId)
            .build()

        waitFor(300) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse, `is`(expectedSubscribeResponse))

        socketThread.clearLastResponse()

        val bytes = byteArrayOf(1, 2, 3)
        val expected = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(110251487)
            .setListenerMessage(Messages.RawIVIMessage.newBuilder()
                .setId(134)
                .setData(ByteString.copyFrom(bytes))
                .setListenerId(listenerId))
            .build()

        fakeService.testDispatchIVIMessage(134, bytes)
        val shadow = shadowOf(service.getInternalLooperForTest())
        waitFor(600) {
            shadow.scheduler.runOneTask()
            socketThread.hasResponse()
        }
        assertThat(socketThread.lastResponse, `is`(expected))

        val unregisterMsg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setListenForMessages(Messages.ListenForMessage.newBuilder()
                .setListenerId("test1")
                .setStopListener(true))
            .build()

        socketThread.sendRequest(unregisterMsg)

        waitFor(300) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse!!.transactId, `is`(transId))

        socketThread.clearLastResponse()
        fakeService.testDispatchIVIMessage(134, bytes, false)
        // UGLY.
        Thread.sleep(500)
        assertThat(socketThread.hasResponse() , `is`(false))
    }

    @Test
    fun testNoInternet() {
        disableInternet()
        serviceController.startCommand(0,0)
        Thread.sleep(300)
        assertThat(socketThread.hasConnection(), `is`(false))
    }

    @Test
    fun testQueryChargeData() {
        prefs.edit().apply{
            putBoolean(LISTEN_FOR_EVENTS, true)
            putBoolean(MUTE_KEY_POPUP, true)
            commit()
        }
        connectToBackend()

        waitFor(400) {  fakeService.listenerMap.isNotEmpty() }

        val gwEv = GwEvP05()
        gwEv.loadDefaults()
        gwEv.crVcuDistEmptyKm = 88
        fakeService.testDispatchIVIMessage(eIVIMessage.GW_EV_P_05.id, gwEv.compose())

        val transId = 123

        val expectedResponse = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(transId)
            .setChargeData(Messages.ChargeData.newBuilder()
                .setAcPercent(66)
                .setBatteryPercent(33)
                .setDteKm(88)
                .setDcPercent(81))
            .build()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setAskChargeData(true)
            .build()

        socketThread.sendRequest(msg)

        waitFor(400) { socketThread.hasResponse() }
        assertThat(socketThread.lastResponse, `is`(expectedResponse))
    }

    @Test
    fun testQueryMessage() {
        connectToBackend()

        val messageId = 12345
        val transId = 123
        val message = AskAudioInfo()
        message.band = 1
        message.welcoming = 22
        fakeService.putMessage(messageId, message)

        val expectedResponse = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(transId)
            .setQueryResponse(Messages.RawIVIMessage.newBuilder()
                .setId(message.getMessageID())
                .setData(ByteString.copyFrom(message.compose())))
            .build()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(transId)
            .setQueryIviMessage(messageId)
            .build()
        socketThread.sendRequest(msg)

        waitFor(200) { socketThread.hasResponse() }

        assertThat(socketThread.lastResponse, `is`(expectedResponse))
    }

    @Test
    fun testSendRawMessage() {
        connectToBackend()

        val m = AudioChVolumeCtrl()
        m.step = 3
        m.channel = AudioChVolumeCtrl.Channel.AV_VOL_DOWN

        val data = m.compose()
        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                .setId(m.getMessageID())
                .setData(ByteString.copyFrom(data)))
            .build()
        socketThread.sendRequest(msg)

        waitFor(200) { fakeService.getReievedObjects().isNotEmpty() }

        val receivedMsg = fakeService.getReievedObjects()[0] as AudioChVolumeCtrl
        assertThat(receivedMsg.step, `is`(m.step))
        assertThat(receivedMsg.channel, `is`(m.channel))

        waitFor(200) { socketThread.hasResponse() }

        val response = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(123).build()
        assertEquals(response, socketThread.lastResponse)
    }

    @Test
    fun testSendRawSimpleMessage() {
        connectToBackend()

        val m = AskPowerModeRequest()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                .setId(m.getMessageID()))
            .build()
        socketThread.sendRequest(msg)

        waitFor(200) { fakeService.getReievedObjects().isNotEmpty() }

        val receivedMsg = fakeService.getReievedObjects()[0] as AskPowerModeRequest


        waitFor(200) { socketThread.hasResponse() }

        val response = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(123).build()
        assertEquals(response, socketThread.lastResponse)
    }

    @Test
    fun testSendTmuMessage() {
        connectToBackend()

        val m = AskPowerModeRequest()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                .setUseTmu(true)
                .setId(m.getMessageID()))
            .build()
        socketThread.sendRequest(msg)

        waitFor(200) { fakeITmsManager.canMessages.isNotEmpty() }

        val receivedMsg = fakeITmsManager.canMessages[0] as AskPowerModeRequest


        waitFor(200) { socketThread.hasResponse() }

        val response = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(123).build()
        assertEquals(response, socketThread.lastResponse)
    }

    @Test
    fun testSetChargeLimits() {
        connectToBackend()

        fakeIGreenCar.vcuRdy = 1

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setSetChargeData(Messages.SetChargeData.newBuilder()
                .setAcPercent(90)
                .setDcPercent(80))
            .build()
        socketThread.sendRequest(msg)

        waitFor(400) { fakeIGreenCar.huGwE00 != null}

        val iviMsg = fakeIGreenCar.huGwE00
        assertThat(iviMsg.HuTgSocQcChgSet, `is`(160))
        assertThat(iviMsg.HuTgSocScChgSet, `is`(180))

        val pendingData = service.getLastSetChargeData()
        // VCU was online so we set limits right away.
        assertThat(prefs.getBoolean(HAS_PENDING_BAT_DATA_KEY, false), `is`(false))
        // Still stored last setting.
        assertThat(pendingData, `is`(msg.setChargeData))
    }

    @Test
    fun testSetChargeLimitsVcuOffline() {
        connectToBackend()

        fakeIGreenCar.vcuRdy = 0

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setSetChargeData(Messages.SetChargeData.newBuilder()
                .setAcPercent(90)
                .setDcPercent(80))
            .build()
        socketThread.sendRequest(msg)

        waitFor(400) { prefs.getBoolean(HAS_PENDING_BAT_DATA_KEY, false) }
        val pendingData = service.getLastSetChargeData()
        assertThat(pendingData, `is`(msg.setChargeData))

        // Bring VCU online.
        fakeIGreenCar.vcuRdy = 1

        // Wait for limits to be set.
        waitFor(400) { !prefs.getBoolean(HAS_PENDING_BAT_DATA_KEY, false) }
        waitFor(400) { fakeIGreenCar.huGwE00 != null}

        // Data was set.
        val iviMsg = fakeIGreenCar.huGwE00
        assertThat(iviMsg.HuTgSocQcChgSet, `is`(160))
        assertThat(iviMsg.HuTgSocScChgSet, `is`(180))
    }


    @Test
    fun testStoreBatteryData() {
        fakeIGreenCar.chargePercent = 33
        fakeIGreenCar.acChargeLimit = 66
        fakeIGreenCar.dcChargeLimit = 81
        fakeIGreenCar.vcuRdy = 1;
        disableInternet()
        prefs.edit().apply {
            putBoolean(BATTERY_CHECK_KEY, true)
            putBoolean(BATTERY_OFFLINE_CHECK_KEY, true)
            remove(LAST_BAT_DATA_SENT_KEY)
            remove(LAST_BAT_DATA_STORED_KEY)
            commit()
        }
        serviceController.startCommand(0,0)

        waitFor(800) { prefs.contains(LAST_BAT_DATA_STORED_KEY) }

        val expected = Messages.ChargeData.newBuilder()
            .setBatteryPercent(33)
            .setDcPercent(81)
            .setAcPercent(66)
            .build()
        val decoded = Base64.decode(prefs.getString(LAST_BAT_DATA_STORED_KEY, ""), 0)
        val stored = Messages.ChargeData.parseFrom(decoded)

        assertThat(stored, `is`(expected))

        fakeIGreenCar.vcuRdy = 0;
        enableInternet()

        connectToBackend()
        socketThread.clearLastResponse()
        waitFor(800) { socketThread.hasResponse() }

        val response = socketThread.lastResponse!!.chargeData

        assertThat(response, `is`(expected))
    }

    @Test
    fun testSendBatteryData() {
        fakeIGreenCar.vcuRdy = 1;
        prefs.edit().apply{
            putBoolean(BATTERY_CHECK_KEY, true)
            remove(LAST_BAT_DATA_SENT_KEY)
            commit()
        }
        connectToBackend()
        socketThread.clearLastResponse()

        waitFor(800) { socketThread.hasResponse() }

        val report = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setChargeData(Messages.ChargeData.newBuilder().setBatteryPercent(33)
                .setDcPercent(81).setAcPercent(66))
            .build()

        val response = socketThread.lastResponse!!.toBuilder().clearTransactId().build()
        socketThread.clearLastResponse()
        assertThat(response, `is`(report))

        // Change reported percentage - now se send again.
        fakeIGreenCar.chargePercent = 40

        val report2 = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setChargeData(Messages.ChargeData.newBuilder().setBatteryPercent(40)
                .setDcPercent(81).setAcPercent(66))
            .build()

        waitFor(1500) { socketThread.hasResponse() }
        val response2 = socketThread.lastResponse!!.toBuilder().clearTransactId().build()
        socketThread.clearLastResponse()
        assertThat(response2, `is`(report2))

        // Remove cached data = now we send again.
        prefs.edit().apply{
            remove(LAST_BAT_DATA_SENT_KEY)
            commit()
        }

        waitFor(800) { socketThread.hasResponse() }
        val response3 = socketThread.lastResponse!!.toBuilder().clearTransactId().build()
        socketThread.clearLastResponse()
        assertThat(response3, `is`(report2))
    }

    @Test
    fun testSendBatteryDataOverwriteStoredValue() {
        fakeIGreenCar.vcuRdy = 1
        val storedData = Messages.ChargeData.newBuilder()
            .setBatteryPercent(99)
            .setAcPercent(99)
            .setDcPercent(99)
            .build()

        prefs.edit().apply{
            putBoolean(BATTERY_CHECK_KEY, true)
            remove(LAST_BAT_DATA_SENT_KEY)
            commit()
        }
        connectToBackend()
        socketThread.clearLastResponse()

        waitFor(800) { socketThread.hasResponse() }

        val expectedChargeData = Messages.ChargeData.newBuilder().setBatteryPercent(33)
            .setDcPercent(81).setAcPercent(66).build()

        // Update stored value.
        prefs.edit().apply{
            putString(LAST_BAT_DATA_STORED_KEY,  Base64.encodeToString(storedData.toByteArray(), 0))
            commit()
        }
        // Change reported percentage - now se send again.
        fakeIGreenCar.chargePercent = 40

        socketThread.clearLastResponse()
        // Stored value is overwritten when sending.
        waitFor(800) { socketThread.hasResponse() }

        // Stored was updated during send.
        val decoded = Base64.decode(prefs.getString(LAST_BAT_DATA_STORED_KEY, ""), 0)
        val stored = Messages.ChargeData.parseFrom(decoded)
        assertThat(stored, not(storedData))
    }

    @Test
    fun testSendRawUnknownMessage() {
        connectToBackend()

        val msg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(123)
            .setRawIviMessage(Messages.RawIVIMessage.newBuilder()
                .setId(99999))
            .build()
        socketThread.sendRequest(msg)

        waitFor(200) { fakeService.getRawMessages().isNotEmpty() }

        assertThat(fakeService.getRawMessages()[0], `is`(99999))

        waitFor(200) { socketThread.hasResponse() }

        val response = Messages.BaseCatUpload.newBuilder()
            .setCatHeader(Messages.CatHeader.newBuilder().setApkVersion(apkVersion))
            .setTransactId(123).build()
        assertEquals(response, socketThread.lastResponse)
    }

    @Test
    fun testBaseListenerWithHeaderPropagation() {
        prefs.edit().apply{
            putBoolean(LISTEN_FOR_EVENTS, true)
            putBoolean(MUTE_KEY_POPUP, true)
            putBoolean(SEND_LOCATION_IN_HEADER, true)
            commit()
        }
        connectToBackend()
        Thread.sleep(300)

        val location = Location(LocationManager.GPS_PROVIDER)
        location.latitude = 11.0
        location.longitude = 12.0
        location.bearing = 5.0f
        locationManager.setLastKnownLocation(LocationManager.GPS_PROVIDER, location)
        assertNotNull(service.eventListener)
        assertThat(fakeService.listenerMap.size, `is`(1))

        val avnStatus = PeriodicAvnStatus()
        avnStatus.loadDefaults()
        avnStatus.battVoltagAd = 22
        avnStatus.speed = 33
        fakeService.testDispatchIVIMessage(eIVIMessage.PERIODIC_AVN_STATUS.id, avnStatus.compose())

        assertNotNull(service.eventListener!!.lastAvnStatus)

        val msg = Messages.BaseCatDownload.newBuilder()
            .setPing(true)
            .setTransactId(123).build()
        socketThread.sendRequest(msg)
        waitFor(400) { socketThread.hasResponse() }

        val gotHeader = socketThread.lastResponse!!.catHeader
            .toBuilder().clearApkVersion().build()
        val expectedHeader = Messages.CatHeader.newBuilder()
            .setBattVoltage(22)
            .setLocation(Messages.Location.newBuilder()
                .setLng(12.0)
                .setLat(11.0)
                .setBearing(5.0))
            .setVehicleSpeed(33)
            .build()
        assertThat(gotHeader, `is`(expectedHeader))
    }

    private fun waitFor(millis : Long, condition : () -> Boolean) {
        val giveUpTime = System.currentTimeMillis() + millis
        while (true) {
            if (condition()) {
                break
            }
            flushForegroundThreadScheduler()
            flushBackgroundThreadScheduler()
            Thread.sleep(5)
            if (System.currentTimeMillis() > giveUpTime) {
                assertTrue("Failed to wait for $condition in $millis",false)
                break
            }
        }
    }

    private fun disableInternet() {
        val info = ShadowNetworkInfo.newInstance(null, 1, 1, true, NetworkInfo.State.CONNECTING)
        shadowOf(connectivityManager).setActiveNetworkInfo(info)
    }

    private fun enableInternet() {
        val info = ShadowNetworkInfo.newInstance(null, 1, 1, true, NetworkInfo.State.CONNECTED)
        shadowOf(connectivityManager).setActiveNetworkInfo(info)
    }

    inner class SocketThread : Thread("TestSocketThread") {
        var messageReadCounter = 0
        var connection : Socket? = null
        var lastResponse : Messages.BaseCatUpload? = null

        fun sendRequest(req : Messages.BaseCatDownload) {
            lastResponse = null
            req.writeDelimitedTo(connection!!.getOutputStream())
        }

        fun clearLastResponse() {
            lastResponse = null
        }

        fun hasConnection() : Boolean {
          return connection?.isConnected == true
        }

        fun hasResponse() : Boolean {
            return lastResponse != null
        }

        fun closeConnection() {
            connection?.close()
        }

        override fun run() {
            while (!serverSocket.isClosed) {
                try {
                    connection = serverSocket.accept()
                } catch (e : SocketException) {
                    e.printStackTrace()
                    break
                }
                messageReadCounter = 0
                lastResponse = null
                if (connection != null) {
                    while (true) {
                        try {
                            lastResponse = Messages.BaseCatUpload.parseDelimitedFrom(connection?.getInputStream())
                            // System.err.println("Read resp ${lastResponse}")
                            messageReadCounter++
                        } catch (e : IOException) {
                            break
                        }
                    }
                    connection = null
                }
            }
            System.err.println("ServerSocket closed...")
        }
    }
}