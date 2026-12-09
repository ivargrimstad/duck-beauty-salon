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
  <section class="hero">
    <div>
      <h1>Fabulous feathers, one duck at a time.</h1>
      <p>${salon.tagline} ${appointmentCount} ducks are already in the book.</p>
      <p>
        <a class="button" href="${base}/book">Book a preening</a>
        <a class="button secondary" href="#treatments">See the menu</a>
      </p>
    </div>
    <div class="special">
      <div class="label">Today's special</div>
      <h3>${special.emoji} ${special.name}</h3>
      <p>${special.description}</p>
      <a href="${base}/book?treatment=${special.slug?url('UTF-8')}">Book it &rarr;</a>
    </div>
  </section>

  <h2 id="treatments">The treatment menu</h2>
  <div class="grid">
    <#list treatments as t>
      <article class="card">
        <#if t.tagged><span class="tag">${t.tag}</span></#if>
        <span class="emoji">${t.emoji}</span>
        <h3>${t.name}</h3>
        <p>${t.description}</p>
        <div class="meta">
          <span>${t.minutes} min · <span class="price">${t.price} breadcrumbs</span></span>
          <a href="${base}/book?treatment=${t.slug?url('UTF-8')}">Book</a>
        </div>
      </article>
    </#list>
  </div>

  <h2>Meet the stylists</h2>
  <div class="grid stylists">
    <#list stylists as s>
      <article class="card">
        <span class="emoji">${s.emoji}</span>
        <div>
          <h3>${s.name}</h3>
          <div class="title">${s.title}</div>
          <p>${s.bio}</p>
        </div>
      </article>
    </#list>
  </div>
</@layout.page>
