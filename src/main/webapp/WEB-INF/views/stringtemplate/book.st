/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
book(title, salon, base, path, css, logo, nav, engine, engines, template, csrf, form, errors, errorList, speciesOptions, stylistOptions, treatmentOptions, slotOptions) ::= <<
$header()$
<h1>Book a preening session</h1>
$if(errorList)$
<div class="alert error">
  <strong>Ruffled feathers!</strong> Please check the form:
  <ul>$errorList:{m | <li>$h(m)$</li>}$</ul>
</div>
$endif$
<div class="form-layout">
  <form class="booking" method="post" action="$base$/book">
    <input type="hidden" name="$csrf.name$" value="$csrf.token$">

    $field(name="duckName", label="Your name", wide=true, control={<input type="text" id="duckName" name="duckName" value="$h(form.duckName)$" placeholder="e.g. Sir Quacks-a-Lot">})$
    $field(name="species", label="Species", wide=false, control={<select id="species" name="species">$options(speciesOptions)$</select>})$
    $field(name="stylist", label="Stylist", wide=false, control={<select id="stylist" name="stylist">$options(stylistOptions)$</select>})$
    $field(name="treatment", label="Treatment", wide=true, control={<select id="treatment" name="treatment">$options(treatmentOptions)$</select>})$
    $field(name="day", label="Day", wide=false, control={<input type="date" id="day" name="day" value="$h(form.day)$">})$
    $field(name="slot", label="Time", wide=false, control={<select id="slot" name="slot">$options(slotOptions)$</select>})$
    $field(name="featherCount", label="Feather count (roughly)", wide=false, control={<input type="text" id="featherCount" name="featherCount" value="$form.featherCount$" inputmode="numeric"> <span class="hint">Most ducks have 10 000 to 12 000.</span>})$
    <div class="field checkbox">
      <input type="checkbox" id="extraFluffy" name="extraFluffy" value="true"$if(form.extraFluffy)$ checked$endif$>
      <label for="extraFluffy">Make it extra fluffy ☁️</label>
    </div>
    $field(name="notes", label="Notes for your stylist", wide=true, control={<textarea id="notes" name="notes" rows="3" placeholder="Left wing first, please.">$h(form.notes)$</textarea>})$

    <div class="actions">
      <button class="button" type="submit">Book my session</button>
      <span class="hint">Booked with $engine.name$.</span>
    </div>
  </form>

  <aside class="aside">
    <h3>Under the feathers</h3>
    <ul>
      <li>Every field is the template <code>field(name, label, wide, control)</code>, with the control passed in as an anonymous template.</li>
      <li><code>@MvcBinding</code> puts conversion and validation errors in a <code>BindingResult</code>. Type <em>lots</em> as the feather count to try it.</li>
      <li><code>@PondDay</code> is a custom Bean Validation constraint: no Mondays, no past days.</li>
      <li><code>@CsrfProtected</code> checks the hidden <code>$csrf.name$</code> field.</li>
    </ul>
  </aside>
</div>
$footer()$
>>
