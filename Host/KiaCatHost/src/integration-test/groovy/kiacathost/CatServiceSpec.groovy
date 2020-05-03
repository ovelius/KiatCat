package kiacathost

import grails.testing.mixin.integration.Integration
import grails.gorm.transactions.Rollback
import org.hibernate.NonUniqueObjectException
import org.springframework.dao.DuplicateKeyException
import se.locutus.kiacat.proto.Messages
import spock.lang.Specification
import org.hibernate.SessionFactory

@Integration
@Rollback
class CatServiceSpec extends Specification {
    CatService catService
    def socketStub
    SocketInterface mockSocket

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
        Messages.BaseCatDownload catMsg = Messages.BaseCatDownload.newBuilder().setAskChargeData(true).build()
        PendingMessage msg = new PendingMessage(catId: "a", transactionId: 12, messageData:  catMsg.toByteArray()).save(flush: true)

        when: 'deliver pending message fails'
        catService.deliverPendingMessages("a")
        then:
        1 * mockSocket.sendRequest("a", catMsg,true) >> Messages.BaseCatUpload.newBuilder().setErrorResponse("failed!").build()
        expect:
        // Was not deleted.
        PendingMessage.list().size() == 1

        when: 'deliver pending message succeeds'
        catService.deliverPendingMessages("a")
        then:
        1 * mockSocket.sendRequest("a", catMsg,true) >> Messages.BaseCatUpload.getDefaultInstance()
        expect:
        PendingMessage.list().isEmpty()
    }

    void "test storing pending message"() {
        setup:
        Messages.BaseCatDownload catMsg = Messages.BaseCatDownload.newBuilder()
            .setTransactId(777)
            .setAskChargeData(true)
            .build()
        catService.storeAsPendingMessage("abc", catMsg)

        expect:
        PendingMessage.list().size() == 1
        PendingMessage storedMessage = PendingMessage.list()[0]
        storedMessage.catId == "abc"
        storedMessage.transactionId == 777
        storedMessage.messageData == catMsg.toByteArray()
    }

    void "test storing messages"() {
        setup:
        Messages.BaseCatDownload catMsg = Messages.BaseCatDownload.newBuilder()
                .setTransactId(777)
                .setAskChargeData(true)
                .build()
        Messages.BaseCatDownload catMsg2 = Messages.BaseCatDownload.newBuilder()
                .setTransactId(777)
                .setSetChargeData(Messages.SetChargeData.newBuilder().setAcPercent(2))
                .setAskChargeData(true)
                .build()
        catService.storeAsPendingMessage("abc", catMsg)
        catService.storeAsPendingMessage("abc", catMsg2)
        catService.storeAsPendingMessage("bbb", catMsg)

        expect:
        PendingMessage.list().size() == 2
        PendingMessage storedMessage1 = PendingMessage.findAllByCatId("abc")[0]
        PendingMessage storedMessage2 = PendingMessage.findAllByCatId("bbb")[0]
        storedMessage1.catId == "abc"
        storedMessage1.transactionId == 777
        storedMessage1.messageData == catMsg2.toByteArray()
        storedMessage2.catId == "bbb"
        storedMessage2.transactionId == 777
        storedMessage2.messageData == catMsg.toByteArray()
    }

}
