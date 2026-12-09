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

import jakarta.mvc.Models;
import jakarta.mvc.engine.ViewEngineContext;
import jakarta.ws.rs.container.ResourceInfo;
import jakarta.ws.rs.core.Configuration;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.UriInfo;

import java.io.OutputStream;
import java.util.Locale;

/** The original {@link ViewEngineContext}, but naming the engine-specific template as its view. */
class DelegatingViewEngineContext implements ViewEngineContext {

    private final ViewEngineContext delegate;
    private final String view;

    DelegatingViewEngineContext(ViewEngineContext delegate, String view) {
        this.delegate = delegate;
        this.view = view;
    }

    @Override public String getView() { return view; }
    @Override public Models getModels() { return delegate.getModels(); }
    @Override public Locale getLocale() { return delegate.getLocale(); }
    @Override public <T> T getRequest(Class<T> type) { return delegate.getRequest(type); }
    @Override public <T> T getResponse(Class<T> type) { return delegate.getResponse(type); }
    @Override public MultivaluedMap<String, Object> getResponseHeaders() { return delegate.getResponseHeaders(); }
    @Override public OutputStream getOutputStream() { return delegate.getOutputStream(); }
    @Override public MediaType getMediaType() { return delegate.getMediaType(); }
    @Override public UriInfo getUriInfo() { return delegate.getUriInfo(); }
    @Override public ResourceInfo getResourceInfo() { return delegate.getResourceInfo(); }
    @Override public Configuration getConfiguration() { return delegate.getConfiguration(); }
}
