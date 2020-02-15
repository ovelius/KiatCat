package kiacathost

import static kiacathost.RequestUtilKt.getLogRequest
import static kiacathost.RequestUtilKt.upgradRequest

class SocketController {
    def catService

    def index() {
        CatServerSocket socket = catService.getServer()

        if (params.ping) {
            socket.sendPing(params.ping)
        }

        def time = System.currentTimeMillis()
        [connections : socket.getAllConnections(), time:time]
    }

    def getlog() {
        CatServerSocket socket = catService.getServer()
        def response = socket.sendRequest(session.catId, getLogRequest(), true)
        def log
        if (response && !response.getFileLog().isEmpty()) {
            log = response.getFileLog()
        } else {
            flash.error = "Empty log response: ${response}"
        }
        [log:log]
    }
}
