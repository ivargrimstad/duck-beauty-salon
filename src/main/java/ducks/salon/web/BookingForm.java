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

import ducks.salon.model.Flattenable;
import jakarta.mvc.binding.MvcBinding;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.FormParam;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The booking form. With {@code @MvcBinding}, conversion and validation problems do not end in a
 * 400 page: Jakarta MVC collects them in the {@link jakarta.mvc.binding.BindingResult} so the
 * controller can show the form again. Type "lots" as the feather count to see a conversion error.
 */
public class BookingForm implements Flattenable {

    @MvcBinding
    @FormParam("duckName")
    @NotBlank(message = "Every duck deserves a name.")
    @Size(max = 40, message = "Keep the name under 40 characters, Your Grace.")
    private String duckName;

    @MvcBinding
    @FormParam("species")
    @NotBlank(message = "Please tell us your species.")
    private String species;

    @MvcBinding
    @FormParam("treatment")
    @NotBlank(message = "Pick a treatment.")
    private String treatment;

    @MvcBinding
    @FormParam("stylist")
    @NotBlank(message = "Pick a stylist.")
    private String stylist;

    @MvcBinding
    @FormParam("day")
    @NotBlank(message = "Please pick a day.")
    @PondDay
    private String day;

    @MvcBinding
    @FormParam("slot")
    @NotBlank(message = "Pick a time slot.")
    private String slot;

    @MvcBinding
    @FormParam("featherCount")
    @Min(value = 100, message = "Under 100 feathers? We would recommend a knitted jumper rather than a brushing.")
    @Max(value = 25000, message = "More than 25 000 feathers? Are you sure you aren't a swan?")
    private int featherCount;

    @MvcBinding
    @FormParam("extraFluffy")
    private boolean extraFluffy;

    @MvcBinding
    @FormParam("notes")
    @Size(max = 200, message = "Notes can be at most 200 characters. We are a salon, not a library.")
    private String notes;

    public BookingForm() {
    }

    static BookingForm withDefaults(String treatment) {
        BookingForm form = new BookingForm();
        form.species = "Mallard";
        form.treatment = treatment == null ? "feather-brushing" : treatment;
        form.stylist = "mallardine";
        LocalDate day = LocalDate.now().plusDays(1);
        form.day = (day.getDayOfWeek() == DayOfWeek.MONDAY ? day.plusDays(1) : day).toString();
        form.slot = "10:00 Mid-morning Preen";
        form.featherCount = 10000;
        form.notes = "";
        form.duckName = "";
        return form;
    }

    public String getDuckName() { return duckName == null ? "" : duckName; }
    public String getSpecies() { return species == null ? "" : species; }
    public String getTreatment() { return treatment == null ? "" : treatment; }
    public String getStylist() { return stylist == null ? "" : stylist; }
    public String getDay() { return day == null ? "" : day; }
    public String getSlot() { return slot == null ? "" : slot; }
    public int getFeatherCount() { return featherCount; }
    public boolean isExtraFluffy() { return extraFluffy; }
    public String getNotes() { return notes == null ? "" : notes; }

    @Override
    public Map<String, Object> flatten() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("duckname", getDuckName());
        m.put("day", getDay());
        m.put("feathercount", featherCount);
        m.put("notes", getNotes());
        // flags for AsciiDoc's ifdef::form-treatment-mud-spa[selected]
        flag(m, "treatment-", getTreatment());
        flag(m, "stylist-", getStylist());
        if (extraFluffy) {
            m.put("extrafluffy", "");
        }
        return m;
    }

    private static void flag(Map<String, Object> m, String prefix, String value) {
        if (value.matches("[a-z][a-z-]*")) {
            m.put(prefix + value, "");
        }
    }
}
