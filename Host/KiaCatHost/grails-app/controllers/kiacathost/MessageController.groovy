package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage

import static kiacathost.RequestUtilKt.statusAsk
import static kiacathost.RequestUtilKt.upgradRequest

class MessageController {
    def catService

    def index() {
        def messages = []
        def filterGroup = null
        if (params.filter) {
            filterGroup = IVIMessage.CommandGroupEnum.valueOf(params.filter)
        }
        for (msg in eIVIMessage.values()) {
            if (filterGroup != null) {
                def cmdGroup = IVIMessage.getCommandGroupEnum(msg.getID())
                if (filterGroup != cmdGroup) {
                    continue
                }
            }
            messages.add(msg)
        }
        [messages:messages]
    }

    def show() {
        Integer id = params["id"].toInteger()
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFields(msg)
        def classes = eIVIMessage.reflectInnerClasses(msg)
        [message: msg, fields:fields, classes:classes]
    }

    def compose() {
        Integer id = params["id"].toInteger()
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFieldNames(msg)
        def classAndValues = eIVIMessage.reflectInnerClassesWithValues(msg)
        def cmdGroup = IVIMessage.getCommandGroupEnum(msg.getID())
        [message: msg, fields:fields, classes:classAndValues, group:cmdGroup]
    }

    def upgrade() {
        CatServerSocket socket = catService.getServer()
        if (params.catId && params.url) {
            def response = socket.sendRequest(session.catId, upgradRequest(params.url), true)
            flash.message = "Upgrade response: $response"
        }
        [:]
    }

    def status() {
        CatServerSocket socket = catService.getServer()
        Integer messageId = params["id"].toInteger()
        def responseMsg
        try {
            responseMsg = socket.sendRequest(session.catId, statusAsk(messageId), true)
        } catch (Exception e) {
            flash.error = "Failed to ask message: ${e.message}"
            redirect(action: 'compose', params: [id:messageId])
            return
        }
        def msg = null
        if (responseMsg.queryResponse.id != 0) {
            msg = createIviMessage(responseMsg.queryResponse)
        } else {
            flash.message = "Response without message: $responseMsg"
        }
        [message:msg]
    }

    def submit() {
        CatServerSocket socket = catService.getServer()
        Integer messageId = params["messageId"].toInteger()
        String catId = session.catId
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
            try {
                def reply = socket.sendIVIMessage(catId, messageInstance)
                def taken = System.currentTimeMillis() - time
                flash.message = "Message ${messageInstance} sent to $catId with result $reply in $taken millis :)"
            } catch (Exception e) {
                flash.error = "Error sending message ${e.message}"
                return
            }
        }
        redirect(action: 'compose', params: [id:messageId])
    }
}
