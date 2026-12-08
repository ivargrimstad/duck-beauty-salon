error(title, salon, base, path, css, logo, nav, engine, engines, template, errorMessage, errorPath) ::= <<
$header()$
<section class="notfound">
  <div class="big">🦆</div>
  <h1>This pond is empty</h1>
  <p>$h(errorMessage)$</p>
  <p><code>$h(errorPath)$</code></p>
  <p><a class="button" href="$base$/">Back to the salon</a></p>
</section>
$footer()$
>>
