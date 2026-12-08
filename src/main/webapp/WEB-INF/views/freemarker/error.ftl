<#ftl output_format="HTML">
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
