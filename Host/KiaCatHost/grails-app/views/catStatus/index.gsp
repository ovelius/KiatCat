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
  <table>
    <tr><td>Current charge</td><td>${data.batteryPercent}%</td></tr>
    <tr><td>AC charge limit</td><td>${data.acPercent}%</td></tr>
    <tr><td>DC charge limit</td><td>${data.dcPercent}%</td></tr>
  <table>
</div>

</body>
</html>
