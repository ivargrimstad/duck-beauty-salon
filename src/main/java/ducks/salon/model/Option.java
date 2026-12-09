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

/**
 * An {@code <option>} of a select box, with its selected state already worked out, so that
 * logic-less engines (Mustache, StringTemplate) can render it without comparing values.
 */
public class Option {

    private final String value;
    private final String label;
    private final boolean selected;

    public Option(String value, String label, boolean selected) {
        this.value = value;
        this.label = label;
        this.selected = selected;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }
    public boolean isSelected() { return selected; }
}
