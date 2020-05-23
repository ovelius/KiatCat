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
        <h1>Send by ID</h1>
        <g:form action="send" method="GET">
             <input name="messageId" value="${params['messageId']}"/>
             <g:submitButton name="submit" value="Send message ID" />
        </g:form>
    </section>
</div>

</body>
</html>
