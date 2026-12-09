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

import java.util.LinkedHashMap;
import java.util.Map;

/** A view engine as the templates see it: what it is, whether it is active, how to switch to it. */
public class EngineInfo implements Flattenable {

    private final KnownEngine engine;
    private final boolean available;
    private final boolean active;
    private final int priority;
    private final String switchUrl;
    private final String previewUrl;
    private final RenderStats.Stat stat;

    EngineInfo(KnownEngine engine, boolean available, boolean active, int priority, String switchUrl,
               String previewUrl, RenderStats.Stat stat) {
        this.engine = engine;
        this.available = available;
        this.active = active;
        this.priority = priority;
        this.switchUrl = switchUrl;
        this.previewUrl = previewUrl;
        this.stat = stat;
    }

    public String getKey() { return engine.key(); }
    public String getName() { return engine.displayName(); }
    public String getExtension() { return engine.extension(); }
    public String getArtifact() { return engine.artifact(); }
    public String getClassName() { return engine.className(); }
    public String getSimpleClassName() { return engine.className().substring(engine.className().lastIndexOf('.') + 1); }
    public String getSyntax() { return engine.syntax(); }
    public String getTagline() { return engine.tagline(); }
    public boolean isAvailable() { return available; }
    public boolean isActive() { return active; }
    public int getPriority() { return priority; }
    public String getSwitchUrl() { return switchUrl; }
    public String getPreviewUrl() { return previewUrl; }
    public long getRenders() { return stat.getRenders(); }
    public long getFailures() { return stat.getFailures(); }
    public String getAverage() { return stat.getAverage(); }
    public String getLast() { return stat.getLast(); }

    @Override
    public Map<String, Object> flatten() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("key", getKey());
        m.put("name", getName());
        m.put("extension", getExtension());
        m.put("classname", getClassName());
        m.put("artifact", getArtifact());
        m.put("syntax", getSyntax());
        m.put("tagline", getTagline());
        m.put("renders", getRenders());
        m.put("average", getAverage());
        return m;
    }

    @Override
    public String toString() { return getName(); }
}
