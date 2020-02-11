package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage

import static kiacathost.RequestUtilKt.upgradRequest

class MessageController {
    def catService

    def index() {
        [messages:eIVIMessage.values()]
    }

    def show() {
        Integer id = params["id"].toInteger()
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFields(msg)
        def classes = eIVIMessage.reflectInnerClasses(msg)
        [message: msg, fields:fields, classes:classes]
    }

    def compose() {
        CatServerSocket socket = catService.getServer()
        Integer id = params["id"].toInteger()
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFieldNames(msg)
        def classAndValues = eIVIMessage.reflectInnerClassesWithValues(msg)
        [message: msg, fields:fields, classes:classAndValues, cats: socket.allConnections.keySet()]
    }

    def upgrade() {
        CatServerSocket socket = catService.getServer()
        if (params.catId && params.url) {
            def response = socket.sendRequest(params.catId, upgradRequest(params.url), true)
            flash.message = "Upgrade response: $response"
        }
        [cats: socket.allConnections.keySet()]
    }

    def submit() {
        CatServerSocket socket = catService.getServer()
        Integer messageId = params["messageId"].toInteger()
        String catId = params["catId"]
        if (catId) {
            def msg = eIVIMessage.getEClass(messageId)
            HashMap<String, String> values = new HashMap<String, String>()
            params.each {
                values[it.key] = it.value
            }
            def messageInstance = eIVIMessage.createMessageWithData(msg, values)
            if (!messageInstance) {
                flash.message = "Can't create message with ID $messageId "
                redirect(action: 'compose', params: [id:messageId])
            } else {
                def time = System.currentTimeMillis()
                def reply = socket.sendIVIMessage(catId, messageInstance)
                def taken = System.currentTimeMillis() - time
                flash.message = "Message ${messageInstance} sent to $catId with result $reply in $taken millis :)"
            }
        } else {
            flash.message = "Invalid catId"
            redirect(action: 'compose', params: [id:messageId])
        }
        [:]
    }
}
