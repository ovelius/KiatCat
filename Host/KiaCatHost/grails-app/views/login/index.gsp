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
        <g:form action="setcat">
        <h1>Select your cat</h1>
            <div id="controllers" role="navigation">
                <h2>Destination cat:</h2>
                <g:select name="catId" from="${cats}" />
                <g:submitButton name="update" value="Post message" />
            </div>
        </g:form>
    </section>
</div>

</body>
</html>
