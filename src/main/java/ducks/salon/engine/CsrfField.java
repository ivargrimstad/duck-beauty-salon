package ducks.salon.engine;

import ducks.salon.model.Flattenable;

import java.util.Map;

/**
 * The hidden form field that carries the CSRF token. JSP reads it straight from
 * {@code ${mvc.csrf}}; for the other engines it is copied into this plain bean.
 */
public class CsrfField implements Flattenable {

    private final String name;
    private final String token;

    CsrfField(String name, String token) {
        this.name = name;
        this.token = token;
    }

    public String getName() { return name; }
    public String getToken() { return token; }

    @Override
    public Map<String, Object> flatten() {
        return Map.of("name", name, "token", token);
    }
}
