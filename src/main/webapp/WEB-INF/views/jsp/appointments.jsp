<%--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
--%>
<%@ page pageEncoding="UTF-8" %>
<%@ include file="header.jspf" %>
<c:if test="${not empty confirmation}">
  <div class="alert success">🦆 ${fn:escapeXml(confirmation)}</div>
</c:if>
<h1>The appointment book</h1>
<p>${fn:length(appointments)} ducks in the book, newest first.</p>
<div class="table-wrap">
  <table>
    <thead>
      <tr><th>#</th><th>Duck</th><th>Treatment</th><th>Stylist</th><th>When</th><th>Feathers</th><th>Booked via</th></tr>
    </thead>
    <tbody>
      <c:forEach var="a" items="${appointments}">
        <tr>
          <td>${a.number}</td>
          <td>
            <%-- Jakarta MVC's own encoders: mvc.encoders.html() --%>
            <strong>${mvc.encoders.html(a.duckName)}</strong>
            <span class="sub">${mvc.encoders.html(a.species)}<c:if test="${a.extraFluffy}"> · extra fluffy ☁️</c:if></span>
            <c:if test="${a.withNotes}"><span class="sub">“${mvc.encoders.html(a.notes)}”</span></c:if>
          </td>
          <td>${a.treatment.emoji}${' '}${fn:escapeXml(a.treatment.name)}</td>
          <td>${fn:escapeXml(a.stylist.name)}</td>
          <td>${a.day}<span class="sub">${a.slot}</span></td>
          <td>${a.featherCount}</td>
          <td>${a.bookedWith}</td>
        </tr>
      </c:forEach>
      <c:if test="${empty appointments}">
        <tr><td colspan="7">No ducks booked yet. The pond is quiet.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>
<p><a class="button" href="${mvc.uri('book')}">Book another duck</a></p>
<%@ include file="footer.jspf" %>
