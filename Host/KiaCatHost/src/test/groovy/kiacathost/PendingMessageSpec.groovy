package kiacathost

import grails.testing.gorm.DomainUnitTest
import se.locutus.kiacat.proto.Messages
import spock.lang.Specification

class PendingMessageSpec extends Specification implements DomainUnitTest<PendingMessage> {

    void "test something"() {
        setup:
        def message = new PendingMessage()
        message.transactionId = 123
        message.catId = "abc"
        message.messageData = Messages.BaseCatDownload.newBuilder().setTransactId(123).build().toByteArray()
        message.save()

        expect:
        PendingMessage.count() == 1

        // PendingMessage stored = PendingMessage.get(new PendingMessage(catId: 'abc', transactionId: 123));
        // stored.transactionId == 123
        // stored.catId == "abc"
        // stored.messageData.length > 0

        def items = PendingMessage.findAllByCatId("abc")
        items.size == 1
    }
}
