/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
field(name, label, wide, control) ::= <<
<div class="field$if(wide)$ wide$endif$$if(errors.(name))$ invalid$endif$">
  <label for="$name$">$label$</label>
  $control$
  $if(errors.(name))$<span class="error">$h(errors.(name))$</span>$endif$
</div>
>>
