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
            <h2>Available Controllers:</h2>
            <table>
                <tr><th>Name</th><th>Request</th><th>Command group</th></tr>
                <g:each var="msg" in="${messages}">
                    <tr>
                      <td><g:link action="compose" id="${msg.getID()}">${msg}</g:link></td>
                      <td>${IVIMessage.isRequest(msg.getID())}</td>
                      <td>${IVIMessage.getCommandGroupEnum(msg.getID())}</td>
                    </tr>
                </g:each>
            </table>
        </div>
    </section>
</div>

</body>
</html>
