<#ftl output_format="HTML">
<#--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
-->
<#import "layout.ftl" as layout>
<@layout.page>
  <h1>Book a preening session</h1>
  <#if errorList?has_content>
    <div class="alert error">
      <strong>Ruffled feathers!</strong> Please check the form:
      <ul><#list errorList as m><li>${m}</li></#list></ul>
    </div>
  </#if>
  <div class="form-layout">
    <form class="booking" method="post" action="${base}/book">
      <input type="hidden" name="${mvc.csrf.name}" value="${mvc.csrf.token}">

      <@layout.field name="duckName" label="Your name" wide=true>
        <input type="text" id="duckName" name="duckName" value="${form.duckName}" placeholder="e.g. Sir Quacks-a-Lot">
      </@layout.field>
      <@layout.field name="species" label="Species"><@layout.select name="species" options=speciesOptions/></@layout.field>
      <@layout.field name="stylist" label="Stylist"><@layout.select name="stylist" options=stylistOptions/></@layout.field>
      <@layout.field name="treatment" label="Treatment" wide=true><@layout.select name="treatment" options=treatmentOptions/></@layout.field>
      <@layout.field name="day" label="Day">
        <input type="date" id="day" name="day" value="${form.day}">
      </@layout.field>
      <@layout.field name="slot" label="Time"><@layout.select name="slot" options=slotOptions/></@layout.field>
      <@layout.field name="featherCount" label="Feather count (roughly)">
        <#-- ?c prints a number for computers: 10000, not 10,000 -->
        <input type="text" id="featherCount" name="featherCount" value="${form.featherCount?c}" inputmode="numeric">
        <span class="hint">Most ducks have 10 000 to 12 000.</span>
      </@layout.field>
      <div class="field checkbox">
        <input type="checkbox" id="extraFluffy" name="extraFluffy" value="true"<#if form.extraFluffy> checked</#if>>
        <label for="extraFluffy">Make it extra fluffy ☁️</label>
      </div>
      <@layout.field name="notes" label="Notes for your stylist" wide=true>
        <textarea id="notes" name="notes" rows="3" placeholder="Left wing first, please.">${form.notes}</textarea>
      </@layout.field>

      <div class="actions">
        <button class="button" type="submit">Book my session</button>
        <span class="hint">Booked with ${engine.name}.</span>
      </div>
    </form>

    <aside class="aside">
      <h3>Under the feathers</h3>
      <ul>
        <li>Each field is a FreeMarker macro, <code>&lt;@layout.field&gt;</code>, that knows how to show its own error.</li>
        <li><code>@MvcBinding</code> puts conversion and validation errors in a <code>BindingResult</code>. Type <em>lots</em> as the feather count to try it.</li>
        <li><code>@PondDay</code> is a custom Bean Validation constraint: no Mondays, no past days.</li>
        <li><code>@CsrfProtected</code> checks the hidden <code>${mvc.csrf.name}</code> field.</li>
      </ul>
    </aside>
  </div>
</@layout.page>
