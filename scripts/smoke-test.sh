#!/usr/bin/env bash
# Copyright (c) 2026 Ivar Grimstad
#
# This program and the accompanying materials are made available under the
# terms of the Eclipse Public License v. 2.0 which is available at
# http://www.eclipse.org/legal/epl-2.0.
#
# SPDX-License-Identifier: EPL-2.0

# Renders every page with every view engine, then books a duck through each engine's form.
# Usage: scripts/smoke-test.sh [base-url] (default http://localhost:8080/salon)
set -u
B=${1:-http://localhost:8080/salon}
ENGINES="jsp thymeleaf freemarker velocity pebble jinja2 handlebars mustache stringtemplate asciidoc"
TMP=$(mktemp -d); trap 'rm -rf "$TMP"' EXIT
unescape() { python3 -I -c 'import html,sys;print(html.unescape(sys.stdin.read()))'; }
DAY=$(python3 -I -c 'import datetime as d;t=d.date.today()+d.timedelta(days=2);print(t+d.timedelta(days=1) if t.weekday()==0 else t)')
fail=0

check() { # name expected actual
  if [ "$2" != "$3" ]; then echo "  FAIL $1: expected $2, got $3"; fail=1; fi
}

for e in $ENGINES; do
  echo "== $e"
  for p in "" book appointments backstage no-such-pond; do
    expected=200; [ "$p" = no-such-pond ] && expected=404
    code=$(curl -s -o "$TMP/page" -w '%{http_code}' "$B/$p?preview=$e")
    check "/$p status" $expected "$code"
    grep -q "engine-$e" "$TMP/page" || { echo "  FAIL /$p was not rendered by $e"; fail=1; }
  done
  # Adjacent model values keep the space between them ("since 1987. 3 ducks").
  curl -s "$B/?preview=$e" | unescape | grep -Eq '1987\. [0-9]+ ducks' \
    || { echo "  FAIL home page runs model values together"; fail=1; }

  J="$TMP/cookies-$e"
  curl -s -c "$J" -b "$J" "$B/book?engine=$e" | unescape > "$TMP/form"
  token=$(grep -o 'name="_csrf" value="[^"]*"' "$TMP/form" | sed 's/.*value="//;s/"$//')
  post() { curl -s -c "$J" -b "$J" -o "$TMP/post" -w '%{http_code} %{redirect_url}' --data-urlencode "_csrf=$token" \
      --data-urlencode "duckName=$1" --data-urlencode species=Pekin --data-urlencode treatment=mud-spa \
      --data-urlencode stylist=eider --data-urlencode "day=$DAY" --data-urlencode 'slot=06:30 Sunrise Splash' \
      --data-urlencode "featherCount=$2" --data-urlencode 'notes=<script>alert(1)</script>' "$B/book"; }

  result=$(post "" lots)
  check "invalid booking status" 400 "${result%% *}"
  grep -q 'Every duck deserves a name' "$TMP/post" || { echo "  FAIL no validation message"; fail=1; }

  result=$(post "Duck via $e" 11000)
  check "valid booking status" 303 "${result%% *}"
  curl -s -c "$J" -b "$J" "${result#* }" > "$TMP/done"
  grep -q 'Splendid' "$TMP/done" || { echo "  FAIL no confirmation after redirect"; fail=1; }
  grep -q '<script>alert' "$TMP/done" && { echo "  FAIL notes were not escaped"; fail=1; }
done

[ $fail = 0 ] && echo "All engines passed. Quack!" || { echo "Some checks failed."; exit 1; }
