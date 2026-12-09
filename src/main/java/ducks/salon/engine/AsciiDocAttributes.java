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

import ducks.salon.model.Flattenable;
import jakarta.mvc.Models;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Adapts the models for AsciiDoc. Krazo hands every model to Asciidoctor as a document attribute
 * (its {@code toString()}), so a page can use <code>{base}</code> but not walk a list or read a
 * property. This adds flat, lower-case attributes instead:
 * <ul>
 *     <li>scalars: {@code {year}}, {@code {flash}}</li>
 *     <li>beans and maps: {@code {salon-name}}, {@code {form-duckname}}, {@code {errors-day}}</li>
 *     <li>collections: {@code {appointments-count}}</li>
 *     <li>flags for {@code ifdef::}: {@code available-pebble}, {@code active-asciidoc}</li>
 * </ul>
 */
final class AsciiDocAttributes {

    private AsciiDocAttributes() {
    }

    static void addTo(Models models, EngineRegistry registry, KnownEngine current) {
        Map<String, Object> attributes = new LinkedHashMap<>();
        models.asMap().forEach((name, value) -> {
            String key = name.toLowerCase(Locale.ROOT);
            if (value instanceof CharSequence || value instanceof Number) {
                attributes.put(key, value);
            } else if (value instanceof Boolean flag) {
                if (flag) {
                    attributes.put(key, "");
                }
            } else if (value instanceof Flattenable bean) {
                bean.flatten().forEach((k, v) -> attributes.put(key + "-" + k, v));
            } else if (value instanceof Map<?, ?> map) {
                map.forEach((k, v) -> {
                    if (v instanceof CharSequence || v instanceof Number) {
                        attributes.put(key + "-" + k.toString().toLowerCase(Locale.ROOT), v);
                    }
                });
            } else if (value instanceof Collection<?> collection) {
                attributes.put(key + "-count", collection.size());
            }
        });
        // "title" is reserved by Asciidoctor itself, so the page title becomes {page-title}
        if (models.get("title") != null) {
            attributes.put("page-title", models.get("title"));
        }
        registry.available().forEach(e -> attributes.put("available-" + e.key(), ""));
        attributes.put("active-" + current.key(), "");
        attributes.forEach(models::put);
    }
}
