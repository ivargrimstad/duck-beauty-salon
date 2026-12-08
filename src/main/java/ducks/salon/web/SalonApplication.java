package ducks.salon.web;

import jakarta.mvc.MvcContext;
import jakarta.mvc.engine.ViewEngine;
import jakarta.mvc.security.Csrf;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.Map;

/**
 * The salon is mounted at "/", so Jakarta REST receives every request, static files included.
 * That is exactly what the static asset support of Jakarta MVC 3.1 is for: Krazo serves
 * everything under the asset folder at the URIs that {@code mvc.asset(...)} hands out.
 */
@ApplicationPath("/")
public class SalonApplication extends Application {

    @Override
    public Map<String, Object> getProperties() {
        // These are the defaults, spelled out so you can see where things live.
        return Map.of(
                ViewEngine.VIEW_FOLDER, "/WEB-INF/views/",
                MvcContext.ASSET_FOLDER, "/WEB-INF/assets/",
                Csrf.CSRF_PROTECTION, Csrf.CsrfOptions.EXPLICIT);
    }
}
