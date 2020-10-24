package kiacathost

import com.lge.ivi.IVIMessage
import se.locutus.kiacat.proto.Messages

interface SocketInterface {
    fun sendRequest(catId : String, request : Messages.BaseCatDownload,
                    waiForReply: Boolean = false) : Messages.BaseCatUpload?;
    fun sendRequestTimeout(catId : String, request : Messages.BaseCatDownload,
                    waiForReply: Boolean = false, timeoutMillis : Long = 8000) : Messages.BaseCatUpload?;
    fun sendIVIMessage(catId: String, message : IVIMessage, useTMU : Boolean) : Messages.BaseCatUpload?;
    fun getMessageSink() : GlobalMessageSink;
    fun getAllConnections() : Map<String, CatServerSocket.ConnectionThread>
    fun sendPing(catId: String) : Messages.BaseCatUpload?
    fun hasConnectionTo(catId : String) : Boolean

    fun init()
    fun destroy()
    fun getLocalPort() : Int
}