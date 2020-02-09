package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage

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

    def submit() {
        println("Params it $params")
    }
}
