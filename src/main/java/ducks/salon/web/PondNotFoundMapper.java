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

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import jakarta.mvc.Viewable;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Turns a 404 into a page, in whatever engine is active. New in Jakarta MVC 3.1: an exception
 * mapper can return a {@link Viewable} as its entity, and the MVC implementation renders it.
 */
@Provider
@ApplicationScoped
public class PondNotFoundMapper implements ExceptionMapper<NotFoundException> {

    @Inject
    Models models;

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(NotFoundException exception) {
        String message = exception.getMessage();
        if (message == null || message.startsWith("HTTP 404")) {
            message = "We searched every reed and lily pad, but there is no pond at this address.";
        }
        models.put("title", "Not found");
        models.put("errorMessage", message);
        models.put("errorPath", "/" + uriInfo.getPath());
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.TEXT_HTML_TYPE)
                .entity(new Viewable("error"))
                .build();
    }
}
