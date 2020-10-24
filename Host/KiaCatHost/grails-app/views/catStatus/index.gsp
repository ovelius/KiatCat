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
  <h1>Status</h1>
  <g:form action="updateChargeLimit">
      <table>
        <tr>
          <td>Distance to empty (GOM)</td><td>${data.dteKm} km</td>
        </tr>
        <tr>
          <td>Current charge</td><td>${data.batteryPercent}%</td>
        </tr>
        <tr>
          <td>AC charge limit</td><td><g:textField name="acLimit" value="${data.acPercent}" />%</td>
        </tr>
        <tr><td>DC charge limit</td>
          <td><g:textField name="dcLimit" value="${data.dcPercent}" />%</td>
        </tr>
        <tr><td>12 Volt battery voltage</td><td>${voltage12} V</td></tr>
      <table>
      <g:submitButton name="update" value="Update limits" />
  </g:form>
</div>

</body>
</html>
