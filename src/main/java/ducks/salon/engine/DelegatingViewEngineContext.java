package ducks.salon.engine;

import jakarta.mvc.Models;
import jakarta.mvc.engine.ViewEngineContext;
import jakarta.servlet.http.HttpServletResponse;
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
    private UncommittedResponse response;

    DelegatingViewEngineContext(ViewEngineContext delegate, String view) {
        this.delegate = delegate;
        this.view = view;
    }

    @Override public String getView() { return view; }
    @Override public Models getModels() { return delegate.getModels(); }
    @Override public Locale getLocale() { return delegate.getLocale(); }
    @Override public <T> T getRequest(Class<T> type) { return delegate.getRequest(type); }
    @Override
    public <T> T getResponse(Class<T> type) {
        T original = delegate.getResponse(type);
        if (type == HttpServletResponse.class && original instanceof HttpServletResponse http) {
            if (response == null) {
                response = new UncommittedResponse(http);
            }
            return type.cast(response);
        }
        return original;
    }
    @Override public MultivaluedMap<String, Object> getResponseHeaders() { return delegate.getResponseHeaders(); }
    @Override public OutputStream getOutputStream() { return delegate.getOutputStream(); }
    @Override public MediaType getMediaType() { return delegate.getMediaType(); }
    @Override public UriInfo getUriInfo() { return delegate.getUriInfo(); }
    @Override public ResourceInfo getResourceInfo() { return delegate.getResourceInfo(); }
    @Override public Configuration getConfiguration() { return delegate.getConfiguration(); }
}
