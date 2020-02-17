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
        <h1>IVI messages</h1>
        <div id="controllers" role="navigation">
          <g:form action="submitListen">
            <h2>Available Controllers:</h2>
            <table>
                <tr><th>Name</th><th>Request</th><th>Command group</th><th>Listen</th><th>Notes</th></tr>
                <g:each var="msg" in="${messages}">
                    <tr>
                      <td><g:link action="compose" id="${msg.getID()}">${msg}</g:link></td>
                      <td>${IVIMessage.isRequest(msg.getID())}</td>
                      <td><g:link params="${['filter':IVIMessage.getCommandGroupEnum(msg.getID()).toString()]}">${IVIMessage.getCommandGroupEnum(msg.getID())}</g:link></td>
                      <td><input type="checkbox"
                            ${subscriptions.contains(msg.getID()) ? 'checked="checked"' : ''}
                            name="${msg.getID()}" />
                      </td>
                      <td>${notes[msg.getID()]}</td>
                    </tr>
                </g:each>
            </table>
            <g:submitButton name="submit" value="Listen for messages" />
            </g:form>
        </div>
    </section>
</div>

</body>
</html>
