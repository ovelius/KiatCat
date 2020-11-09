package se.locutus.kiacat

import android.content.Context
import android.os.Handler
import android.os.HandlerThread
import com.google.protobuf.ByteString
import com.lge.ivi.IVIMessageFactory
import com.lge.ivi.IVIMessageManager
import com.lge.ivi.OnIVIMessageListener
import com.lge.ivi.greencar.GreenCarManager
import com.lge.ivi.greencar.utils.ChargeLimitUtils
import com.lge.ivi.tms.ITelematicsInfoListener
import com.lge.ivi.tms.ITmsManager
import com.lge.ivi.tms.IviTmsManager
import com.lge.ivi.tms.TelematicsManager
import se.locutus.kiacat.FileLogger.Companion.listDir
import se.locutus.kiacat.FileLogger.Companion.readFileBinary
import se.locutus.kiacat.proto.Messages
import java.io.IOException
import java.net.Socket


class NetworkSocketThread(private val backgroundManager: BackgroundManager) : Thread("KiaCatNetworkThread") {

    companion object{
        fun createChargeData(backgroundManager: BackgroundManager) : Messages.ChargeData {
            val manager = GreenCarManager.getInstance(backgroundManager)
            val bmsData =
                ChargeLimitUtils.getChargeLimitBMSData(backgroundManager)
            return Messages.ChargeData.newBuilder()
                .setDcPercent(bmsData.fast)
                .setDteKm(if (backgroundManager.eventListener != null) backgroundManager.eventListener!!.getDteKmValue() else 0)
                .setBatteryPercent(manager.batteryChargePersent)
                .setAcPercent(bmsData.normal)
                .build()
        }
    }

    private lateinit var mHandler : Handler
    val callbackHandler = HandlerThread("ListenerHandler", NORM_PRIORITY)

    private fun createHeader() : Messages.CatHeader.Builder {
        val builder = Messages.CatHeader.newBuilder()
            .setApkVersion(BuildConfig.VERSION_CODE)
        backgroundManager.populateHeaderExtraInfo(builder)
        return builder
    }

    private fun sendHello() {
        val response =
            Messages.BaseCatUpload.newBuilder()
                .setCatHeader(createHeader())
                .setCatId(backgroundManager.catId)
                .build()
        response.writeDelimitedTo(serverConnection!!.getOutputStream())
    }

    private var serverConnection : Socket? = null
    var running = false
    override fun run() {
        callbackHandler.start()
        mHandler = Handler(callbackHandler.looper)
        val address = backgroundManager.prefs.getString(
            BackgroundManager.SERVER_ADDRESS_KEY,
            BackgroundManager.DEFAULT_SERVER_ADDRESS
        )
        val port = backgroundManager.prefs.getInt(
            BackgroundManager.SERVER_PORT_KEY,
            BackgroundManager.DEFAULT_SERVER_PORT
        )
        backgroundManager.Log("Connecting to $address:$port")
        try {
            serverConnection = Socket(address, port)
            serverConnection?.keepAlive = true
        } catch (e: IOException) {
            backgroundManager.Log("Failed to connect to $address : ${e.message}")
            return
        }
        backgroundManager.Log("Connected to $address:$port")
        sendHello()
        running = true
        while (running) {
            try {
                val request = Messages.BaseCatDownload.parseDelimitedFrom(
                    serverConnection!!.getInputStream()
                )
                if (request == null) {
                    backgroundManager.Log("Failed to read request")
                    running = false
                } else {
                    if (request.ping) {
                        val response =
                            Messages.BaseCatUpload.newBuilder()
                                .setCatHeader(createHeader())
                                .setPingResponse(true)
                                .setTransactId(request.transactId)
                                .build()
                        response.writeDelimitedTo(serverConnection!!.getOutputStream())
                    } else {
                        backgroundManager.Log("Handling $request")
                        try {
                            if (!handleMessage(request)) {
                                backgroundManager.Logw("Unable to handle message $request")
                                errorReply(request.transactId, "Unable to handle message $request")
                            }
                        } catch (e: Exception) {
                            // Be super defensive here.
                            backgroundManager.Logw("Exception handling message $e : ${Util.formatStackTrace(
                                e.stackTrace
                            )}")
                            errorReply(request.transactId,
                                "Failed to handle message $e trace: ${Util.formatStackTrace(
                                    e.stackTrace
                                )}")
                        }
                    }
                }
            } catch (e: IOException) {
                backgroundManager.Log("Socket IO ${e.message} error.")
                running = false
            }
        }
        recycleSocket()
        backgroundManager.maybeFastReconnect()
    }

    private fun errorReply(transId : Int, msg : String) {
        val response =
            Messages.BaseCatUpload.newBuilder()
                .setCatHeader(createHeader())
                .setTransactId(transId)
                .setErrorResponse(msg)
                .build()
        try {
            response.writeDelimitedTo(serverConnection!!.getOutputStream())
        } catch (e : Exception) {
            // Super defensive!
            backgroundManager.Logw("Failed to send error reply: $e ${Util.formatStackTrace(
                e.stackTrace
            )}")
        }
    }

    private fun goodReply(transId: Int, protoType : Messages.BaseCatUpload = Messages.BaseCatUpload.newBuilder().build()) {
        val response =
            Messages.BaseCatUpload.newBuilder(protoType)
                .setCatHeader(createHeader())
                .setTransactId(transId)
                .setErrorResponse("")
                .build()
        sendReply(response)
    }

    fun sendReply(msg : Messages.BaseCatUpload) {
        try {
            msg.writeDelimitedTo(serverConnection!!.getOutputStream())
        } catch (e : Exception) {
            // Super defensive!
            backgroundManager.Logw("Failed to send reply: $e ${Util.formatStackTrace(
                e.stackTrace
            )}")
        }
    }

    fun sendUpBatteryData(transactId : Int, data : Messages.ChargeData) {
        val response =
            Messages.BaseCatUpload.newBuilder()
                .setCatHeader(createHeader())
                .setTransactId(transactId)
                .setChargeData(data)
        sendReply(response.build())
    }

    private fun handleMessage(msg : Messages.BaseCatDownload) : Boolean {
        if (msg.rawIviMessage.id != 0) {
            val tmu = TelematicsManager.getInstance()
            val manager = IVIMessageManager.getInstance(backgroundManager)
            val message = IVIMessageFactory.getInstance(msg.rawIviMessage.id)
            val data = msg.rawIviMessage.data.toByteArray()
            if (message == null) {
                manager.send(msg.rawIviMessage.id, data)
                backgroundManager.Log("Handling raw message ${msg.rawIviMessage.id}")
                goodReply(msg.transactId)
            } else if (!message.parse(data, data.size) && message.compose() != null) {
                backgroundManager.Logw("Received malformed IVIMessage ${msg.rawIviMessage}")
                errorReply(msg.transactId, "Message ${message.javaClass} failed to parse ${data.size} bytes")
            } else {
                if (msg.rawIviMessage.useTmu) {
                    tmu.sendCANMessage(message)
                } else {
                    manager.send(message)
                }
                goodReply(msg.transactId)
            }
            return true
        }
        if (msg.apkUpdate.url.isNotEmpty()) {
            backgroundManager.Log("Attempting to download APK update")
            try {
                Thread {
                    try {
                        Util.downloadAndInstallPackage(
                            backgroundManager,
                            msg.apkUpdate.url
                        )
                    } catch (e : Exception) {
                        e.printStackTrace()
                        backgroundManager.Logw("Background updater thread failed with ${e}:${e.message}")
                    }
                }.start()
                goodReply(msg.transactId)
            } catch (e : Exception) {
                errorReply(msg.transactId, "Upgrade failed: ${e.message} : ${Util.formatStackTrace(
                    e.stackTrace
                )}")
            }
            return true
        }
        if (msg.queryIviMessage != 0) {
            val manager = IVIMessageManager.getInstance(backgroundManager)
            val iviMessage = manager.getLastMessage(msg.queryIviMessage)
            val response =
                Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setTransactId(msg.transactId)
                    .setQueryResponse(
                        Messages.RawIVIMessage.newBuilder()
                        .setId(iviMessage.getMessageID()))
            val data = iviMessage.compose()
            if (data != null) {
                response.queryResponseBuilder.data = ByteString.copyFrom(data)
            }
            sendReply(response.build())
            return true

        }
        if (msg.askChargeData) {
            sendUpBatteryData(msg.transactId, createChargeData(backgroundManager))
            return true
        }
        if (msg.askFileLog) {
            val log = FileLogger.readLog()
            val response =
                Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setTransactId(msg.transactId)
                    .setFileLog(log)
            sendReply(response.build())
            return true
        }
        if (msg.listenForMessages.listenerId.isNotEmpty()) {
            return handleMessageListenerRequest(msg)
        }
        if (msg.setChargeData.acPercent != 0) {
            backgroundManager.setChargeData(msg.setChargeData)
            goodReply(msg.transactId)
            return true
        }
        if (msg.askSettings) {
            val settings = Messages.SetSettings.newBuilder()
            for (setting in backgroundManager.prefs.all) {
                settings.putSettings(setting.key, setting.value.toString())
            }
            sendReply(Messages.BaseCatUpload.newBuilder()
                .setSettingsResponse(settings)
                .setCatHeader(createHeader())
                .setTransactId(msg.transactId)
                .build())
            return true
        }
        if (msg.setSettings.stringSettingsMap.isNotEmpty()
            || msg.setSettings.intSettingsMap.isNotEmpty()
            || msg.setSettings.boolSettingsMap.isNotEmpty()) {
            val editor = backgroundManager.prefs.edit()
            for (setting in msg.setSettings.stringSettingsMap) {
                editor.putString(setting.key, setting.value)
            }
            for (setting in msg.setSettings.intSettingsMap) {
                editor.putInt(setting.key, setting.value)
            }
            for (setting in msg.setSettings.boolSettingsMap) {
                editor.putBoolean(setting.key, setting.value)
            }
            editor.commit()
            goodReply(msg.transactId)
            return true
        }
        if (msg.fileOperationRequest.listDir.isNotEmpty()) {
            val list = listDir(msg.fileOperationRequest.listDir)
            sendReply(Messages.BaseCatUpload.newBuilder()
                .setFileOperationResponse(Messages.FileOperationResponse.newBuilder()
                    .addAllDirectoryItem(list))
                .setCatHeader(createHeader())
                .setTransactId(msg.transactId)
                .build())
            return true
        }
        if (msg.fileOperationRequest.downloadFile.isNotEmpty()) {
            sendReply(Messages.BaseCatUpload.newBuilder()
                .setFileOperationResponse(Messages.FileOperationResponse.newBuilder()
                    .setFileData(ByteString.copyFrom(readFileBinary(msg.fileOperationRequest.downloadFile))))
                .setCatHeader(createHeader())
                .setTransactId(msg.transactId)
                .build())
            return true
        }
        return false
    }

    private val messageListeners = HashMap<String, RemoteIviMessageListener>()

    private fun activeListenersResponse() : Messages.BaseCatUpload {
        val builder = Messages.BaseCatUpload.newBuilder()
        for (entry in messageListeners) {
            builder.addActiveListeners(Messages.ActiveListener.newBuilder()
                .setListenerId(entry.key)
                .addAllMessageIds(entry.value.messageIds))

        }
        return builder.build()
    }

    private fun handleMessageListenerRequest(msg : Messages.BaseCatDownload) : Boolean {
        val listenMsg = msg.listenForMessages
        if (listenMsg.useTmu) {
            errorReply(msg.transactId, "Not implemented!")
        }
        val manager = IVIMessageManager.getInstance(
            backgroundManager
        )
        if (listenMsg.stopListener) {
            val listener = messageListeners.remove(listenMsg.listenerId)
            if (listener != null) {
                manager.unregisterIVIMessageListener(listener)
            } else {
                errorReply(msg.transactId, "No listener with ID${listenMsg.listenerId}")
                return true
            }
        } else {
            val set = HashSet(listenMsg.messageIdsList)
            val listener = RemoteIviMessageListener(set, listenMsg.listenerId, this)
            manager.registerIVIMessageListener(listenMsg.messageIdsList.toIntArray(), listener)
            messageListeners[listenMsg.listenerId] = listener
        }
        goodReply(msg.transactId, activeListenersResponse())
        return true
    }


    fun isSocketHealthy() : Boolean {
        return (serverConnection?.isConnected == true)
                && (serverConnection?.isClosed == false)
    }

    private fun recycleSocket() {
        backgroundManager.Log("Recycling socket. Have ${messageListeners.size} listeners.")
        running = false
        try {
            serverConnection!!.close()
        } catch (ignore : Exception) {

        }
        try {
            val manager = IVIMessageManager.getInstance(
                backgroundManager
            )
            for (listener in messageListeners.values) {
                manager.unregisterIVIMessageListener(listener)
            }
        } catch (ignore : Exception) {

        }
        try {
            callbackHandler.quit()
        } catch (ignore : Exception) {

        }
    }

    inner class RemoteIviMessageListener(
        val messageIds : Set<Int>, private val listenerId : String, private val thread : NetworkSocketThread) : OnIVIMessageListener() {
        override fun onIVIRawMessage(cmd: Int, data: ByteArray?, len: Int) {
            mHandler.post {
                val iviMessage = Messages.RawIVIMessage.newBuilder()
                    .setListenerId(listenerId)
                    .setId(cmd)
                if (data != null) {
                    iviMessage.setData(ByteString.copyFrom(data))
                }
                val msg = Messages.BaseCatUpload.newBuilder()
                    .setCatHeader(createHeader())
                    .setTransactId(listenerId.hashCode())
                    .setListenerMessage(iviMessage)
                    .build()
                thread.sendReply(msg)
                backgroundManager.Log("onIVIRawMessage $cmd dispatched")
            }
        }

    }
}