package kiacathost

import org.slf4j.LoggerFactory
import se.locutus.kiacat.proto.Messages
import java.lang.IllegalStateException
import java.util.concurrent.ConcurrentHashMap

class GlobalMessageSink {
    companion object{
        var log = LoggerFactory.getLogger(GlobalMessageSink::class.java)
    }
    inner class ReceivedMessage(val time : Long, val message : Messages.RawIVIMessage)

    val listenerMap = ConcurrentHashMap<String, ArrayList<ReceivedMessage>>()

    fun listenForMessages(catId:String, socket : CatServerSocket) {
        val listener = object : CatServerSocket.MessageListener {
            override fun onMessage(message: Messages.BaseCatUpload) {
                if (message.listenerMessage.id != 0) {
                    val msg = message.listenerMessage
                    log.info("Got listener message id: ${msg.id} bytes length: ${msg.listenerIdBytes.size()}")
                    val list = listenerMap[catId]!!
                    synchronized(list) {
                        list.add(ReceivedMessage(System.currentTimeMillis(), message.listenerMessage))
                        log.info("Have ${list.size} messages now")
                    }
                }
            }
        }
        socket.registerListener(catId, listener)
        listenerMap[catId] = ArrayList()
    }

    fun hasListenerTo(catId: String) : Boolean {
        return listenerMap.containsKey(catId)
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