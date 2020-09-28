package kiacathost

import com.google.protobuf.GeneratedMessageV3
import com.google.protobuf.Message
import com.google.protobuf.MessageOrBuilder
import com.lge.ivi.IVIMessage
import com.lge.ivi.IVIMessageFactory
import com.lge.ivi.eIVIMessage
import se.locutus.kiacat.proto.Messages
import java.util.List
import kotlin.reflect.KClass

fun transactId() : Int {
    return System.currentTimeMillis().hashCode()
}

fun transactIdFromMessage(messageOrBuilder: MessageOrBuilder) : Int {
    return messageOrBuilder.javaClass.name.hashCode()
}

fun upgradRequest(url : String) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setApkUpdate(Messages.ApkUpdate.newBuilder().setUrl(url))
            .build()
}

fun statusAsk(messageId: Int) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder().setTransactId(transactId())
            .setQueryIviMessage(messageId)
            .build()
}

fun askChargeData() : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setAskChargeData(true)
            .build()
}

fun setChargeData(ac : Int, dc : Int) : Messages.BaseCatDownload {
    val data = Messages.SetChargeData.newBuilder()
            .setAcPercent(ac)
            .setDcPercent(dc)
    return Messages.BaseCatDownload.newBuilder()
            .setSetChargeData(data)
            .setTransactId(transactIdFromMessage(data))
            .build()
}

fun simpleSendMessage(messageId : Int) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setRawIviMessage(Messages.RawIVIMessage.newBuilder().setId(messageId))
            .setTransactId(transactId())
            .build()
}

fun listenForMessagesRequest(list : List<Int>) : Messages.BaseCatDownload {
    val listenerId = java.util.Random().nextLong().toString()
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setListenForMessages(Messages.ListenForMessage.newBuilder()
                    .setListenerId(listenerId)
                    .addAllMessageIds(list))
            .build()
}

fun settingsRequest() : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setAskSettings(true)
            .build()
}

fun setBoolSettingsRequest(key : String, value : Boolean) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setSetSettings(Messages.SetSettings.newBuilder()
                    .putBoolSettings(key, value))
            .build()
}

fun unregisterListenerRequest(listenerId : String) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setListenForMessages(Messages.ListenForMessage.newBuilder()
                    .setListenerId(listenerId)
                    .setStopListener(true))
            .build()
}

fun getLogRequest() : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setAskFileLog(true)
            .build()
}

fun listDirRequest(dir : String) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setFileOperationRequest(Messages.FileOperationRequest.newBuilder()
                    .setListDir(dir))
            .setTransactId(transactId())
            .build()
}

fun downloadFileRequest(filename : String) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setFileOperationRequest(Messages.FileOperationRequest.newBuilder()
                    .setDownloadFile(filename))
            .setTransactId(transactId())
            .build()
}

fun createIviMessage(raw : Messages.RawIVIMessage) : IVIMessage {
    val bytes = raw.data.toByteArray()
    return IVIMessageFactory.parse(raw.id, bytes, bytes.size)
}

fun errorResponse(msg : String) : Messages.BaseCatUpload {
    return Messages.BaseCatUpload.newBuilder().setErrorResponse(msg).build()
}