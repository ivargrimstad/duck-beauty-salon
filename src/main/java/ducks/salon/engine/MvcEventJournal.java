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

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.mvc.event.AfterControllerEvent;
import jakarta.mvc.event.AfterProcessViewEvent;
import jakarta.mvc.event.BeforeControllerEvent;
import jakarta.mvc.event.BeforeProcessViewEvent;
import jakarta.mvc.event.ControllerRedirectEvent;
import jakarta.ws.rs.container.ResourceInfo;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * Keeps the latest Jakarta MVC events, observed with plain CDI observers, for the backstage page.
 * Requests from the side-by-side previews are left out, so they do not drown everything else.
 */
@ApplicationScoped
public class MvcEventJournal {

    private static final int CAPACITY = 15;
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    /** One observed event. */
    public static class Entry {
        private final String time;
        private final String type;
        private final String detail;

        Entry(String type, String detail) {
            this.time = LocalTime.now().format(TIME);
            this.type = type;
            this.detail = detail;
        }

        public String getTime() { return time; }
        public String getType() { return type; }
        public String getDetail() { return detail; }
    }

    private final Deque<Entry> entries = new ArrayDeque<>();

    @Inject
    EnginePreview preview;

    void beforeController(@Observes BeforeControllerEvent e) {
        add("BeforeControllerEvent", method(e.getResourceInfo()) + "  ←  /" + e.getUriInfo().getPath());
    }

    void afterController(@Observes AfterControllerEvent e) {
        add("AfterControllerEvent", method(e.getResourceInfo()));
    }

    void redirect(@Observes ControllerRedirectEvent e) {
        add("ControllerRedirectEvent", "→ " + e.getLocation());
    }

    void beforeView(@Observes BeforeProcessViewEvent e) {
        add("BeforeProcessViewEvent", "\"" + e.getView() + "\" by " + simpleName(e.getEngine()));
    }

    void afterView(@Observes AfterProcessViewEvent e) {
        add("AfterProcessViewEvent", "\"" + e.getView() + "\" by " + simpleName(e.getEngine()));
    }

    public synchronized List<Entry> entries() {
        return List.copyOf(entries);
    }

    private synchronized void add(String type, String detail) {
        if (preview.isActive()) {
            return;
        }
        entries.addFirst(new Entry(type, detail));
        while (entries.size() > CAPACITY) {
            entries.removeLast();
        }
    }

    private static String method(ResourceInfo info) {
        if (info == null || info.getResourceMethod() == null) {
            return "?";
        }
        return info.getResourceClass().getSimpleName().replaceAll("\\$.*", "") + "#" + info.getResourceMethod().getName();
    }

    private static String simpleName(Class<?> type) {
        return type == null ? "?" : type.getSimpleName().replaceAll("\\$.*", "");
    }
}
