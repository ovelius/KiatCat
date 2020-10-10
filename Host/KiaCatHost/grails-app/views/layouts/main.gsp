<!doctype html>
<html lang="en" class="no-js">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge"/>
    <title>
        <g:layoutTitle default="Grails"/>
    </title>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <asset:link rel="icon" href="favicon.ico" type="image/x-ico"/>

    <asset:stylesheet src="application.css"/>

    <g:layoutHead/>
</head>

<body>
<nav class="navbar navbar-expand-lg navbar-dark navbar-static-top" role="navigation">
    <a class="navbar-brand" href="/#">
        ${session.catId} ${catOnline ? "[ONLINE]" : "[OFFLINE]"}</a>
    <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarContent" aria-controls="navbarContent" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
    </button>



    <div class="collapse navbar-collapse" aria-expanded="false" style="height: 0.8px;" id="navbarContent">
        <ul class="nav navbar-nav ml-auto">
            <g:pageProperty name="page.nav"/>
               <li class="dropdown">
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">Car Status <span class="caret"></span></a>
                    <ul class="dropdown-menu">
                        <li class="dropdown-item"><g:link controller="catStatus">Battery/charging status</g:link></li>
                        <li class="dropdown-item"><g:link controller="catStatus" action="locate">Location</g:link></li>
                        <li class="dropdown-item"><g:link controller="kiaCat" action="settings">App settings</g:link></li>
                        <li class="dropdown-item"><g:link controller="socket" action="getlog">Get log</g:link></li>
                        <li class="dropdown-item"><g:link controller="socket" action="listfiles">File browser</g:link></li>
                        <li class="dropdown-item"><g:link controller="login">Change car</g:link></li>
                        <li class="dropdown-item"><g:link controller="kiaCat">Manage cars</g:link></li>
                        <li class="dropdown-item"><g:link controller="socket">List connections</g:link></li>
                    </ul>
                </li>
                <li class="dropdown">
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">Messages<span class="caret"></span></a>
                    <ul class="dropdown-menu">
                        <li class="dropdown-item"><g:link controller="message">List messages</g:link></li>
                        <li class="dropdown-item"><g:link controller="message" action="send">Send by ID</g:link></li>
                        <li class="dropdown-item"><g:link controller="message" action="showReceived">Show received</g:link></li>
                        <li class="dropdown-item"><g:link controller="message" action="upgrade">Upgrade message</g:link></li>
                    </ul>
                </li>
        </ul>
    </div>
</nav>


<g:if test="${flash.message}">
  <div class="message" role="status">${flash.message}</div>
</g:if>

<g:if test="${flash.error}">
  <div class="errors" role="alert">${flash.error}</div>
</g:if>

<g:layoutBody/>

<div class="footer row" role="contentinfo">


</div>


<div id="spinner" class="spinner" style="display:none;">
    <g:message code="spinner.alt" default="Loading&hellip;"/>
</div>

<asset:javascript src="application.js"/>

</body>
</html>
