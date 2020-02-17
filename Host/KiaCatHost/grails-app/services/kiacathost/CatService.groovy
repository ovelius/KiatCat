package kiacathost

import grails.gorm.transactions.Transactional

@Transactional
class CatService {
    def catServerSocket

    def init() {
        catServerSocket = new CatServerSocket()
        catServerSocket.init()
    }

    def destroy() {
        catServerSocket.destroy()
    }

    CatServerSocket getServer() {
        return catServerSocket
    }

    GlobalMessageSink getMessageSink() {
        return getServer().getMessageSink()
    }
}
