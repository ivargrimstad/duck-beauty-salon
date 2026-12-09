/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
header() ::= <<
$! StringTemplate 4. Krazo only passes a page the attributes it declares as formal arguments.
   header() declares none: it sees the page's attributes through ST's dynamic scoping. !$
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>$h(title)$ · $h(salon.name)$</title>
  <link rel="stylesheet" href="$css$">
  <link rel="icon" href="$logo$">
</head>
<body class="engine-$engine.key$">
<header class="topbar">
  <a class="brand" href="$base$/">
    <img src="$logo$" alt="">
    <span>$h(salon.name)$<small>Feather salon &amp; spa</small></span>
  </a>
  <nav>
    $nav:{item | <a href="$item.href$" class="$if(item.active)$active$endif$">$item.label$</a>}; separator="\n    "$
  </nav>
</header>
<section class="switcher" aria-label="View engine">
  <span class="switcher-label">Rendered by</span>
  $engines:{e | <a class="chip$if(e.active)$ active$endif$" href="$e.switchUrl$" title="$e.name$ ($e.extension$)">$e.name$</a>}; separator="\n  "$
</section>
<main>
>>
