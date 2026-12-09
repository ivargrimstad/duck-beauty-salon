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

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** How often, and how fast, each engine has rendered a page since the salon opened. */
@ApplicationScoped
public class RenderStats {

    public static final class Stat {
        private final AtomicLong renders = new AtomicLong();
        private final AtomicLong totalNanos = new AtomicLong();
        private final AtomicLong lastNanos = new AtomicLong();
        private final AtomicLong failures = new AtomicLong();

        public long getRenders() { return renders.get(); }
        public long getFailures() { return failures.get(); }
        public String getAverage() {
            long n = renders.get();
            return n == 0 ? "-" : millis(totalNanos.get() / n);
        }
        public String getLast() { return renders.get() == 0 ? "-" : millis(lastNanos.get()); }
    }

    private final Map<String, Stat> stats = new ConcurrentHashMap<>();

    public void record(KnownEngine engine, long nanos, boolean failed) {
        Stat s = stat(engine);
        if (failed) {
            s.failures.incrementAndGet();
            return;
        }
        s.renders.incrementAndGet();
        s.totalNanos.addAndGet(nanos);
        s.lastNanos.set(nanos);
    }

    public Stat stat(KnownEngine engine) {
        return stats.computeIfAbsent(engine.key(), k -> new Stat());
    }

    static String millis(long nanos) {
        return String.format(java.util.Locale.ROOT, "%.1f ms", nanos / 1_000_000.0);
    }
}
