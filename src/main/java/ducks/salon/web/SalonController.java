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

import ducks.salon.engine.CommonModels;
import ducks.salon.engine.CurrentEngine;
import ducks.salon.engine.EngineInfo;
import ducks.salon.engine.EngineRegistry;
import ducks.salon.engine.MvcEventJournal;
import ducks.salon.model.Appointment;
import ducks.salon.model.AppointmentBook;
import ducks.salon.model.Catalog;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.mvc.Controller;
import jakarta.mvc.Models;
import jakarta.mvc.UriRef;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The salon's pages. Note that the controllers return logical view names, "home" rather than
 * "home.jsp": which engine renders them is decided later by the switching view engine.
 */
@Controller
@Path("/")
@RequestScoped
public class SalonController {

    @Inject
    Models models;

    @Inject
    Catalog catalog;

    @Inject
    AppointmentBook book;

    @Inject
    Flash flash;

    @Inject
    CommonModels commonModels;

    @Inject
    CurrentEngine currentEngine;

    @Inject
    EngineRegistry registry;

    @Inject
    MvcEventJournal journal;

    @GET
    @UriRef("home")
    public String home() {
        models.put("title", "Welcome");
        models.put("treatments", catalog.getTreatments());
        models.put("stylists", catalog.getStylists());
        models.put("special", catalog.special());
        models.put("appointmentCount", book.count());
        return "home";
    }

    @GET
    @Path("appointments")
    @UriRef("appointments")
    public String appointments() {
        List<Appointment> appointments = book.all();
        models.put("title", "Appointments");
        models.put("appointments", appointments);
        if (!appointments.isEmpty()) {
            models.put("latest", appointments.getFirst());
        }
        if (flash.getMessage() != null) {
            models.put("confirmation", flash.getMessage());
        }
        return "appointments";
    }

    @GET
    @Path("backstage")
    @UriRef("backstage")
    public String backstage() {
        models.put("title", "Backstage");
        List<EngineInfo> allEngines = commonModels.allEngines(currentEngine.get());
        models.put("allEngines", allEngines);
        // the same statistics as flat strings, for AsciiDoc: {enginestats-pebble}
        Map<String, String> engineStats = new LinkedHashMap<>();
        allEngines.forEach(e -> engineStats.put(e.getKey(), e.getRenders() + " renders, average " + e.getAverage()));
        models.put("engineStats", engineStats);
        models.put("availableCount", registry.available().size());
        models.put("unknownEngines", registry.unknown());
        models.put("events", journal.entries());
        return "backstage";
    }
}
