<%@ page import="com.lge.ivi.IVIMessage" %>
<!doctype html>
<html>
<head>
    <meta name="layout" content="main"/>
    <title>Welcome to Grails</title>
</head>
<body>
<content tag="nav">
</content>

<div class="svg" role="presentation">
    <div class="grails-logo-container">
        <asset:image src="grails-cupsonly-logo-white.svg" class="grails-logo"/>
    </div>
</div>

<div id="content" role="main">
    <section class="row colset-2-its">
        <h1>IVI messages</h1>
        <div id="controllers" role="navigation">
            <h2>Open connections:</h2>
            <table>
                <tr><th>ID</th><th>Opened</th><th>Last message</th></tr>
                <g:each var="connection" in="${connections}">
                    <tr>
                      <td>${connection.key}</td>
                      <td>${connection.value.connectedAt}</td>
                      <td>${connection.value.lastMessage}</td>
                    </tr>
                </g:each>
            </table>
        </div>
    </section>
</div>

</body>
</html>
