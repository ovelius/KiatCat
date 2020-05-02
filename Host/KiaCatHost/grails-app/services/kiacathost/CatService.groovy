package kiacathost

import grails.gorm.transactions.Transactional
import se.locutus.kiacat.proto.Messages

@Transactional
class CatService {
    def LOG = org.slf4j.LoggerFactory.getLogger(CatService.class)
    SocketInterface catServerSocket

    def init() {
        catServerSocket = new CatServerSocket()
        catServerSocket.init()
    }

    def destroy() {
        catServerSocket.destroy()
    }

    SocketInterface getServer() {
        return catServerSocket
    }

    GlobalMessageSink getMessageSink() {
        return getServer().getMessageSink()
    }

    def deliverPendingMessages(String catId) {
        List messages = PendingMessage.findAllByCatId(catId)
        messages.each {
            Messages.BaseCatDownload req = Messages.BaseCatDownload.parseFrom(it.messageData)
            Messages.BaseCatUpload response = catServerSocket.sendRequest(it.catId, req, true)
            if (response.errorResponse) {
                LOG.error("Failed to deliver pending messages ${response.errorResponse}")
            } else {
                LOG.info("Delievered pending messages ${req}")
                it.delete()
            }
        }
    }
}
