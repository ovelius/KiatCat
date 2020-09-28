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
        <h1>Settings</h1>
        <div id="controllers" role="navigation">
          <table>
            <g:each in="${settings}" >
              <tr>
                <th>${it.key}</th>
                <td>
                    <g:if test="${it.value == 'false' || it.value == 'true'}">
                        <g:link action="settings" params="[boolSetting: it.value == 'true' ? 'false' : 'true',
                                                                     boolSettingKey: it.key]">
                          ${it.value}
                        </g:link>
                    </g:if>
                    <g:else>
                      <td>${it.value}</td>
                    </g:else>
                </td>
              </tr>
            </g:each>
          </table>
        </div>
    </section>
</div>

</body>
</html>
