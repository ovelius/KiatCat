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
    <g:if test="${flash.message}">
      <div class="message" role="status">${flash.message}</div>
    </g:if>
    <section class="row colset-2-its">
        <g:form action="submit">
        <g:hiddenField name="messageId" value="${message.getID()}" />
        <h1>Message ${message}</h1>
        <div id="controllers" role="navigation">
            <h2>Destination cat:</h2>
            <g:select name="catId"
                      from="${cats}"
                       />
            <h2>Data</h2>
            <p>isRequest: ${IVIMessage.isRequest(message.getID())}</p>
            <p>CommandGroup: ${IVIMessage.getCommandGroupEnum(message.getID())}</p>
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
        </div>
        </g:form>
    </section>
</div>

</body>
</html>
