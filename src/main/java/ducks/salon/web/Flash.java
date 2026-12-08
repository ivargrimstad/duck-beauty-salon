package ducks.salon.web;

import jakarta.mvc.RedirectScoped;

import java.io.Serializable;

/** A message that survives exactly one redirect: Jakarta MVC's {@code @RedirectScoped}. */
@RedirectScoped
public class Flash implements Serializable {

    private static final long serialVersionUID = 1L;

    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
