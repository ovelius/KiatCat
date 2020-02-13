package kiacathost

import static kiacathost.RequestUtilKt.askChargeData

class CatStatusController {
    def catService
    def index() {
        CatServerSocket socket = catService.getServer()
        def chargeData = socket.sendRequest(session.catId, askChargeData(), true).chargeData
        [data:chargeData]
    }
}
