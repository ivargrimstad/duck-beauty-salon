/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
appointments(title, salon, base, path, css, logo, nav, engine, engines, template, appointments, confirmation) ::= <<
$header()$
$if(confirmation)$<div class="alert success">🦆 $h(confirmation)$</div>$endif$
<h1>The appointment book</h1>
<p>$length(appointments)$ ducks in the book, newest first.</p>
<div class="table-wrap">
  <table>
    <thead>
      <tr><th>#</th><th>Duck</th><th>Treatment</th><th>Stylist</th><th>When</th><th>Feathers</th><th>Booked via</th></tr>
    </thead>
    <tbody>
      $appointments:{a |
      <tr>
        <td>$a.number$</td>
        <td>
          <strong>$h(a.duckName)$</strong>
          <span class="sub">$h(a.species)$$if(a.extraFluffy)$ · extra fluffy ☁️$endif$</span>
          $if(a.withNotes)$<span class="sub">“$h(a.notes)$”</span>$endif$
        </td>
        <td>$a.treatment.emoji$ $h(a.treatment.name)$</td>
        <td>$h(a.stylist.name)$</td>
        <td>$a.day$<span class="sub">$h(a.slot)$</span></td>
        <td>$a.featherCount$</td>
        <td>$a.bookedWith$</td>
      </tr>
      }$
      $if(!appointments)$<tr><td colspan="7">No ducks booked yet. The pond is quiet.</td></tr>$endif$
    </tbody>
  </table>
</div>
<p><a class="button" href="$base$/book">Book another duck</a></p>
$footer()$
>>
