/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.model;

import java.util.Map;

/** A treatment on the salon menu. */
public class Treatment implements Flattenable {

    private final String slug;
    private final String emoji;
    private final String name;
    private final String description;
    private final int minutes;
    private final int price;
    private final String tag;

    public Treatment(String slug, String emoji, String name, String description, int minutes, int price, String tag) {
        this.slug = slug;
        this.emoji = emoji;
        this.name = name;
        this.description = description;
        this.minutes = minutes;
        this.price = price;
        this.tag = tag == null ? "" : tag;
    }

    public String getSlug() { return slug; }
    public String getEmoji() { return emoji; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getMinutes() { return minutes; }
    public int getPrice() { return price; }
    public String getTag() { return tag; }
    public boolean isTagged() { return !tag.isEmpty(); }

    @Override
    public Map<String, Object> flatten() {
        return Map.of("name", emoji + " " + name, "slug", slug, "price", price, "minutes", minutes, "description", description);
    }

    @Override
    public String toString() { return name; }
}
