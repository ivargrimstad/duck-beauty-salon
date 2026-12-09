<%--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
--%>
<%@ page pageEncoding="UTF-8" %>
<%@ include file="header.jspf" %>
<h1>Book a preening session</h1>
<c:if test="${not empty errorList}">
  <div class="alert error">
    <strong>Ruffled feathers!</strong> Please check the form:
    <ul><c:forEach var="m" items="${errorList}"><li>${fn:escapeXml(m)}</li></c:forEach></ul>
  </div>
</c:if>
<div class="form-layout">
  <form class="booking" method="post" action="${mvc.uri('book')}">
    <%-- Krazo's CSRF token, checked because the controller method is @CsrfProtected --%>
    <input type="hidden" name="${mvc.csrf.name}" value="${mvc.csrf.token}">

    <div class="field wide ${not empty errors.duckName ? 'invalid' : ''}">
      <label for="duckName">Your name</label>
      <input type="text" id="duckName" name="duckName" value="${fn:escapeXml(form.duckName)}" placeholder="e.g. Sir Quacks-a-Lot">
      <c:if test="${not empty errors.duckName}"><span class="error">${fn:escapeXml(errors.duckName)}</span></c:if>
    </div>

    <div class="field ${not empty errors.species ? 'invalid' : ''}">
      <label for="species">Species</label>
      <select id="species" name="species">
        <c:forEach var="o" items="${speciesOptions}">
          <option value="${fn:escapeXml(o.value)}" ${o.selected ? 'selected' : ''}>${fn:escapeXml(o.label)}</option>
        </c:forEach>
      </select>
      <c:if test="${not empty errors.species}"><span class="error">${fn:escapeXml(errors.species)}</span></c:if>
    </div>

    <div class="field ${not empty errors.stylist ? 'invalid' : ''}">
      <label for="stylist">Stylist</label>
      <select id="stylist" name="stylist">
        <c:forEach var="o" items="${stylistOptions}">
          <option value="${o.value}" ${o.selected ? 'selected' : ''}>${fn:escapeXml(o.label)}</option>
        </c:forEach>
      </select>
      <c:if test="${not empty errors.stylist}"><span class="error">${fn:escapeXml(errors.stylist)}</span></c:if>
    </div>

    <div class="field wide ${not empty errors.treatment ? 'invalid' : ''}">
      <label for="treatment">Treatment</label>
      <select id="treatment" name="treatment">
        <c:forEach var="o" items="${treatmentOptions}">
          <option value="${o.value}" ${o.selected ? 'selected' : ''}>${fn:escapeXml(o.label)}</option>
        </c:forEach>
      </select>
      <c:if test="${not empty errors.treatment}"><span class="error">${fn:escapeXml(errors.treatment)}</span></c:if>
    </div>

    <div class="field ${not empty errors.day ? 'invalid' : ''}">
      <label for="day">Day</label>
      <input type="date" id="day" name="day" value="${fn:escapeXml(form.day)}">
      <c:if test="${not empty errors.day}"><span class="error">${fn:escapeXml(errors.day)}</span></c:if>
    </div>

    <div class="field ${not empty errors.slot ? 'invalid' : ''}">
      <label for="slot">Time</label>
      <select id="slot" name="slot">
        <c:forEach var="o" items="${slotOptions}">
          <option value="${fn:escapeXml(o.value)}" ${o.selected ? 'selected' : ''}>${fn:escapeXml(o.label)}</option>
        </c:forEach>
      </select>
      <c:if test="${not empty errors.slot}"><span class="error">${fn:escapeXml(errors.slot)}</span></c:if>
    </div>

    <div class="field ${not empty errors.featherCount ? 'invalid' : ''}">
      <label for="featherCount">Feather count (roughly)</label>
      <input type="text" id="featherCount" name="featherCount" value="${form.featherCount}" inputmode="numeric">
      <span class="hint">Most ducks have 10 000 to 12 000.</span>
      <c:if test="${not empty errors.featherCount}"><span class="error">${fn:escapeXml(errors.featherCount)}</span></c:if>
    </div>

    <div class="field checkbox">
      <input type="checkbox" id="extraFluffy" name="extraFluffy" value="true" ${form.extraFluffy ? 'checked' : ''}>
      <label for="extraFluffy">Make it extra fluffy ☁️</label>
    </div>

    <div class="field wide ${not empty errors.notes ? 'invalid' : ''}">
      <label for="notes">Notes for your stylist</label>
      <textarea id="notes" name="notes" rows="3" placeholder="Left wing first, please.">${fn:escapeXml(form.notes)}</textarea>
      <c:if test="${not empty errors.notes}"><span class="error">${fn:escapeXml(errors.notes)}</span></c:if>
    </div>

    <div class="actions">
      <button class="button" type="submit">Book my session</button>
      <span class="hint">Booked with ${engine.name}.</span>
    </div>
  </form>

  <aside class="aside">
    <h3>Under the feathers</h3>
    <ul>
      <li><code>@BeanParam</code> fields with <code>@MvcBinding</code> put conversion and validation errors in a <code>BindingResult</code> instead of failing with a 400. Type <em>lots</em> as the feather count to try it.</li>
      <li><code>@PondDay</code> is a custom Bean Validation constraint: no Mondays, no past days.</li>
      <li><code>@CsrfProtected</code> checks the hidden <code>${mvc.csrf.name}</code> field.</li>
      <li>After booking, a <code>@RedirectScoped</code> bean carries the confirmation across the redirect.</li>
    </ul>
  </aside>
</div>
<%@ include file="footer.jspf" %>
