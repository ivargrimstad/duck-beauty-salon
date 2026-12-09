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

/** A link in the main navigation. */
public class NavItem {

    private final String label;
    private final String href;
    private final boolean active;

    NavItem(String label, String href, boolean active) {
        this.label = label;
        this.href = href;
        this.active = active;
    }

    public String getLabel() { return label; }
    public String getHref() { return href; }
    public boolean isActive() { return active; }
}
