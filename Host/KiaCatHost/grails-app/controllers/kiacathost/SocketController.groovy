package kiacathost

import static kiacathost.RequestUtilKt.getLogRequest
import static kiacathost.RequestUtilKt.listDirRequest
import static kiacathost.RequestUtilKt.upgradRequest
import static kiacathost.RequestUtilKt.downloadFileRequest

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

    def getfile() {
        CatServerSocket socket = catService.getServer()
        def resp = socket.sendRequestTimeout(session.catId, downloadFileRequest(params.filename), true, 90000)
        if (resp && !resp.errorResponse.isEmpty()) {
            flash.error = "Error: ${resp}"
            return
        }

        response.setContentType("application/octet-stream")
        response.setHeader("Content-disposition", "filename=${params.filename}")
        response.outputStream << resp.fileOperationResponse.fileData.toByteArray()
        return
    }

    def listfiles() {
        def dir = params.dir ?: "."
        CatServerSocket socket = catService.getServer()
        def response = socket.sendRequest(session.catId, listDirRequest(dir), true)
        if (response && !response.errorResponse.isEmpty()) {
            flash.error = "Error: ${response}"
        }
        [contents:response.fileOperationResponse.getDirectoryItemList(), directory:dir]
    }
}
