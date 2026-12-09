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

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.mvc.engine.ViewEngine;
import jakarta.mvc.engine.ViewEngineContext;
import jakarta.mvc.engine.ViewEngineException;

import java.util.regex.Pattern;

/**
 * The trick behind the salon: a {@link ViewEngine} that renders nothing itself.
 *
 * <p>Controllers return <em>logical</em> view names without an extension, such as {@code "home"}.
 * No Krazo engine claims those, but this one does. At render time it asks {@link CurrentEngine}
 * which engine the visitor picked, turns {@code "home"} into that engine's template, for example
 * {@code "pebble/home.peb"}, and hands the page to the real engine with a
 * {@link DelegatingViewEngineContext}.</p>
 *
 * <p>Everything here is the portable Jakarta MVC SPI: {@code ViewEngine}, {@code ViewEngineContext}
 * and CDI. Krazo finds this engine the same way it finds its own: as a CDI bean.</p>
 */
@ApplicationScoped
@Priority(ViewEngine.PRIORITY_APPLICATION)
public class SwitchingViewEngine implements ViewEngine {

    private static final Pattern LOGICAL_VIEW = Pattern.compile("[a-z][a-z0-9-]*");

    @Inject
    EngineRegistry registry;

    @Inject
    CurrentEngine currentEngine;

    @Inject
    CommonModels commonModels;

    @Inject
    RenderStats stats;

    @Override
    public boolean supports(String view) {
        return LOGICAL_VIEW.matcher(view).matches();
    }

    @Override
    public void processView(ViewEngineContext context) throws ViewEngineException {
        KnownEngine engine = currentEngine.get();
        String template = engine.template(context.getView());

        commonModels.populate(context, engine, template);
        if (engine == KnownEngine.ASCIIDOC) {
            AsciiDocAttributes.addTo(context.getModels(), registry, engine);
        }

        ViewEngine delegate = registry.engine(engine);
        long start = System.nanoTime();
        boolean failed = true;
        try {
            delegate.processView(new DelegatingViewEngineContext(context, template));
            failed = false;
        } finally {
            stats.record(engine, System.nanoTime() - start, failed);
        }
    }
}
