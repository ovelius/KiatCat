package kiacathost

import grails.gorm.transactions.Transactional

@Transactional
class CatService {
    def catServerSocket
    def globalMessageSink

    def init() {
        catServerSocket = new CatServerSocket()
        catServerSocket.init()
        globalMessageSink = new GlobalMessageSink()
    }

    def destroy() {
        catServerSocket.destroy()
    }

    CatServerSocket getServer() {
        return catServerSocket
    }

    GlobalMessageSink getMessageSink() {
        return globalMessageSink
    }
}
