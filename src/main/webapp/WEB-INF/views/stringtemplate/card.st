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
