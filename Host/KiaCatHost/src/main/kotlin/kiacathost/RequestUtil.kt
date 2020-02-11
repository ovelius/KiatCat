package kiacathost

import se.locutus.kiacat.proto.Messages

fun upgradRequest(url : String) : Messages.BaseCatDownload {
    return Messages.BaseCatDownload.newBuilder()
            .setTransactId(System.currentTimeMillis().hashCode())
            .setApkUpdate(Messages.ApkUpdate.newBuilder().setUrl(url))
            .build()
}

fun errorResponse(msg : String) : Messages.BaseCatUpload {
    return Messages.BaseCatUpload.newBuilder().setErrorResponse(msg).build()
}