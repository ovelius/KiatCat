package kiacathost

import grails.async.Promise
import grails.validation.ValidationException
import se.locutus.kiacat.proto.Messages
import static grails.async.Promises.*

import static org.springframework.http.HttpStatus.*

class KiaCatController {

    KiaCatService kiaCatService
    def catService

    static allowedMethods = [save: "POST", update: "PUT", delete: "DELETE"]

    def index(Integer max) {
        params.max = Math.min(max ?: 10, 100)
        respond kiaCatService.list(params), model:[kiaCatCount: kiaCatService.count()]
    }

    def show(Long id) {
        respond kiaCatService.get(id)
    }

    def create() {
        respond new KiaCat(params)
    }

    def settings() {
        CatServerSocket socket = catService.getServer()
        if (params.boolSetting) {
            def value = Boolean.parseBoolean(params.boolSetting)
            def msg = RequestUtilKt.setBoolSettingsRequest(params.boolSettingKey, value)
            Messages.BaseCatUpload resmsg = socket.sendRequest(session.catId, msg, true)
            if (resmsg && resmsg.errorResponse.isEmpty()) {
                flash.message = "Setting ${params.boolSettingKey} updated to ${params.boolSetting}!"
            } else {
                flash.error = "Error: ${resmsg}"
            }
        }

        Messages.SetSettings settings = Messages.SetSettings.getDefaultInstance()
        if (socket.hasConnectionTo(session.catId)) {
            def msg = RequestUtilKt.settingsRequest()
            settings = socket.sendRequest(session.catId, msg, true).settingsResponse
        } else {
            def cat = KiaCat.findByCatId(session.catId)
            if (cat?.offlineData) {
                settings = Messages.OfflineStorageData.parseFrom(cat.offlineData).lastSettings
                flash.message = "Offline, showing last known settings"
            }
        }

        [settings:settings.settingsMap]
    }

    static reportOpenConnection(Messages.BaseCatUpload message) {
        Promise p = task {
            KiaCat.withTransaction {
                String catId = message.catId
                def cat = KiaCat.findByCatId(catId)
                if (cat == null) {
                    cat = new KiaCat()
                    cat.registered = System.currentTimeMillis()
                }
                cat.lastSeen = System.currentTimeMillis()
                cat.catId = catId
                cat.owner = message.catHeader.accountHash
                cat.save(flush:true)
            }
        }
        p.get()
    }

    def save(KiaCat kiaCat) {
        if (kiaCat == null) {
            notFound()
            return
        }

        try {
            kiaCatService.save(kiaCat)
        } catch (ValidationException e) {
            respond kiaCat.errors, view:'create'
            return
        }

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.created.message', args: [message(code: 'kiaCat.label', default: 'KiaCat'), kiaCat.id])
                redirect kiaCat
            }
            '*' { respond kiaCat, [status: CREATED] }
        }
    }

    def edit(Long id) {
        respond kiaCatService.get(id)
    }

    def update(KiaCat kiaCat) {
        if (kiaCat == null) {
            notFound()
            return
        }

        try {
            kiaCatService.save(kiaCat)
        } catch (ValidationException e) {
            respond kiaCat.errors, view:'edit'
            return
        }

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.updated.message', args: [message(code: 'kiaCat.label', default: 'KiaCat'), kiaCat.id])
                redirect kiaCat
            }
            '*'{ respond kiaCat, [status: OK] }
        }
    }

    def delete(Long id) {
        if (id == null) {
            notFound()
            return
        }

        kiaCatService.delete(id)

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.deleted.message', args: [message(code: 'kiaCat.label', default: 'KiaCat'), id])
                redirect action:"index", method:"GET"
            }
            '*'{ render status: NO_CONTENT }
        }
    }

    protected void notFound() {
        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.not.found.message', args: [message(code: 'kiaCat.label', default: 'KiaCat'), params.id])
                redirect action: "index", method: "GET"
            }
            '*'{ render status: NOT_FOUND }
        }
    }
}
