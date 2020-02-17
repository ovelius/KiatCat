package kiacathost

import org.slf4j.LoggerFactory
import se.locutus.kiacat.proto.Messages
import java.lang.IllegalStateException
import java.util.*
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.ArrayList

class GlobalMessageSink {
    companion object{
        const val MAX_MESSAGE_QUEUE = 50
        var log = LoggerFactory.getLogger(GlobalMessageSink::class.java)
    }
    inner class ReceivedMessage(val time : Long, val message : Messages.RawIVIMessage)
    private val listenerMap = ConcurrentHashMap<String, LinkedList<ReceivedMessage>>()

    fun messageTo(catId: String, message : Messages.BaseCatUpload) {
        if (message.listenerMessage.id != 0) {
            val msg = message.listenerMessage
            log.info("Got listener message id: ${msg.id} bytes length: ${msg.listenerIdBytes.size()}")
            if (!listenerMap.containsKey(catId)) {
                listenerMap[catId] = LinkedList()
            }
            val list = listenerMap[catId]!!
            synchronized(list) {
                list.addFirst(ReceivedMessage(System.currentTimeMillis(), message.listenerMessage))
                while (list.size > MAX_MESSAGE_QUEUE) {
                    list.removeLast()
                }
            }
        }
    }

    fun getMessages(catId: String) : LinkedList<ReceivedMessage> {
        if (!listenerMap.containsKey(catId)) {
            return LinkedList()
        }
        return LinkedList(listenerMap[catId])
    }
}