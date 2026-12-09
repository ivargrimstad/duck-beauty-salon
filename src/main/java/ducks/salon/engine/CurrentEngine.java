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
import jakarta.inject.Inject;

/** Decides which engine renders the current request: preview, then session choice, then JSP. */
@RequestScoped
public class CurrentEngine {

    static final KnownEngine DEFAULT = KnownEngine.JSP;

    @Inject
    EnginePreview preview;

    @Inject
    EngineSelection selection;

    @Inject
    EngineRegistry registry;

    public KnownEngine get() {
        return pick(preview.getKey())
                .or(() -> pick(selection.getKey()))
                .or(() -> pick(DEFAULT.key()))
                .orElseGet(() -> registry.available().getFirst());
    }

    private java.util.Optional<KnownEngine> pick(String key) {
        return key == null ? java.util.Optional.empty() : KnownEngine.byKey(key).filter(registry::isAvailable);
    }
}
