# 🦆 Quack & Preen: a beauty salon for ducks

[![Smoke test](https://github.com/ivargrimstad/duck-beauty-salon/actions/workflows/smoke-test.yml/badge.svg)](https://github.com/ivargrimstad/duck-beauty-salon/actions/workflows/smoke-test.yml)

A showcase for **Jakarta MVC 3.1** and **Eclipse Krazo 4.1**. Ducks can browse the treatment menu
(Royal Feather Brushing, Webbed Foot Pedicure, Quack Voice Coaching, and more), book a session, and
check the appointment book.

You can render **every page with every view engine** that ships with Krazo and Krazo Extensions,
and switch between them at runtime with one click.

![Home page rendered by Thymeleaf](docs/engines/thymeleaf.png)

## Stack

| Part | Version |
|---|---|
| Jakarta MVC API | `3.1.0-SNAPSHOT` (Central Portal snapshots) |
| Eclipse Krazo (`krazo-jersey`, `krazo-core`) | `4.1.0-SNAPSHOT` (Central Portal snapshots) |
| Krazo Extensions | `4.1.0-SNAPSHOT` (see *Building* below) |
| Jakarta EE 12 APIs | REST 5.0.0-M1, CDI 5.0.0, Validation 4.0.0-M1, Servlet 6.2.0-M2, Tags 3.1.0-M2 |
| Runtime | Eclipse GlassFish 9.0.0-M4 |
| Java | 21 or newer (tested on 27) |

## Running it

```shell
mvn -Pglassfish package
```

This one command:

1. builds the WAR,
2. downloads GlassFish 9.0.0-M4 into `./server` (first run only),
3. removes the MVC 3.0 API and Krazo 4.0.2 jars that GlassFish bundles, so the snapshots in the
   WAR are the ones that run. This is the same recipe Krazo's own TCK pipeline uses,
4. starts the domain if it isn't running, and (re)deploys the app.

Then open <http://localhost:8080/salon/>. Stop the server with `server/glassfish9/bin/asadmin stop-domain`.

`scripts/smoke-test.sh` renders every page with every engine and books a duck through each
engine's form.
GitHub Actions runs it on every push, on pull requests, and daily, since the snapshots underneath
can change ([workflow](.github/workflows/smoke-test.yml)). The workflow builds Krazo Extensions
from `main` first, then deploys to GlassFish and runs the smoke test.

### Building

Jakarta MVC and Krazo snapshots are published to the Central Portal snapshot repository, which the
POM declares. **Krazo Extensions 4.1.0-SNAPSHOT is not published yet**, so install it locally
first:

```shell
git clone https://github.com/eclipse-ee4j/krazo-extensions && cd krazo-extensions
mvn install -DskipTests
```

## The challenge: switching engines at runtime

Krazo picks a view engine by asking each `ViewEngine` CDI bean whether it `supports(view)`, which
in practice means "by file extension". So a controller that returns `"home.jsp"` is wired to JSP.

The salon's controllers return **logical** view names instead, such as `"home"`, and one extra view
engine handles them:

```
Controller ─► "home" ─► Krazo: who supports "home"?
                           └─► SwitchingViewEngine (supports names without an extension)
                                 ├─ CurrentEngine: ?preview= ▸ session choice ▸ JSP
                                 ├─ CommonModels: salon, nav, switcher, assets, CSRF field…
                                 └─► delegates "pebble/home.peb" to PebbleViewEngine
```

* [`SwitchingViewEngine`](src/main/java/ducks/salon/engine/SwitchingViewEngine.java) uses only the
  portable MVC SPI: `ViewEngine`, `ViewEngineContext` (wrapped to rename the view), and CDI.
* [`EngineRegistry`](src/main/java/ducks/salon/engine/EngineRegistry.java) discovers engines the
  same way Krazo does, as CDI beans (`Instance<ViewEngine>.handles()`). **Remove an extension
  dependency from the POM and that engine disappears from the switcher.**
* `?engine=pebble` on any URL switches for the session (`@SessionScoped`). `?preview=pebble` switches
  for one request only; the backstage page uses it to show every engine side by side in iframes.
* Each engine gets its own accent color, so you can see a switch happen. The footer shows
  which template file rendered the page.

## The engines

Each engine's templates live in `src/main/webapp/WEB-INF/views/<engine>/` and use that engine's own
idioms for layout, loops, and escaping:

| Engine | From | Templates | Layout | Escaping |
|---|---|---|---|---|
| Jakarta Server Pages | krazo-core | `.jsp` | static `<%@ include %>` | `fn:escapeXml`, `mvc.encoders.html()` |
| Thymeleaf | krazo-thymeleaf | `.html` | `th:replace` fragments | automatic (`th:text`) |
| Apache FreeMarker | krazo-freemarker | `.ftl` | `<#macro page>` + `<#nested>` | `output_format="HTML"` |
| Apache Velocity | krazo-velocity | `.vm` | `#parse`, `#macro` | `$esc.html()` helper |
| Pebble | krazo-pebble | `.peb` | `{% extends %}` + blocks | automatic |
| Jinja2 (Jinjava) | krazo-jinja2 | `.j2` | `{% extends %}` + blocks | `\|e` filter |
| Handlebars | krazo-handlebars | `.hbs` | partials | automatic |
| Mustache | krazo-mustache | `.mustache` | partials | automatic |
| StringTemplate | krazo-stringtemplate | `.st` | templates + dynamic scoping | `format="xml-encode"` |
| AsciiDoc | krazo-asciidoc | `.adoc` | passthrough blocks | Krazo encodes all values |

**AsciiDoc** is a document format, not a template language. Krazo passes each model to Asciidoctor
as a document attribute (`toString()`), so there are no loops and no property access.
[`AsciiDocAttributes`](src/main/java/ducks/salon/engine/AsciiDocAttributes.java) flattens the models
(`{salon-name}`, `{form-duckname}`, `{appointments-count}`) and adds flags for `ifdef::`
(`available-pebble`, `form-treatment-mud-spa`). The AsciiDoc pages show what that allows: the menu
is written into the document, and the appointment page shows only the newest booking.

### Ten engines, one salon

The home page as each engine renders it. The highlighted chip in the "Rendered by" bar and the accent
color show which engine is active. Only AsciiDoc looks different: it can't loop, so its menu is a table
written into the document. Click a screenshot to see it full size.

<table>
<tr>
<td align="center"><b>Jakarta Server Pages</b><br>
<a href="docs/engines/jsp.png"><img src="docs/engines/jsp.png" alt="Home page rendered by Jakarta Server Pages" width="420"></a></td>
<td align="center"><b>Thymeleaf</b><br>
<a href="docs/engines/thymeleaf.png"><img src="docs/engines/thymeleaf.png" alt="Home page rendered by Thymeleaf" width="420"></a></td>
</tr>
<tr>
<td align="center"><b>Apache FreeMarker</b><br>
<a href="docs/engines/freemarker.png"><img src="docs/engines/freemarker.png" alt="Home page rendered by Apache FreeMarker" width="420"></a></td>
<td align="center"><b>Apache Velocity</b><br>
<a href="docs/engines/velocity.png"><img src="docs/engines/velocity.png" alt="Home page rendered by Apache Velocity" width="420"></a></td>
</tr>
<tr>
<td align="center"><b>Pebble</b><br>
<a href="docs/engines/pebble.png"><img src="docs/engines/pebble.png" alt="Home page rendered by Pebble" width="420"></a></td>
<td align="center"><b>Jinja2 (Jinjava)</b><br>
<a href="docs/engines/jinja2.png"><img src="docs/engines/jinja2.png" alt="Home page rendered by Jinja2 (Jinjava)" width="420"></a></td>
</tr>
<tr>
<td align="center"><b>Handlebars</b><br>
<a href="docs/engines/handlebars.png"><img src="docs/engines/handlebars.png" alt="Home page rendered by Handlebars" width="420"></a></td>
<td align="center"><b>Mustache</b><br>
<a href="docs/engines/mustache.png"><img src="docs/engines/mustache.png" alt="Home page rendered by Mustache" width="420"></a></td>
</tr>
<tr>
<td align="center"><b>StringTemplate</b><br>
<a href="docs/engines/stringtemplate.png"><img src="docs/engines/stringtemplate.png" alt="Home page rendered by StringTemplate" width="420"></a></td>
<td align="center"><b>AsciiDoc</b><br>
<a href="docs/engines/asciidoc.png"><img src="docs/engines/asciidoc.png" alt="Home page rendered by AsciiDoc" width="420"></a></td>
</tr>
</table>

## Jakarta MVC features on display

| Feature | Where |
|---|---|
| Static assets, `mvc.asset()` *(new in 3.1)* | `WEB-INF/assets/`, app mounted at `/` |
| `jakarta.mvc.Viewable` from an `ExceptionMapper` *(new in 3.1)* | [`PondNotFoundMapper`](src/main/java/ducks/salon/web/PondNotFoundMapper.java): a 404 page in the active engine |
| `@MvcBinding` + `BindingResult` | [`BookingForm`](src/main/java/ducks/salon/web/BookingForm.java): type *lots* as the feather count |
| Bean Validation, custom constraint | [`@PondDay`](src/main/java/ducks/salon/web/PondDay.java): no Mondays (pond cleaning day) |
| `@CsrfProtected` | `BookingController#submit` |
| `@RedirectScoped`, `redirect:` | [`Flash`](src/main/java/ducks/salon/web/Flash.java), post/redirect/get |
| `@UriRef` + `mvc.uri()` | JSP templates: `${mvc.uri('book', {'treatment': t.slug})}` |
| MVC events | [`MvcEventJournal`](src/main/java/ducks/salon/engine/MvcEventJournal.java), shown on the backstage page |
| Custom `ViewEngine` | `SwitchingViewEngine` |
| Configuring a Krazo extension | [`JinjavaConfiguration`](src/main/java/ducks/salon/engine/JinjavaConfiguration.java): a CDI `@Alternative` `@ViewEngineConfig` producer |

![Backstage](docs/backstage.png)

## Things found while building it

* **Facelets is not available.** Krazo removed `FaceletsViewEngine`
  ("Remove FaceletsViewEngine according to upcoming spec"), so JSP is the only engine in Krazo core.
  `krazo/examples/facelets` still exists, but no engine in Krazo core claims `.xhtml` views.
* **Thymeleaf turned every error status into 200.** `ThymeleafViewEngine` calls
  `response.flushBuffer()`, and `ViewableWriter.MvcHttpServletResponse` didn't override it, so the
  call committed the real servlet response before Jersey wrote the controller's 404 or 400.
  Fixed in Krazo by [eclipse-ee4j/krazo#453](https://github.com/eclipse-ee4j/krazo/pull/453);
  the salon needs a `4.1.0-SNAPSHOT` from 8 December 2026 or later (run `mvn -U` once).
* **JSP's `trimDirectiveWhitespaces` eats spaces between EL expressions.** It drops all
  whitespace-only template text, including the single space in `${emoji} ${name}`, so the JSP
  pages showed "☁️Down Fluff-Up" and "since 1987.3 ducks". The JSP templates write `${' '}` there,
  and the smoke test now checks the home page of every engine for it.
* **Render failures were silent.** Krazo wrapped template errors in a 500 `ServerErrorException`
  that carries no response body, so Jersey logged it only at `FINE` and nothing reached the log.
  Reported as [eclipse-ee4j/krazo#454](https://github.com/eclipse-ee4j/krazo/issues/454) and fixed by
  [eclipse-ee4j/krazo#455](https://github.com/eclipse-ee4j/krazo/pull/455): Krazo now logs the failure
  at `SEVERE`. The other 500s Krazo throws for mistakes in an application (no engine supports the
  view, a `void` controller without `@View`, a view name that is `null`) had the same problem:
  [eclipse-ee4j/krazo#456](https://github.com/eclipse-ee4j/krazo/issues/456), fixed by
  [eclipse-ee4j/krazo#457](https://github.com/eclipse-ee4j/krazo/pull/457). Both fixes are in
  `4.1.0-SNAPSHOT` from 9 December 2026 or later.
  [`RenderFailureMapper`](src/main/java/ducks/salon/web/RenderFailureMapper.java) still answers with a
  page that names the engine and the cause, and leaves the logging to Krazo.
* The default Jinjava from krazo-jinja2 has no resource locator, so `{% extends %}` and
  `{% include %}` don't work without a custom producer.
* AsciiDoc: Asciidoctor reserves the `title` attribute, so the page title is exposed as `{page-title}`.
* A `@Named("flash")` bean clashes with Mojarra's `flash` on GlassFish.
