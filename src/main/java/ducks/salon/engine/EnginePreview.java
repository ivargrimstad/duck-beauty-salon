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

import jakarta.enterprise.context.RequestScoped;

/**
 * A one-off engine for a single request ({@code ?preview=pebble}), used by the side-by-side
 * previews on the backstage page. Unlike {@code ?engine=}, it does not change the session.
 */
@RequestScoped
public class EnginePreview {

    private String key;

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public boolean isActive() { return key != null; }
}
