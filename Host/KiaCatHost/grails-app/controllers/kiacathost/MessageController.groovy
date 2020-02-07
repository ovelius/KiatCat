package kiacathost

import com.lge.ivi.eIVIMessage
import com.lge.ivi.IVIMessage

class MessageController {

    def index() {
        //def messages =

        /*
        def byGroup = [:]
        messages.each{ it ->
            int group = IVIMessage.getCommandGroup(it.getID())
            if (!byGroup[group]) {
                byGroup[group] = []
            }
            byGroup[group].add(IVIMessage.isRequest()it.)
        }*/
        [messages:eIVIMessage.values()]
    }
}
