package kiacathost

import grails.gorm.transactions.Transactional
import se.locutus.kiacat.proto.Messages

@Transactional
class CatService {
    def LOG = org.slf4j.LoggerFactory.getLogger(CatService.class)
    SocketInterface catServerSocket

    static CatService catServiceStatic = null

    def init() {
        catServerSocket = new CatServerSocket()
        catServerSocket.init()
        catServiceStatic = this
    }

    def destroy() {
        catServerSocket.destroy()
        catServiceStatic = null
    }

    SocketInterface getServer() {
        return catServerSocket
    }

    GlobalMessageSink getMessageSink() {
        return getServer().getMessageSink()
    }

    def static deliverPendingMessagesStatic(String catId) {
        catServiceStatic.deliverPendingMessages(catId)
    }

    def storeAsPendingMessage(String catId, Messages.BaseCatDownload message) {
        assert  message.transactId != 0, "missing transactId"
        PendingMessage template = new PendingMessage(catId: catId, transactionId: message.transactId)
        PendingMessage existingMessage = PendingMessage.get(template)
        if (!existingMessage) {
            existingMessage = template
        }
        existingMessage.messageData = message.toByteArray()
        existingMessage.save(flush: true)
    }

    def deliverPendingMessages(String catId) {
        PendingMessage.withTransaction {
            List messages = PendingMessage.findAllByCatId(catId)
            messages.each {
                Messages.BaseCatDownload req = Messages.BaseCatDownload.parseFrom(it.messageData)
                Messages.BaseCatUpload response = catServerSocket.sendRequest(it.catId, req, true)
                if (!response || response.errorResponse) {
                    LOG.error("Failed to deliver pending messages ${response}")
                } else {
                    LOG.info("Delievered pending messages ${req}")
                    it.delete(flush: true)
                }
            }
        }
    }
}
