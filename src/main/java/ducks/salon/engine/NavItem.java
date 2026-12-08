package ducks.salon.engine;

/** A link in the main navigation. */
public class NavItem {

    private final String label;
    private final String href;
    private final boolean active;

    NavItem(String label, String href, boolean active) {
        this.label = label;
        this.href = href;
        this.active = active;
    }

    public String getLabel() { return label; }
    public String getHref() { return href; }
    public boolean isActive() { return active; }
}
