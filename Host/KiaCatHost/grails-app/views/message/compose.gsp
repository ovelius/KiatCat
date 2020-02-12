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
        <g:form action="submit">
        <g:hiddenField name="messageId" value="${message.getID()}" />
        <h1>Message ${message}</h1>
        <div id="controllers" role="navigation">
            <h2>Destination cat: <g:link controller='login'>${session.catId} ${catOnline ? "[ONLINE]" : "[OFFLINE]"}</g:link></h2>
            <h2>Data</h2>
            <p>isRequest: ${IVIMessage.isRequest(message.getID())}</p>
            <g:if test="${group == IVIMessage.CommandGroupEnum.ASK_STATUS}">
              <p>CommandGroup: <g:link action="status" id="${message.getID()}">${group}</g:link></p>
            </g:if>
            <g:else>
              <p>CommandGroup: ${group}</p>
            </g:else>
            <p>SubGroup: ${IVIMessage.getSubGroup(message.getID())}</p>
            <h2>Fields:</h2>
            <table>
                <g:each var="f" in="${fields}">
                    <tr>
                       <td>${f}</td>
                       <td><g:textField name="${f}" value="0" /></td>
                       <td><g:each var="val" in="${classes[f.toLowerCase()]}">${val}, </g:each></td>
                    </tr>
                </g:each>
            <table>
            <g:submitButton name="update" value="Post message" />
            <h2>All values:</h2>
            ${classes}
        </div>
        </g:form>
    </section>
</div>

</body>
</html>
