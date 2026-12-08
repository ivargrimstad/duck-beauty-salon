package ducks.salon.engine;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.PreMatching;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.Provider;

/**
 * Lets any page switch engines: {@code ?engine=thymeleaf} changes the engine for the rest of
 * the visit, {@code ?preview=thymeleaf} for this one request only. Unknown or unavailable
 * engines are ignored.
 */
@Provider
@PreMatching
@ApplicationScoped
public class EngineSwitchFilter implements ContainerRequestFilter {

    @Inject
    EngineRegistry registry;

    @Inject
    EngineSelection selection;

    @Inject
    EnginePreview preview;

    @Override
    public void filter(ContainerRequestContext request) {
        MultivaluedMap<String, String> query = request.getUriInfo().getQueryParameters();
        available(query.getFirst("engine")).ifPresent(e -> selection.setKey(e.key()));
        available(query.getFirst("preview")).ifPresent(e -> preview.setKey(e.key()));
    }

    private java.util.Optional<KnownEngine> available(String key) {
        return key == null ? java.util.Optional.empty() : KnownEngine.byKey(key).filter(registry::isAvailable);
    }
}
