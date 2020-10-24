package kiacathost

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import java.security.MessageDigest;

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
        String userEmail = idToken.payload.getEmail()

        for (cat in kiaCatService.list([max:100])) {
            String hash = sha256(cat.catId + userEmail)
            if (hash.equals(cat.owner)) {
                session.catId = cat.catId
                redirect(controller:'catStatus', action: 'index')
                return
            } else {
                System.err.println("$hash was not $cat.owner")
            }
        }

        render "Nothing registered for ${userEmail} :("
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

    def String sha256(String input) {
        def HEX_CHARS = "0123456789ABCDEF"
        byte[] bytes = MessageDigest
                .getInstance("SHA-256")
                .digest(input.getBytes())
        def result = new StringBuilder(bytes.length * 2)

        bytes.each {
            def i = it.toInteger()
            result.append(HEX_CHARS[i >> 4 & 0x0f])
            result.append(HEX_CHARS[i & 0x0f])
        }
        return result.toString()
    }
}
