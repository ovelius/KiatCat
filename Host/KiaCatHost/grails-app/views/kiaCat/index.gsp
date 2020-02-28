<!DOCTYPE html>
<html>
    <head>
        <meta name="layout" content="main" />
        <g:set var="entityName" value="${message(code: 'kiaCat.label', default: 'KiaCat')}" />
        <title><g:message code="default.list.label" args="[entityName]" /></title>
    </head>
    <body>
        <a href="#list-kiaCat" class="skip" tabindex="-1"><g:message code="default.link.skip.label" default="Skip to content&hellip;"/></a>
        <div class="nav" role="navigation">
            <ul>
                <li><a class="home" href="${createLink(uri: '/')}"><g:message code="default.home.label"/></a></li>
                <li><g:link class="create" action="create"><g:message code="default.new.label" args="[entityName]" /></g:link></li>
            </ul>
        </div>
        <div id="list-kiaCat" class="content scaffold-list" role="main">
            <h1><g:message code="default.list.label" args="[entityName]" /></h1>
            <g:if test="${flash.message}">
                <div class="message" role="status">${flash.message}</div>
            </g:if>

            <table>
                <thead>
                     <tr>
                        <th class="sortable" ><a href="/kiaCat/index?sort=catId&amp;max=10&amp;order=asc">Cat Id</a></th>
                        <th class="sortable" ><a href="/kiaCat/index?sort=owner&amp;max=10&amp;order=asc">Owner</a></th>
                        <th class="sortable" ><a href="/kiaCat/index?sort=registered&amp;max=10&amp;order=asc">Registered</a></th>
                        <th class="sortable" ><a href="/kiaCat/index?sort=lastSeen&amp;max=10&amp;order=asc">Last Seen</a></th>
                    </tr>
                </thead>

             <g:each var="cat" in="${kiaCatList}">
                <tbody>
                <tr class="even">
                            <td><g:link action="show" id="${cat.id}">${cat.catId}</g:link></td>
                            <td>${cat.owner}</td>
                            <td><g:formatDate date="${new Date(cat.registered)}" type="datetime" style="MEDIUM"/></td>
                            <td><g:formatDate date="${new Date(cat.lastSeen)}" type="datetime" style="MEDIUM"/></td>
                </tr>
                </tbody>
             </g:each>
         </table>

            <div class="pagination">
                <g:paginate total="${kiaCatCount ?: 0}" />
            </div>
        </div>
    </body>
</html>