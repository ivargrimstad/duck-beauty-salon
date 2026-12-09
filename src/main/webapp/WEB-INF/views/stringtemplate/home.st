/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
home(title, salon, base, path, css, logo, nav, engine, engines, template, treatments, stylists, special, appointmentCount) ::= <<
$header()$
<section class="hero">
  <div>
    <h1>Fabulous feathers, one duck at a time.</h1>
    <p>$h(salon.tagline)$ $appointmentCount$ ducks are already in the book.</p>
    <p>
      <a class="button" href="$base$/book">Book a preening</a>
      <a class="button secondary" href="#treatments">See the menu</a>
    </p>
  </div>
  <div class="special">
    <div class="label">Today's special</div>
    <h3>$special.emoji$ $h(special.name)$</h3>
    <p>$h(special.description)$</p>
    <a href="$base$/book?treatment=$special.slug$">Book it &rarr;</a>
  </div>
</section>

<h2 id="treatments">The treatment menu</h2>
<div class="grid">
  $treatments:card()$
</div>

<h2>Meet the stylists</h2>
<div class="grid stylists">
  $stylists:{s |
  <article class="card">
    <span class="emoji">$s.emoji$</span>
    <div>
      <h3>$h(s.name)$</h3>
      <div class="title">$h(s.title)$</div>
      <p>$h(s.bio)$</p>
    </div>
  </article>
  }$
</div>
$footer()$
>>

