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
        <h1>IVI messages received </h1>
        <div id="controllers" role="navigation">
            <table>
                <tr><th>ListenerId</th><th>Time</th><th>MessageId</th><th>Data</th><th>Protobuf</th></tr>
                <g:each status="i" var="msg" in="${messages}">
                    <tr>
                        <td>
                            <g:link action="deregisterListener"
                                params="${[listenerId:msg.message.listenerId]}">${msg.message.listenerId}
                            </g:link>
                        </td>
                      <td><g:formatDate date="${new Date(msg.time)}" type="datetime" style="SHORT" timeStyle="LONG"/></td>
                      <td>${resolved[i].messageID()}</td>
                      <td>${resolved[i]}</td>
                      <td>${msg.message}</td>
                    </tr>
                </g:each>
            </table>
        </div>
    </section>
</div>

</body>
</html>
