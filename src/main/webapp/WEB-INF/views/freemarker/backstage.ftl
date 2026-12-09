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
  <h1>Backstage</h1>
  <p>${availableCount} of ${allEngines?size} view engines are available right now. You are looking at <strong>${engine.name}</strong>.</p>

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
        <#list allEngines as e>
          <tr class="${e.active?then('active', '')}">
            <td><strong>${e.name}</strong><span class="sub">${e.tagline}</span></td>
            <td><code>${e.syntax}</code></td>
            <td><code>${e.extension}</code></td>
            <td>${e.simpleClassName}<span class="sub">${e.artifact}</span></td>
            <td>${e.priority?c}</td>
            <td>${e.renders}</td>
            <td>${e.average}</td>
            <td>${e.last}</td>
            <td>
              <#if e.active><span class="yes">active</span>
              <#elseif e.available><a href="${e.switchUrl}">use</a>
              <#else><span class="no">not installed</span>
              </#if>
            </td>
          </tr>
        </#list>
      </tbody>
    </table>
  </div>
  <#if unknownEngines?has_content>
    <p>Also found, but without salon templates: <#list unknownEngines as u><code>${u}</code> </#list></p>
  </#if>

  <h2>Side by side</h2>
  <p>The same home page, rendered by every engine at once with <code>?preview=</code>.</p>
  <div class="previews">
    <#list engines as e>
      <div class="preview">
        <header><strong>${e.name}</strong><a href="${e.switchUrl}">use this one</a></header>
        <div class="frame"><iframe src="${e.previewUrl}" loading="lazy" title="${e.name} preview" tabindex="-1"></iframe></div>
      </div>
    </#list>
  </div>

  <h2>Latest Jakarta MVC events</h2>
  <p>Observed with plain CDI <code>@Observes</code> methods. Preview requests are left out.</p>
  <div class="table-wrap events">
    <table>
      <thead><tr><th>Time</th><th>Event</th><th>Detail</th></tr></thead>
      <tbody>
        <#list events as ev><tr><td>${ev.time}</td><td>${ev.type}</td><td>${ev.detail}</td></tr></#list>
      </tbody>
    </table>
  </div>
</@layout.page>
