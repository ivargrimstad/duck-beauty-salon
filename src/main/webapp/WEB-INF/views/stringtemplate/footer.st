/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
footer() ::= <<
</main>
<footer class="site-footer">
  <span>This page was rendered by <strong>$engine.name$</strong> from <code>$template$</code></span>
  <span>$h(salon.address)$ · $h(salon.hours)$</span>
</footer>
</body>
</html>
>>
