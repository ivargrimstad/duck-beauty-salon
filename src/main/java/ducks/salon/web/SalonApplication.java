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

import jakarta.mvc.MvcContext;
import jakarta.mvc.engine.ViewEngine;
import jakarta.mvc.security.Csrf;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.Map;

/**
 * The salon is mounted at "/", so Jakarta REST receives every request, static files included.
 * That is exactly what the static asset support of Jakarta MVC 3.1 is for: Krazo serves
 * everything under the asset folder at the URIs that {@code mvc.asset(...)} hands out.
 */
@ApplicationPath("/")
public class SalonApplication extends Application {

    @Override
    public Map<String, Object> getProperties() {
        // These are the defaults, spelled out so you can see where things live.
        return Map.of(
                ViewEngine.VIEW_FOLDER, "/WEB-INF/views/",
                MvcContext.ASSET_FOLDER, "/WEB-INF/assets/",
                Csrf.CSRF_PROTECTION, Csrf.CsrfOptions.EXPLICIT);
    }
}
