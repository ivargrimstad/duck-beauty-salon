/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.engine;

import java.util.Arrays;
import java.util.Optional;

/**
 * Every view engine that ships with Eclipse Krazo and Krazo Extensions, and what the salon knows
 * about it. Whether an engine is actually <em>available</em> is decided at runtime by
 * {@link EngineRegistry}, by looking for its CDI bean.
 *
 * <p>Each engine renders the salon from its own template folder,
 * {@code /WEB-INF/views/<key>/}, using the file extension it claims in
 * {@link jakarta.mvc.engine.ViewEngine#supports(String)}.</p>
 */
public enum KnownEngine {

    JSP("jsp", "Jakarta Server Pages", ".jsp", "org.eclipse.krazo.engine.JspViewEngine", "krazo-core",
            "${duck.name}",
            "The original. Required by the Jakarta MVC specification and built into Krazo core."),
    THYMELEAF("thymeleaf", "Thymeleaf", ".html", "org.eclipse.krazo.ext.thymeleaf.ThymeleafViewEngine",
            "krazo-thymeleaf", "th:text=\"${duck.name}\"",
            "Natural templates: every page is valid HTML you can open straight in a browser."),
    FREEMARKER("freemarker", "Apache FreeMarker", ".ftl", "org.eclipse.krazo.ext.freemarker.FreemarkerViewEngine",
            "krazo-freemarker", "${duck.name}",
            "Macros, directives, and HTML auto-escaping via output formats."),
    VELOCITY("velocity", "Apache Velocity", ".vm", "org.eclipse.krazo.ext.velocity.VelocityViewEngine",
            "krazo-velocity", "$duck.name",
            "The veteran of #directives and $references."),
    PEBBLE("pebble", "Pebble", ".peb", "org.eclipse.krazo.ext.pebble.PebbleViewEngine",
            "krazo-pebble", "{{ duck.name }}",
            "Twig-inspired, with template inheritance and auto-escaping on by default."),
    JINJA2("jinja2", "Jinja2 (Jinjava)", ".j2", "org.eclipse.krazo.ext.jinja2.Jinja2ViewEngine",
            "krazo-jinja2", "{{ duck.name|e }}",
            "HubSpot's Java port of Python's beloved Jinja2."),
    HANDLEBARS("handlebars", "Handlebars", ".hbs", "org.eclipse.krazo.ext.handlebars.HandlebarsViewEngine",
            "krazo-handlebars", "{{duck.name}}",
            "Mustache-compatible, with block helpers and partials."),
    MUSTACHE("mustache", "Mustache", ".mustache", "org.eclipse.krazo.ext.mustache.MustacheViewEngine",
            "krazo-mustache", "{{duck.name}}",
            "Logic-less: no ifs, no loops, only sections."),
    STRINGTEMPLATE("stringtemplate", "StringTemplate", ".st",
            "org.eclipse.krazo.ext.stringtemplate.StringTemplateViewEngine", "krazo-stringtemplate",
            "$duck.name$",
            "Strict model-view separation, as preached by Terence Parr."),
    ASCIIDOC("asciidoc", "AsciiDoc", ".adoc", "org.eclipse.krazo.ext.asciidoc.AsciiDocViewEngine",
            "krazo-asciidoc", "{duck-name}",
            "Pages written as documents. No loops, just attributes and conditionals.");

    private final String key;
    private final String displayName;
    private final String extension;
    private final String className;
    private final String artifact;
    private final String syntax;
    private final String tagline;

    KnownEngine(String key, String displayName, String extension, String className, String artifact,
                String syntax, String tagline) {
        this.key = key;
        this.displayName = displayName;
        this.extension = extension;
        this.className = className;
        this.artifact = artifact;
        this.syntax = syntax;
        this.tagline = tagline;
    }

    public String key() { return key; }
    public String displayName() { return displayName; }
    public String extension() { return extension; }
    public String className() { return className; }
    public String artifact() { return artifact; }
    public String syntax() { return syntax; }
    public String tagline() { return tagline; }

    /** The template of the given logical view for this engine, relative to the view folder. */
    public String template(String logicalView) {
        return key + "/" + logicalView + extension;
    }

    public static Optional<KnownEngine> byKey(String key) {
        return Arrays.stream(values()).filter(e -> e.key.equalsIgnoreCase(key)).findFirst();
    }

    public static Optional<KnownEngine> byClassName(String className) {
        return Arrays.stream(values()).filter(e -> e.className.equals(className)).findFirst();
    }
}
