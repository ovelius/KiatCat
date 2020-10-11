package kiacathost

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;

class LoginController {
    private static String CLIENT_ID = "810593016326-khnhm9thgkv5qpjtpumgq19g4i1kvd8u.apps.googleusercontent.com"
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

    def verifyAccount() {
        GoogleIdTokenVerifier verifier =
                new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new JacksonFactory())
                  .setAudience(Collections.singletonList(CLIENT_ID))
                  .build();
        GoogleIdToken idToken = verifier.verify(params.token);

        if (idToken) {
            render "all good :)"
        } else {
            render "failed :("
        }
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
