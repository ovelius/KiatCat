package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage
import se.locutus.kiacat.proto.Messages

import static kiacathost.RequestUtilKt.statusAsk
import static kiacathost.RequestUtilKt.upgradRequest
import static kiacathost.RequestUtilKt.createIviMessage

class MessageController {
    def catService

    def index() {
        def messageNotes = MessageNotes.findAll()
        def noteMap = [:]
        def boringMap = [:]
        for (note in messageNotes) {
            noteMap[note.messageId.toInteger()] = note.notes
            if (note.notInteresting && params['show'] != "all") {
                boringMap[note.messageId.toInteger()] = true
            }
        }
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
            if (boringMap[msg.getID()]) {
                continue
            }
            messages.add(msg)
        }
        GlobalMessageSink sink = catService.getMessageSink()
        def subscriptions = sink.getAllMessagesListenedTo(session.catId)
        [messages:messages, notes:noteMap, all:messageNotes, subscriptions:subscriptions]
    }

    def show() {
        Integer id = params["id"].toInteger()
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFields(msg)
        def classes = eIVIMessage.reflectInnerClasses(msg)
        [message: msg, fields:fields, classes:classes]
    }

    def submitNote() {
        Integer id = params["id"].toInteger()
        def messageNote = MessageNotes.findWhere(messageId:  id.toLong())
        if (!messageNote) {
            messageNote = new MessageNotes(messageId: id)
        }
        messageNote.notes = params['notes']
        messageNote.notInteresting = params['notInteresting'] == "on"
        messageNote.save()
        flash.message = "Note saved!"
        redirect(action: 'compose', params: [id:id])
    }

    def showReceived() {
        GlobalMessageSink sink = catService.getMessageSink()
        List<GlobalMessageSink.ReceivedMessage> messages = sink.getMessages(session.catId)
        def resolvedMessages = []
        for (msg in messages) {
            resolvedMessages.add(createIviMessage(msg.message))
        }
        [messages:messages, resolved: resolvedMessages]
    }

    def deregisterListener() {
        CatServerSocket socket = catService.getServer()
        def msg = RequestUtilKt.unregisterListenerRequest(params.listenerId)
        def resmsg = socket.sendRequest(session.catId, msg, true)
        if (resmsg && resmsg.errorResponse.isEmpty()) {
            flash.message = "Listener ${params.listenerId} unregistered"
        } else {
            flash.error = "Error: ${resmsg}"
        }
        redirect(action: 'showReceived')
    }

    def submitListen() {
        GlobalMessageSink sink = catService.getMessageSink()
        def subscriptions = sink.getAllMessagesListenedTo(session.catId)
        def messageIds = []
        for (messageId in params) {
            try {
                def messageIdInt = messageId.key.toInteger()
                if (!subscriptions.contains(messageIdInt)) {
                    messageIds.add(messageIdInt)
                }
            } catch (NumberFormatException e) {
            }
        }
        CatServerSocket socket = catService.getServer()
        def msg = RequestUtilKt.listenForMessagesRequest(messageIds)
        def resmsg = socket.sendRequest(session.catId, msg, true)
        flash.message = "Listening for ${messageIds} from ${session.catId}"
        redirect(action: 'index')
    }

    def compose() {
        Integer id = params["id"].toInteger()
        def messageNote = MessageNotes.findWhere(messageId:  id.toLong())
        def msg = eIVIMessage.getEClass(id)
        def fields = eIVIMessage.reflectFieldNames(msg)
        def classAndValues = eIVIMessage.reflectInnerClassesWithValues(msg)
        def cmdGroup = IVIMessage.getCommandGroupEnum(msg.getID())
        def can = IVIMessage.isCanId(msg.getID())
        [message: msg, fields:fields, classes:classAndValues, group:cmdGroup, can:can, note:messageNote?.notes, notInteresting:messageNote?.notInteresting]
    }

    def upgrade() {
        CatServerSocket socket = catService.getServer()
        if (session.catId && params.url) {
            def response = socket.sendRequest(session.catId, upgradRequest(params.url), true)
            flash.message = "Upgrade response: $response"
        }
        [:]
    }

    def send() {
        if (params["messageId"]) {
            Integer id = params["messageId"].toInteger()
            CatServerSocket socket = catService.getServer()
            def msg = RequestUtilKt.simpleSendMessage(id)
            Messages.BaseCatUpload responseMessage
            try {
                responseMessage = socket.sendRequest(session.catId, msg, true)
                if (!responseMessage?.errorResponse?.isEmpty()) {
                    flash.error = "Failed to deliver message: ${responseMessage?.errorResponse}"
                }
            } catch (Exception e) {
                flash.error = "Failed to deliver message: ${e.message}"
            }
        }
        [:]
    }

    def status() {
        CatServerSocket socket = catService.getServer()
        Integer messageId = params["id"].toInteger()
        def iviMessage = eIVIMessage.getEClass(messageId)
        if (!IVIMessage.isCanId(iviMessage.getID())) {
            flash.error = "Only CAN messages can be asked for"
            redirect(action: 'compose', params: [id:messageId])
            return
        }
        def responseMessage
        try {
            responseMessage = socket.sendRequest(session.catId, statusAsk(messageId), true)
        } catch (Exception e) {
            flash.error = "Failed to ask message: ${e.message}"
            redirect(action: 'compose', params: [id:messageId])
            return
        }
        def msg = null
        if (responseMessage.queryResponse && responseMessage.queryResponse.id != 0) {
            msg = createIviMessage(responseMessage.queryResponse)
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
            flash.error = "Can't create message with ID $messageId "
            redirect(action: 'compose', params: [id:messageId])
        } else {
            def time = System.currentTimeMillis()
            try {
                def reply = socket.sendIVIMessage(catId, messageInstance, params.tmuMessage == "on")
                def taken = System.currentTimeMillis() - time
                if (!reply.errorResponse.isEmpty()) {
                    flash.error = "Message ${messageInstance} sent to $catId with failure $reply in $taken millis :("
                } else {
                    flash.message = "Message ${messageInstance} sent to $catId with result $reply in $taken millis :)"
                }
            } catch (Exception e) {
                flash.error = "Error sending message ${e.message}"
                return
            }
        }
        redirect(action: 'compose', params: [id:messageId])
    }
}
