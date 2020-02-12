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
        <h1>Response to ${params.messageId} from ${params.catId}</h1>
        <div id="controllers" role="navigation">
            ${message}
        </div>
        <g:submitButton name="update" onclick="javascript:window.history.back();" value="Back" />
    </section>
</div>

</body>
</html>
