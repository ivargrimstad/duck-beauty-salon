/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.model;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/** The salon's appointment book. In memory: it is a pond, not a database. */
@ApplicationScoped
public class AppointmentBook {

    private final List<Appointment> appointments = new CopyOnWriteArrayList<>();
    private final AtomicInteger numbers = new AtomicInteger(100);

    @Inject
    Catalog catalog;

    @PostConstruct
    void seed() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        add("Sir Reginald Quackington III", "Mallard", "feather-brushing", "mallardine", tomorrow,
                "06:30 Sunrise Splash", 11500, false, "Prefers the left wing first. Always the left wing.", "Seed data");
        add("Daisy", "Pekin", "down-fluff", "eider", tomorrow, "13:00 Lunchtime Paddle", 9800, true,
                "Maximum fluff. She has a wedding on Saturday.", "Seed data");
        add("Professor Puddles", "Muscovy", "beak-polish", "muscovy", tomorrow.plusDays(1),
                "17:30 Golden Hour Glow", 8700, false, "", "Seed data");
    }

    public Appointment add(String duckName, String species, String treatment, String stylist, LocalDate day,
                           String slot, int featherCount, boolean extraFluffy, String notes, String bookedWith) {
        Appointment a = new Appointment(numbers.incrementAndGet(), duckName, species,
                catalog.treatment(treatment).orElseThrow(), catalog.stylist(stylist).orElseThrow(),
                day, slot, featherCount, extraFluffy, notes, bookedWith);
        appointments.add(a);
        return a;
    }

    /** Newest first. */
    public List<Appointment> all() {
        List<Appointment> list = new ArrayList<>(appointments);
        java.util.Collections.reverse(list);
        return list;
    }

    public int count() {
        return appointments.size();
    }
}
