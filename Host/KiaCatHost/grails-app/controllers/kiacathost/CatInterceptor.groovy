package kiacathost


class CatInterceptor {
    def catService

    CatInterceptor() {
        matchAll()
                .excludes(controller:"login")
                .excludes(controller:"kiaCat")
    }
    boolean before() {
        if (!(session?.catId?.length() > 0)) {
            redirect(controller:'login')
            return false
        }
        true
    }

    boolean after() {
        CatServerSocket socket = catService.getServer()
        if (model && session.catId) {
          model.catOnline = socket.hasConnectionTo(session.catId)
        }
        true
    }

    void afterView() {
        // no-op
    }
}
