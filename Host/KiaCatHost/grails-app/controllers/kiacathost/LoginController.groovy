package kiacathost

class LoginController {
    def catService
    def kiaCatService

    def index() {
        CatServerSocket socket = catService.getServer()
        def dbCats = kiaCatService.list(params)
        Set cats = []
        for (cat in dbCats) {
            cats.add(cat.catId)
        }
        for (cat in socket.allConnections.keySet()) {
            cats.add(cat)
        }
        [cats: cats]
    }

    def setcat() {
        if (!params.catId) {
            flash.error = "Invalid CatId"
            redirect(action: 'index')
            return
        }
        session.catId = params.catId
        flash.message = "Default cat set to $session.catId"
        redirect(controller:'catStatus', action: 'index')
    }
}
