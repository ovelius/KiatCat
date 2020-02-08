package kiacathost

class BootStrap {
    def catService

    def init = { servletContext ->
        catService.init()
    }
    def destroy = {
        catService.destroy()
    }
}
