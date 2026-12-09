<%--
    Copyright (c) 2026 Ivar Grimstad

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0 which is available at
    http://www.eclipse.org/legal/epl-2.0.

    SPDX-License-Identifier: EPL-2.0
--%>
<%@ page pageEncoding="UTF-8" %>
<%@ include file="header.jspf" %>
<section class="notfound">
  <div class="big">🦆</div>
  <h1>This pond is empty</h1>
  <p>${fn:escapeXml(errorMessage)}</p>
  <p><code>${fn:escapeXml(errorPath)}</code></p>
  <p><a class="button" href="${mvc.basePath}/">Back to the salon</a></p>
</section>
<%@ include file="footer.jspf" %>
