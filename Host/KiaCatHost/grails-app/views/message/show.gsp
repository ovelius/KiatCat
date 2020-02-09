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
        <h1>Message ${message}</h1>
        <div id="controllers" role="navigation">
            <h2>Data</h2>
            <p>isRequest: ${IVIMessage.isRequest(message.getID())}</p>
            <p>CommandGroup: ${IVIMessage.getCommandGroupEnum(message.getID())}</p>
            <p>SubGroup: ${IVIMessage.getSubGroup(message.getID())}</p>
            <g:link action="compose" params="[id: message.getID()]">Compose message </g:link>
            <h2>Fields:</h2>
            <ul>
                <g:each var="f" in="${fields}">
                    <li>
                        ${f}
                    </li>
                </g:each>
            </ul>
            <h2>Classes:</h2>
            <ul>
                <g:each var="f" in="${classes}">
                    <li>
                    <g:if test="${f.startsWith("Class:")}">
                         <b>${f}</b>
                    </g:if>
                    <g:else>
                         ${f}
                    </g:else>
                    </li>
                </g:each>
            </ul>
        </div>
    </section>
</div>

</body>
</html>
