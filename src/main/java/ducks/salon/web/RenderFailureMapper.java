package ducks.salon.web;

import ducks.salon.engine.CurrentEngine;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.mvc.engine.ViewEngineException;
import jakarta.ws.rs.ServerErrorException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * When a template breaks, Krazo logs the cause and throws a 500 {@link ServerErrorException}.
 * Since this app invites you to tinker with ten template languages, this mapper answers with a
 * plain page that names the engine and the cause (no view engine involved: that might be what broke).
 * Other 500s, which Krazo doesn't log, are logged here.
 */
@Provider
@ApplicationScoped
public class RenderFailureMapper implements ExceptionMapper<ServerErrorException> {

    private static final Logger LOG = Logger.getLogger(RenderFailureMapper.class.getName());

    @Inject
    CurrentEngine currentEngine;

    @Override
    public Response toResponse(ServerErrorException exception) {
        Throwable cause = exception.getCause() == null ? exception : exception.getCause();
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        String engine = currentEngine.get().displayName();
        if (!(exception.getCause() instanceof ViewEngineException)) {
            LOG.log(Level.SEVERE, "Rendering with " + engine + " failed", exception);
        }
        String html = """
                <!DOCTYPE html><html lang="en"><head><meta charset="utf-8"><title>Dropped the brush</title></head>
                <body style="font-family:system-ui;max-width:46rem;margin:3rem auto;padding:0 1rem">
                <h1>🪶 Our stylist dropped the brush</h1>
                <p><strong>%s</strong> could not render this page:</p>
                <pre style="white-space:pre-wrap;background:#fdecea;padding:1rem;border-radius:8px">%s: %s</pre>
                <p>The full stack trace is in the server log. <a href="?engine=jsp">Back to JSP</a></p>
                </body></html>""".formatted(escape(engine), escape(cause.getClass().getName()), escape(cause.getMessage()));
        return Response.status(exception.getResponse().getStatus()).type(MediaType.TEXT_HTML_TYPE).entity(html).build();
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
