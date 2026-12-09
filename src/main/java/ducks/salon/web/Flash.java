/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.web;

import jakarta.mvc.RedirectScoped;

import java.io.Serializable;

/** A message that survives exactly one redirect: Jakarta MVC's {@code @RedirectScoped}. */
@RedirectScoped
public class Flash implements Serializable {

    private static final long serialVersionUID = 1L;

    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
