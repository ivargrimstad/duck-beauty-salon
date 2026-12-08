package ducks.salon.model;

import java.util.Map;

/**
 * A model object that can describe itself as flat, scalar attributes.
 *
 * <p>AsciiDoc is a document format, not a template language: the Krazo AsciiDoc view engine
 * only passes {@code toString()} of each model to Asciidoctor as a document attribute.
 * {@link ducks.salon.engine.SwitchingViewEngine} uses this interface to turn beans into
 * attributes such as {@code {form-duckname}} before handing a page to AsciiDoc.</p>
 */
public interface Flattenable {

    Map<String, Object> flatten();
}
