<#ftl output_format="HTML">
<#--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
-->
<#-- Apache FreeMarker: the layout is a macro, pages call it with <@layout.page> and fill <#nested>.
     output_format="HTML" turns on auto-escaping for every ${...}. -->
<#macro page>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>${title} · ${salon.name}</title>
  <link rel="stylesheet" href="${mvc.asset('css/salon.css')}">
  <link rel="icon" href="${mvc.asset('img/duck.svg')}">
</head>
<body class="engine-${engine.key}">
<header class="topbar">
  <a class="brand" href="${base}/">
    <img src="${mvc.asset('img/duck.svg')}" alt="">
    <span>${salon.name}<small>Feather salon &amp; spa</small></span>
  </a>
  <nav>
    <#list nav as item>
      <a href="${item.href}" class="${item.active?then('active', '')}">${item.label}</a>
    </#list>
  </nav>
</header>
<section class="switcher" aria-label="View engine">
  <span class="switcher-label">Rendered by</span>
  <#list engines as e>
    <a class="chip<#if e.active> active</#if>" href="${e.switchUrl}" title="${e.name} (${e.extension})">${e.name}</a>
  </#list>
</section>
<main>
  <#nested>
</main>
<footer class="site-footer">
  <span>This page was rendered by <strong>${engine.name}</strong> from <code>${template}</code></span>
  <span>${salon.address} · ${salon.hours}</span>
</footer>
</body>
</html>
</#macro>

<#-- A field wrapper: label, control (nested) and its error message -->
<#macro field name label wide=false extra="">
  <div class="field<#if wide> wide</#if><#if errors[name]??> invalid</#if> ${extra}">
    <label for="${name}">${label}</label>
    <#nested>
    <#if errors[name]??><span class="error">${errors[name]}</span></#if>
  </div>
</#macro>

<#macro select name options>
  <select id="${name}" name="${name}">
    <#list options as o>
      <option value="${o.value}"<#if o.selected> selected</#if>>${o.label}</option>
    </#list>
  </select>
</#macro>
