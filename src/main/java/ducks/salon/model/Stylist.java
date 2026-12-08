package ducks.salon.model;

/** One of the salon's feathered professionals. */
public class Stylist {

    private final String slug;
    private final String emoji;
    private final String name;
    private final String title;
    private final String bio;

    public Stylist(String slug, String emoji, String name, String title, String bio) {
        this.slug = slug;
        this.emoji = emoji;
        this.name = name;
        this.title = title;
        this.bio = bio;
    }

    public String getSlug() { return slug; }
    public String getEmoji() { return emoji; }
    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getBio() { return bio; }

    @Override
    public String toString() { return name; }
}
