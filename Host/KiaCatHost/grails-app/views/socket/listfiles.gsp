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
        <table>
          <tr><th>Name</th><th>Type</th><th>Size</th></tr>
          <g:each in="${contents}">
            <tr>
              <td>
                <g:if test="${it.getIsDirectory()}">
                  <g:link action="listfiles" params="[dir: (directory + "/" + it.getName()) ]">${it.getName()}</g:link>
                </g:if>
                <g:else>
                  <g:link action="getfile" params="[filename: (directory + "/" + it.getName()) ]">${it.getName()} (Download)</g:link>
                </g:else>
                <td>
                  ${it.getIsDirectory() ? 'Directory' : 'File'}
                </td>
                <td>${it.getSize()}</td>
              </td>
            </tr>
          </g:each>
        </table>
</div>

</body>
</html>
