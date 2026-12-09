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

import java.util.Map;

/**
 * The hidden form field that carries the CSRF token. JSP reads it straight from
 * {@code ${mvc.csrf}}; for the other engines it is copied into this plain bean.
 */
public class CsrfField implements Flattenable {

    private final String name;
    private final String token;

    CsrfField(String name, String token) {
        this.name = name;
        this.token = token;
    }

    public String getName() { return name; }
    public String getToken() { return token; }

    @Override
    public Map<String, Object> flatten() {
        return Map.of("name", name, "token", token);
    }
}
