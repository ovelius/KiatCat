package kiacathost

import static kiacathost.RequestUtilKt.askChargeData

class CatStatusController {
    def catService
    def index() {
        CatServerSocket socket = catService.getServer()
        def chargeData = socket.sendRequest(session.catId, askChargeData(), true).chargeData
        [data:chargeData]
    }

    def updateChargeLimit() {
        CatServerSocket socket = catService.getServer()
        Integer ac = params.acLimit.toInteger().intdiv(10) * 10
        Integer dc = params.dcLimit.toInteger().intdiv(10) * 10
        def msg = RequestUtilKt.setChargeData(ac, dc)
        def resp = socket.sendRequest(session.catId, msg, true)
        if (resp.errorResponse.isEmpty()) {
            flash.message = "Charge limits set"
        } else {
            flash.error = "Error setting charge limits: ${resp}"
        }
        redirect(action: 'index')
    }
}
