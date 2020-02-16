package kiacathost

import se.locutus.kiacat.proto.Messages
import java.lang.IllegalStateException
import java.util.concurrent.ConcurrentHashMap

class GlobalMessageSink private constructor() {
    private object HOLDER {
        val INSTANCE = GlobalMessageSink()
    }

    companion object {
        val instance: GlobalMessageSink by lazy { HOLDER.INSTANCE }
    }

    inner class ReceivedMessage(val time : Long, val message : Messages.RawIVIMessage)

    val listenerMap = ConcurrentHashMap<String, ArrayList<ReceivedMessage>>()

    fun listenForMessages(catId:String, socket : CatServerSocket) {
        val listener = object : CatServerSocket.MessageListener {
            override fun onMessage(message: Messages.BaseCatUpload) {
                if (message.listenerMessage.id != 0) {
                    val list = listenerMap[catId]!!
                    synchronized(list) {
                        list.add(ReceivedMessage(System.currentTimeMillis(), message.listenerMessage))
                    }
                }
            }
        }
        socket.registerListener(catId, listener)
        listenerMap[catId] = ArrayList()
    }

    fun stopListeningForMessages(catId:String, socket : CatServerSocket) {
        socket.removeListener(catId)
        listenerMap.remove(catId)
    }

    fun getMessages(catId: String) : List<ReceivedMessage> {
        if (!listenerMap.containsKey(catId)) {
            return ArrayList()
        }
        return ArrayList(listenerMap[catId])
    }
}