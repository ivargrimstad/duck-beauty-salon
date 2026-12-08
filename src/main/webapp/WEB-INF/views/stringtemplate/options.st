options(list) ::= <<$list:{o | <option value="$h(o.value)$"$if(o.selected)$ selected$endif$>$h(o.label)$</option>}$>>
