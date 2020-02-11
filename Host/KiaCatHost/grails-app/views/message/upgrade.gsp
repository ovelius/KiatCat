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
        <g:form action="upgrade">
        <h1>Message ${message}</h1>
        <div id="controllers" role="navigation">
            <h2>Destination cat:</h2>
            <g:select name="catId"
                      from="${cats}"
                       />
            <h2>URL</h2>
            <g:textField name="url" value="" />
            <g:submitButton name="update" value="Post message" />
        </div>
        </g:form>
    </section>
</div>

</body>
</html>
