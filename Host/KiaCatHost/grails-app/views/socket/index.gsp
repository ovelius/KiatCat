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


<div id="content" role="main">
    <section class="row colset-2-its">
        <h1>Open connections</h1>
        <div id="controllers" role="navigation">
            <h2>Open connections:</h2>
            <table>
                <tr><th>ID</th><th>Opened</th><th>Last message</th><th>Ping</th></tr>
                <g:each var="connection" in="${connections}">
                    <tr>
                      <td><g:link controller="kiaCat">${connection.key}</g:link></td>
                      <td>${connection.value.connectedAt}</td>
                      <td>${connection.value.lastMessage}</td>
                      <td><g:link params="${[ping:connection.key]}">Ping</g:link></td>
                    </tr>
                </g:each>
            </table>
        </div>
    </section>
</div>

</body>
</html>
