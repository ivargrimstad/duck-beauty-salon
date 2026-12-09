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

import ducks.salon.engine.CurrentEngine;
import ducks.salon.model.Appointment;
import ducks.salon.model.AppointmentBook;
import ducks.salon.model.Catalog;
import ducks.salon.model.Option;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.mvc.Controller;
import jakarta.mvc.Models;
import jakarta.mvc.UriRef;
import jakarta.mvc.binding.BindingResult;
import jakarta.mvc.binding.ParamError;
import jakarta.mvc.security.CsrfProtected;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Booking a preening session: a classic form round trip, the Jakarta MVC way. */
@Controller
@Path("book")
@RequestScoped
public class BookingController {

    private static final List<String> FIELDS = List.of(
            "duckName", "species", "treatment", "stylist", "day", "slot", "featherCount", "extraFluffy", "notes");

    @Inject
    Models models;

    @Inject
    BindingResult bindingResult;

    @Inject
    Catalog catalog;

    @Inject
    AppointmentBook book;

    @Inject
    Flash flash;

    @Inject
    CurrentEngine currentEngine;

    @GET
    @UriRef("book")
    public String form(@QueryParam("treatment") String treatment) {
        if (treatment != null && catalog.treatment(treatment).isEmpty()) {
            throw new NotFoundException("We don't offer a treatment called “" + treatment + "”. Yet.");
        }
        show(BookingForm.withDefaults(treatment), Map.of());
        return "book";
    }

    @POST
    @CsrfProtected
    public Response submit(@Valid @BeanParam BookingForm form) {
        Map<String, String> errors = new LinkedHashMap<>();
        if (bindingResult.isFailed()) {
            for (ParamError error : bindingResult.getAllErrors()) {
                errors.merge(error.getParamName(), error.getMessage(), (a, b) -> a);
            }
        }
        if (catalog.treatment(form.getTreatment()).isEmpty()) {
            errors.putIfAbsent("treatment", "We don't offer that treatment.");
        }
        if (catalog.stylist(form.getStylist()).isEmpty()) {
            errors.putIfAbsent("stylist", "That stylist doesn't work here.");
        }
        if (!catalog.getSpecies().contains(form.getSpecies())) {
            errors.putIfAbsent("species", "We don't cater for that species. Geese, perhaps?");
        }
        if (!catalog.getSlots().contains(form.getSlot())) {
            errors.putIfAbsent("slot", "Pick one of our time slots.");
        }
        if (!errors.isEmpty()) {
            show(form, errors);
            return Response.status(Response.Status.BAD_REQUEST).entity("book").build();
        }

        Appointment a = book.add(form.getDuckName().strip(), form.getSpecies(), form.getTreatment(),
                form.getStylist(), LocalDate.parse(form.getDay()), form.getSlot(), form.getFeatherCount(),
                form.isExtraFluffy(), form.getNotes().strip(), currentEngine.get().displayName());
        flash.setMessage("Splendid! " + a.getDuckName() + " is booked for " + a.getTreatment().getName()
                + " with " + a.getStylist().getName() + " on " + a.getDay() + " (" + a.getSlot() + ").");
        return Response.ok("redirect:/appointments").build();
    }

    private void show(BookingForm form, Map<String, String> errors) {
        models.put("title", "Book a session");
        models.put("form", form);
        models.put("errors", errors);
        List<String> messages = new ArrayList<>();
        FIELDS.stream().filter(errors::containsKey).map(errors::get).forEach(messages::add);
        models.put("errorList", messages);
        if (!messages.isEmpty()) {
            models.put("errorSummary", String.join(" ", messages));
        }
        models.put("treatmentOptions", catalog.getTreatments().stream()
                .map(t -> new Option(t.getSlug(), t.getEmoji() + " " + t.getName() + " (" + t.getPrice() + " breadcrumbs)",
                        t.getSlug().equals(form.getTreatment())))
                .toList());
        models.put("stylistOptions", catalog.getStylists().stream()
                .map(s -> new Option(s.getSlug(), s.getName() + ", " + s.getTitle(), s.getSlug().equals(form.getStylist())))
                .toList());
        models.put("speciesOptions", catalog.getSpecies().stream()
                .map(s -> new Option(s, s, s.equals(form.getSpecies()))).toList());
        models.put("slotOptions", catalog.getSlots().stream()
                .map(s -> new Option(s, s, s.equals(form.getSlot()))).toList());
    }
}
