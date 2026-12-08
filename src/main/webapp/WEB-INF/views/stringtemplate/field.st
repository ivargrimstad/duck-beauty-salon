field(name, label, wide, control) ::= <<
<div class="field$if(wide)$ wide$endif$$if(errors.(name))$ invalid$endif$">
  <label for="$name$">$label$</label>
  $control$
  $if(errors.(name))$<span class="error">$h(errors.(name))$</span>$endif$
</div>
>>
