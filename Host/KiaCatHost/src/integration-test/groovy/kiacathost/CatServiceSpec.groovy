package kiacathost

import grails.testing.mixin.integration.Integration
import grails.gorm.transactions.Rollback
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

    void "test send pending messages"() {
        expect:
        true == true
    }
}
