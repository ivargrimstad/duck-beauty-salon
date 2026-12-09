/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
card(t) ::= <<
<article class="card">
  $if(t.tagged)$<span class="tag">$t.tag$</span>$endif$
  <span class="emoji">$t.emoji$</span>
  <h3>$h(t.name)$</h3>
  <p>$h(t.description)$</p>
  <div class="meta">
    <span>$t.minutes$ min · <span class="price">$t.price$ breadcrumbs</span></span>
    <a href="$base$/book?treatment=$t.slug$">Book</a>
  </div>
</article>
>>
