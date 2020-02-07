package kiacathost

class BootStrap {
    def catServerSocket

    def init = { servletContext ->
        catServerSocket = new CatServerSocket()
        catServerSocket.init()
    }
    def destroy = {
        catServerSocket.destroy()
    }
}
