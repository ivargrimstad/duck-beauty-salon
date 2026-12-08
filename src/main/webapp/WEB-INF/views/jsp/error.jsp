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
