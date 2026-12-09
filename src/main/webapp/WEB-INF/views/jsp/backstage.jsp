<%--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
--%>
<%@ page pageEncoding="UTF-8" %>
<%@ include file="header.jspf" %>
<h1>Backstage</h1>
<p>${availableCount} of ${fn:length(allEngines)} view engines are available right now. You are looking at <strong>${engine.name}</strong>.</p>

<div class="aside">
  <h3>How does the switch work?</h3>
  <ul>
    <li>Controllers return logical view names such as <code>"home"</code>, without an extension.</li>
    <li>Krazo asks every <code>ViewEngine</code> CDI bean if it <code>supports("home")</code>. Only the salon's <code>SwitchingViewEngine</code> does.</li>
    <li>It looks up the engine you picked (<code>?engine=</code>, kept in a <code>@SessionScoped</code> bean) and hands it the view as <code>${engine.key}/home${engine.extension}</code>.</li>
    <li>An engine is listed when its CDI bean exists, that is, when its Krazo Extensions jar is in <code>WEB-INF/lib</code>.</li>
  </ul>
</div>

<h2>The engines</h2>
<div class="table-wrap">
  <table>
    <thead>
      <tr><th>Engine</th><th>Syntax</th><th>Extension</th><th>Class</th><th>@Priority</th><th>Renders</th><th>Average</th><th>Last</th><th></th></tr>
    </thead>
    <tbody>
      <c:forEach var="e" items="${allEngines}">
        <tr class="${e.active ? 'active' : ''}">
          <td><strong>${e.name}</strong><span class="sub">${fn:escapeXml(e.tagline)}</span></td>
          <td><code>${fn:escapeXml(e.syntax)}</code></td>
          <td><code>${e.extension}</code></td>
          <td>${e.simpleClassName}<span class="sub">${e.artifact}</span></td>
          <td>${e.priority}</td>
          <td>${e.renders}</td>
          <td>${e.average}</td>
          <td>${e.last}</td>
          <td>
            <c:choose>
              <c:when test="${e.active}"><span class="yes">active</span></c:when>
              <c:when test="${e.available}"><a href="${e.switchUrl}">use</a></c:when>
              <c:otherwise><span class="no">not installed</span></c:otherwise>
            </c:choose>
          </td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</div>
<c:if test="${not empty unknownEngines}">
  <p>Also found, but without salon templates: <c:forEach var="u" items="${unknownEngines}"><code>${u}</code> </c:forEach></p>
</c:if>

<h2>Side by side</h2>
<p>The same home page, rendered by every engine at once with <code>?preview=</code>.</p>
<div class="previews">
  <c:forEach var="e" items="${engines}">
    <div class="preview">
      <header><strong>${e.name}</strong><a href="${e.switchUrl}">use this one</a></header>
      <div class="frame"><iframe src="${e.previewUrl}" loading="lazy" title="${e.name} preview" tabindex="-1"></iframe></div>
    </div>
  </c:forEach>
</div>

<h2>Latest Jakarta MVC events</h2>
<p>Observed with plain CDI <code>@Observes</code> methods. Preview requests are left out.</p>
<div class="table-wrap events">
  <table>
    <thead><tr><th>Time</th><th>Event</th><th>Detail</th></tr></thead>
    <tbody>
      <c:forEach var="ev" items="${events}">
        <tr><td>${ev.time}</td><td>${ev.type}</td><td>${fn:escapeXml(ev.detail)}</td></tr>
      </c:forEach>
    </tbody>
  </table>
</div>
<%@ include file="footer.jspf" %>
