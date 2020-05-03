package kiacathost

import grails.testing.mixin.integration.Integration
import grails.gorm.transactions.Rollback
import org.hibernate.NonUniqueObjectException
import org.springframework.dao.DuplicateKeyException
import spock.lang.Specification
import org.hibernate.SessionFactory

@Integration
@Rollback
class CatServiceSpec extends Specification {
    CatService catService
    def socketStub
    def mockSocket

    def setup() {
        socketStub = catService.catServerSocket
        mockSocket = Mock(SocketInterface)
        catService.catServerSocket = mockSocket
    }

    def tearDown() {
        socketStub.destroy()
    }

    void "test pendingmessages"() {
        setup:
        new PendingMessage(catId: "abc", transactionId: 123, messageData: new byte[3]).save(flush: true, failOnError: true)
        expect:
        try {
            new PendingMessage(catId: "abc", transactionId: 123, messageData: new byte[2]).save(flush: true)
            throw new RuntimeException("Should fail!")
        } catch (DuplicateKeyException expected) {
        }
        new PendingMessage(catId: "abc", transactionId: 456, messageData: new byte[2]).save(flush: true)
        new PendingMessage(catId: "def", transactionId: 123, messageData: new byte[2]).save(flush: true)

        PendingMessage created = PendingMessage.get(new PendingMessage(catId: "abc", transactionId: 123))
        created.catId == "abc"
        created.transactionId == 123
        created.messageData.length == 3
    }

    void "test send pending messages"() {
        setup:
        PendingMessage msg = new PendingMessage(catId: "a", transactionId: 12, )
        expect:
        true == true
    }
}
