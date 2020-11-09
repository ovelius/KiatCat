package kiacathost

import grails.async.Promise
import se.locutus.kiacat.proto.Messages

import java.util.logging.Logger
import static grails.async.Promises.task
import static kiacathost.RequestUtilKt.askChargeData
import static kiacathost.RequestUtilKt.protoStorageMerge
import static kiacathost.RequestUtilKt.hoursAgoFormat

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
        def voltage12 = resp.getCatHeader().battVoltage
        if (!resp.errorResponse.isEmpty() || resp.chargeData.acPercent == 0) {
            def cat = KiaCat.findByCatId(session.catId)
            if (cat?.offlineData) {
                def stored = cat.offlineData ? Messages.OfflineStorageData.parseFrom(cat.offlineData) : Messages.OfflineStorageData.getDefaultInstance()
                chargeData = stored.lastChargeData
                voltage12 = stored.lastHeader.battVoltage
                flash.message = "Offline, using last known data from ${hoursAgoFormat(cat.chargeDataAge.getTime())}"
            } else {
                flash.error = "Failed to get charge data: ${resp.errorResponse} stored: ${cat?.offlineData}"
            }
        }
        // Div 200.0 to get actual voltage?
        [data:chargeData, voltage12:(voltage12 / 200.0)]
    }

    def locate() {
        SocketInterface socket = catService.getServer()
        def resp = Messages.BaseCatUpload.getDefaultInstance()
        // Lookup live data.
        if (socket.hasConnectionTo(session.catId)) {
            resp = socket.sendPing(session.catId)
        }
        def location = resp.getCatHeader().getLocation()
        def speed = resp.getCatHeader().getVehicleSpeed()
        if (!resp.hasCatHeader()) {
            def cat = KiaCat.findByCatId(session.catId)
            if (cat.offlineData) {
                Messages.CatHeader header = Messages.OfflineStorageData.parseFrom(cat.offlineData).lastHeader
                location = header.location
                speed = header.vehicleSpeed
                flash.message = "Offline, using last known data"
            } else {
                location = Messages.Location.getDefaultInstance()
                flash.message = "Location unavailable"
            }
        }
        [location:location, speed:speed]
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

    static reportChargeData(String catId, Messages.BaseCatUpload msg) {
        Promise p = task {
            KiaCat.withTransaction {
                def cat = KiaCat.findByCatId(catId)
                if (cat != null) {
                    cat.offlineData = protoStorageMerge(cat.offlineData, msg)
                    cat.chargeDataAge = new Date()
                    cat.save(flush:true)
                } else {
                    log.error("Can't resolve cat with Id ${catId} among ${KiaCat.list()}")
                }
            }
        }
        p.get()
    }

    static reportLastSettings(String catId, Messages.BaseCatUpload msg) {
        Promise p = task {
            KiaCat.withTransaction {
                def cat = KiaCat.findByCatId(catId)
                if (cat != null) {
                    cat.offlineData = protoStorageMerge(cat.offlineData, msg)
                    cat.save(flush:true)
                } else {
                    log.error("Can't resolve cat with Id ${catId} among ${KiaCat.list()}")
                }
            }
        }
        p.get()
    }

    static reportLastHeader(String catId, Messages.BaseCatUpload msg) {
        Promise p = task {
            KiaCat.withTransaction {
                def cat = KiaCat.findByCatId(catId)
                if (cat != null) {
                    cat.offlineData = protoStorageMerge(cat.offlineData, msg)
                    cat.save(flush:true)
                } else {
                    log.error("Can't resolve cat with Id ${catId} among ${KiaCat.list()}")
                }
            }
        }
        p.get()
    }
}
