package kiacathost

class SocketController {
    def catService

    def index() {
        CatServerSocket socket = catService.getServer()
        def time = System.currentTimeMillis()
        [connections : socket.getAllConnections(), time:time]
    }
}
