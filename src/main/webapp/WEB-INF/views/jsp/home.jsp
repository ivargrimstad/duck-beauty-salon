<%--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
--%>
<%@ page pageEncoding="UTF-8" %>
<%@ include file="header.jspf" %>
<section class="hero">
  <div>
    <h1>Fabulous feathers, one duck at a time.</h1>
    <p>${fn:escapeXml(salon.tagline)}${' '}${appointmentCount} ducks are already in the book.</p>
    <p>
      <a class="button" href="${mvc.uri('book')}">Book a preening</a>
      <a class="button secondary" href="#treatments">See the menu</a>
    </p>
  </div>
  <div class="special">
    <div class="label">Today's special</div>
    <h3>${special.emoji}${' '}${fn:escapeXml(special.name)}</h3>
    <p>${fn:escapeXml(special.description)}</p>
    <%-- mvc.uri() builds links from @UriRef names, query parameters included --%>
    <a href="${mvc.uri('book', {'treatment': special.slug})}">Book it &rarr;</a>
  </div>
</section>

<h2 id="treatments">The treatment menu</h2>
<div class="grid">
  <c:forEach var="t" items="${treatments}">
    <article class="card">
      <c:if test="${t.tagged}"><span class="tag">${t.tag}</span></c:if>
      <span class="emoji">${t.emoji}</span>
      <h3>${fn:escapeXml(t.name)}</h3>
      <p>${fn:escapeXml(t.description)}</p>
      <div class="meta">
        <span>${t.minutes} min · <span class="price">${t.price} breadcrumbs</span></span>
        <a href="${mvc.uri('book', {'treatment': t.slug})}">Book</a>
      </div>
    </article>
  </c:forEach>
</div>

<h2>Meet the stylists</h2>
<div class="grid stylists">
  <c:forEach var="s" items="${stylists}">
    <article class="card">
      <span class="emoji">${s.emoji}</span>
      <div>
        <h3>${fn:escapeXml(s.name)}</h3>
        <div class="title">${fn:escapeXml(s.title)}</div>
        <p>${fn:escapeXml(s.bio)}</p>
      </div>
    </article>
  </c:forEach>
</div>
<%@ include file="footer.jspf" %>
