package kiacathost

import com.lge.ivi.IVIMessage
import com.lge.ivi.IVIMessageFactory
import com.lge.ivi.eIVIMessage
import se.locutus.kiacat.proto.Messages
import java.util.List

fun transactId() : Int {
    return System.currentTimeMillis().hashCode()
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
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(transactId())
            .setSetChargeData(Messages.SetChargeData.newBuilder()
                    .setAcPercent(ac)
                    .setDcPercent(dc))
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

fun createIviMessage(raw : Messages.RawIVIMessage) : IVIMessage {
    val bytes = raw.data.toByteArray()
    return IVIMessageFactory.parse(raw.id, bytes, bytes.size)
}

fun errorResponse(msg : String) : Messages.BaseCatUpload {
    return Messages.BaseCatUpload.newBuilder().setErrorResponse(msg).build()
}