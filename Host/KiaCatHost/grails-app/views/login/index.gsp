<%@ page import="com.lge.ivi.IVIMessage" %>
<!doctype html>
<html>
<head>
    <meta name="layout" content="main"/>
    <meta name="google-signin-scope" content="profile email">
    <meta name="google-signin-client_id" content="810593016326-khnhm9thgkv5qpjtpumgq19g4i1kvd8u.apps.googleusercontent.com">
    <script src="https://apis.google.com/js/platform.js" async defer></script>
    <title>Welcome to Grails</title>
</head>
<body>
<content tag="nav">
</content>

<div class="g-signin2" data-onsuccess="onSignIn" data-theme="dark"></div>
    <script>
      function onSignIn(googleUser) {
        // The ID token you need to pass to your backend:
        var id_token = googleUser.getAuthResponse().id_token;
        document.getElementById('token').value = id_token;
        if (window.location.search.indexOf('noredirect') == -1) {
          document.getElementById("accountForm").submit();
        }
      }
    </script>

<div id="content" role="main">
    <section class="row colset-2-its">
        <g:form action="setcat">
        <h1>Select your cat</h1>
            <div id="controllers" role="navigation">
                <h2>Destination cat:</h2>
                <g:select name="catId" from="${cats}" />
                <g:submitButton name="update" value="Post message" />
            </div>
        </g:form>

        <g:form action="verifyAccount" name="accountForm" >
        <h1>Verify your account :)</h1>
            <div id="controllers" role="navigation">
                <h2>Destination cat:</h2>
                <input type="hidden" id="token" name="token" />
                <g:submitButton name="update" value="Login" />
            </div>
        </g:form>
    </section>
</div>

</body>
</html>
