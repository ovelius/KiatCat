package kiacathost

import com.lge.ivi.IVIMessage
import com.lge.ivi.IVIMessageFactory
import com.lge.ivi.eIVIMessage
import se.locutus.kiacat.proto.Messages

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