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
            <g:if test="${can}">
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
                <tr>
                  <td>Send to TMU</td>
                  <td><g:checkBox name="tmuMessage" /></td>
                </tr>
            <table>
            <g:submitButton name="update" value="Post message to Cat" />
            <h2>All values:</h2>
            <p>${classes}</p>
        </div>
        </g:form>

       <h2>Notes:</h2>
       <g:form action="submitNote">
         <g:hiddenField name="id" value="${message.getID()}" />
         <p><g:checkBox name="notInteresting" value="${notInteresting}" /> boooring message</p>
         <g:textArea name="notes" value="${note}" rows="5" cols="40"/>
         <g:submitButton name="update" value="Post updated note" />
       </g:form>
    </section>
</div>

</body>
</html>
