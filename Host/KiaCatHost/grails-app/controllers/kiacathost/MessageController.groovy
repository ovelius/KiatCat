package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage

class MessageController {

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
}
