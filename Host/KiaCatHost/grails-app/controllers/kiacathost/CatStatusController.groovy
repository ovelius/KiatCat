package kiacathost

import grails.async.Promise
import se.locutus.kiacat.proto.Messages

import java.util.logging.Logger
import static grails.async.Promises.task
import static kiacathost.RequestUtilKt.askChargeData

class CatStatusController {
    CatService catService
    def index() {
        SocketInterface socket = catService.getServer()
        def resp = Messages.BaseCatUpload.getDefaultInstance()
        // Lookup live data.
        if (socket.hasConnectionTo(session.catId)) {
            resp = socket.sendRequest(session.catId, askChargeData(), true)
        }
        def chargeData = resp.chargeData
        if (!resp.errorResponse.isEmpty() || resp.chargeData.acPercent == 0) {
            def cat = KiaCat.findByCatId(session.catId)
            if (cat?.lastChargeData) {
                chargeData = Messages.ChargeData.parseFrom(cat.lastChargeData)
                String updateTime = new Date(cat.chargeDataAge.getTime()).toString()
                flash.message = "Offline, using last known data from ${updateTime}"
            } else {
                flash.error = "Failed to get charge data: ${resp.errorResponse} stored: ${cat?.lastChargeData}"
            }
        }
        [data:chargeData]
    }

    def updateChargeLimit() {
        SocketInterface socket = catService.getServer()
        Integer ac = params.acLimit.toInteger().intdiv(10) * 10
        Integer dc = params.dcLimit.toInteger().intdiv(10) * 10
        def msg = RequestUtilKt.setChargeData(ac, dc)
        if (socket.hasConnectionTo(session.catId)) {
            def resp = socket.sendRequest(session.catId, msg, true)
            if (resp && resp.errorResponse.isEmpty()) {
                flash.message = "Charge limits set"
            } else {
                flash.error = "Error setting charge limits: ${resp}"
            }
        } else {
            catService.storeAsPendingMessage(session.catId, msg)
            flash.message = "Offline, update will be sent when online"
        }
        redirect(action: 'index')
    }

    static reportChargeData(String catId, Messages.BaseCatUpload message) {
        Promise p = task {
            KiaCat.withTransaction {
                def cat = KiaCat.findByCatId(catId)
                if (cat != null) {
                    cat.lastChargeData = message.chargeData.toByteArray()
                    cat.chargeDataAge = new Date()
                    cat.save()
                } else {
                    log.error("Can't resolve cat with Id ${catId} among ${KiaCat.list()}")
                }
            }
        }
        p.get()
    }
}
