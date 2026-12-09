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

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** A booked appointment. */
public class Appointment implements Flattenable {

    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEE d MMM yyyy", Locale.ENGLISH);

    private final int number;
    private final String duckName;
    private final String species;
    private final Treatment treatment;
    private final Stylist stylist;
    private final LocalDate day;
    private final String slot;
    private final int featherCount;
    private final boolean extraFluffy;
    private final String notes;
    private final String bookedWith;

    public Appointment(int number, String duckName, String species, Treatment treatment, Stylist stylist,
                       LocalDate day, String slot, int featherCount, boolean extraFluffy, String notes,
                       String bookedWith) {
        this.number = number;
        this.duckName = duckName;
        this.species = species;
        this.treatment = treatment;
        this.stylist = stylist;
        this.day = day;
        this.slot = slot;
        this.featherCount = featherCount;
        this.extraFluffy = extraFluffy;
        this.notes = notes == null ? "" : notes;
        this.bookedWith = bookedWith;
    }

    public int getNumber() { return number; }
    public String getDuckName() { return duckName; }
    public String getSpecies() { return species; }
    public Treatment getTreatment() { return treatment; }
    public Stylist getStylist() { return stylist; }
    public String getDay() { return DAY.format(day); }
    public String getSlot() { return slot; }
    public int getFeatherCount() { return featherCount; }
    public boolean isExtraFluffy() { return extraFluffy; }
    public String getNotes() { return notes; }
    public boolean isWithNotes() { return !notes.isBlank(); }
    /** The view engine that rendered the form this appointment was booked with. */
    public String getBookedWith() { return bookedWith; }

    @Override
    public Map<String, Object> flatten() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("number", number);
        m.put("duckname", duckName);
        m.put("species", species);
        m.put("treatment", treatment.getEmoji() + " " + treatment.getName());
        m.put("stylist", stylist.getName());
        m.put("day", getDay());
        m.put("slot", slot);
        m.put("feathercount", featherCount);
        m.put("bookedwith", bookedWith);
        return m;
    }
}
