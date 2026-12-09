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

import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;

/** The view engine a visitor picked, remembered for their whole visit. */
@SessionScoped
public class EngineSelection implements Serializable {

    private static final long serialVersionUID = 1L;

    private String key;

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
}
