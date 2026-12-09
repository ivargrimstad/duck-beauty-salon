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
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.mvc.engine.ViewEngine;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Discovers the view engines that are really there. Krazo finds its view engines as CDI beans,
 * and so do we: an engine is available when a bean of its class exists, which is the case
 * exactly when its Krazo Extensions jar is in {@code WEB-INF/lib}.
 */
@ApplicationScoped
public class EngineRegistry {

    @Inject
    @Any
    Instance<ViewEngine> viewEngines;

    private volatile Map<String, Instance.Handle<ViewEngine>> discovered;

    /** All {@link ViewEngine} beans except our own switching engine, by bean class name. */
    Map<String, Instance.Handle<ViewEngine>> discovered() {
        if (discovered == null) {
            Map<String, Instance.Handle<ViewEngine>> found = new LinkedHashMap<>();
            for (Instance.Handle<ViewEngine> handle : viewEngines.handles()) {
                Class<?> beanClass = handle.getBean().getBeanClass();
                if (!SwitchingViewEngine.class.isAssignableFrom(beanClass)) {
                    found.put(beanClass.getName(), handle);
                }
            }
            discovered = found;
        }
        return discovered;
    }

    public boolean isAvailable(KnownEngine engine) {
        return discovered().containsKey(engine.className());
    }

    public List<KnownEngine> available() {
        return Arrays.stream(KnownEngine.values()).filter(this::isAvailable).toList();
    }

    public ViewEngine engine(KnownEngine engine) {
        Instance.Handle<ViewEngine> handle = discovered().get(engine.className());
        if (handle == null) {
            throw new IllegalStateException(engine.displayName() + " is not available");
        }
        return handle.get();
    }

    /** View engines found at runtime that this salon has no templates for. */
    public List<String> unknown() {
        return discovered().keySet().stream()
                .filter(name -> KnownEngine.byClassName(name).isEmpty())
                .toList();
    }

    /** The {@code @Priority} of an engine's bean class, as Krazo uses it to pick between engines. */
    public int priority(String className) {
        Instance.Handle<ViewEngine> handle = discovered().get(className);
        if (handle == null) {
            return -1;
        }
        Priority priority = handle.getBean().getBeanClass().getAnnotation(Priority.class);
        return priority == null ? ViewEngine.PRIORITY_APPLICATION : priority.value();
    }
}
