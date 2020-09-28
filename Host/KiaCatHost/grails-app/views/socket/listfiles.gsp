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
        <h1>Contents of ${directory}</h1>
        <ul>
          <g:each in="${contents}">
            <g:if test="${it.getIsDirectory()}">
              <li><g:link action="listfiles" params="[dir: (directory + "/" + it.getName()) ]">${it.getName()}</g:link></li>
            </g:if>
            <g:else>
              <li><g:link action="getfile" params="[filename: (directory + "/" + it.getName()) ]">${it.getName()} (Download)</g:link></li>
            </g:else>
          </g:each>
        </ul>
</div>

</body>
</html>
