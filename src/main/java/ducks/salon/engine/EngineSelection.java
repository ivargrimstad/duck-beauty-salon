package ducks.salon.engine;

import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;

/** The view engine a visitor picked, remembered for their whole visit. */
@SessionScoped
public class EngineSelection implements Serializable {

    private static final long serialVersionUID = 1L;

    private String key;

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
}
