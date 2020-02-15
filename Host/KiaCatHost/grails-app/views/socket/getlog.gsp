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
        <h1>Log file</h1>
        <g:textArea name="notes" value="${log}" rows="100" style="width:100%" />
</div>

</body>
</html>
