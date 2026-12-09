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
  <section class="notfound">
    <div class="big">🦆</div>
    <h1>This pond is empty</h1>
    <p>${errorMessage}</p>
    <p><code>${errorPath}</code></p>
    <p><a class="button" href="${base}/">Back to the salon</a></p>
  </section>
</@layout.page>
