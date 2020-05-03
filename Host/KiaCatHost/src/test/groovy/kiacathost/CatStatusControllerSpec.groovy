package kiacathost

import grails.testing.web.controllers.ControllerUnitTest
import se.locutus.kiacat.proto.Messages
import spock.lang.Specification

class CatStatusControllerSpec extends Specification implements ControllerUnitTest<CatStatusController> {

    SocketInterface mockSocket

    def setup() {
        mockSocket = Mock(SocketInterface)
    }

    def cleanup() {
    }

    def createMessage() {
        return Messages.BaseCatDownload.newBuilder()
                .setTransactId(-9729453)
                .setSetChargeData(Messages.SetChargeData.newBuilder()
                        .setAcPercent(10).setDcPercent(20)).build()
    }

    void "test update chargelimit online"() {
        given:
        controller.catService = Mock(CatService)

        and: "stub server"
        controller.catService.getServer() >> mockSocket
        1 * mockSocket.hasConnectionTo("abc") >> true
        1 * mockSocket.sendRequest("abc", createMessage(), true) >>
                    Messages.BaseCatUpload.getDefaultInstance()

        when: "The index action is executed"
        session.catId = "abc"
        params.acLimit = "11"
        params.dcLimit = "22"
        controller.updateChargeLimit()

        then: "The model is correct"
        response.redirectedUrl == '/catStatus/index'
        controller.flash.error == null
        controller.flash.message != null
    }

    void "test update chargelimit offline"() {
        given:
        controller.catService = Mock(CatService)

        and: "stub server"
        controller.catService.getServer() >> mockSocket
        1 * mockSocket.hasConnectionTo("abc") >> false

        when: "The index action is executed"
        session.catId = "abc"
        params.acLimit = "11"
        params.dcLimit = "22"
        controller.updateChargeLimit()

        then: "Stored pending message"
        1 * controller.catService.storeAsPendingMessage("abc", createMessage())
        response.redirectedUrl == '/catStatus/index'
        controller.flash.error == null
        controller.flash.message != null
    }

    void "test error setting chargelimit returned"() {
        given:
        controller.catService = Mock(CatService)

        and: "stub server"
        controller.catService.getServer() >> mockSocket
        1 * mockSocket.hasConnectionTo("abc") >> true
        1 * mockSocket.sendRequest("abc", createMessage(), true) >>
                Messages.BaseCatUpload.newBuilder().setErrorResponse("oh lala").build()

        when: "The index action is executed"
        session.catId = "abc"
        params.acLimit = "11"
        params.dcLimit = "22"
        controller.updateChargeLimit()

        then: "The model is correct"
        response.redirectedUrl == '/catStatus/index'
        controller.flash.error != null
        controller.flash.message == null
    }
}
