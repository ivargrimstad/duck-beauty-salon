/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
options(list) ::= <<$list:{o | <option value="$h(o.value)$"$if(o.selected)$ selected$endif$>$h(o.label)$</option>}$>>
