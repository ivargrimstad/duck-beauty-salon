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

import com.hubspot.jinjava.Jinjava;
import com.hubspot.jinjava.loader.ResourceNotFoundException;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import jakarta.servlet.ServletContext;
import org.eclipse.krazo.engine.ViewEngineConfig;

import java.io.InputStream;

/**
 * Customizing a Krazo extension. The default Jinjava from krazo-jinja2 cannot load other templates,
 * so {@code {% extends "layout.j2" %}} would fail. Every Krazo extension takes its configuration
 * from a {@code @ViewEngineConfig} producer, and a CDI alternative with a priority replaces it.
 */
@ApplicationScoped
@Alternative
@Priority(Interceptor.Priority.APPLICATION + 10)
public class JinjavaConfiguration {

    private static final String FOLDER = "/WEB-INF/views/jinja2/";

    @Inject
    ServletContext servletContext;

    @Produces
    @ViewEngineConfig
    public Jinjava jinjava() {
        Jinjava jinjava = new Jinjava();
        jinjava.setResourceLocator((name, charset, interpreter) -> {
            String path = name.startsWith("/") ? name : FOLDER + name;
            try (InputStream in = servletContext.getResourceAsStream(path)) {
                if (in == null) {
                    throw new ResourceNotFoundException("No Jinja2 template at " + path);
                }
                return new String(in.readAllBytes(), charset);
            }
        });
        return jinjava;
    }
}
