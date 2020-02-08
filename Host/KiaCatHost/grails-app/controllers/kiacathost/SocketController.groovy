package kiacathost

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
}
