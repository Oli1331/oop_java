package nsu.lab.markdown.entity;

import java.util.Objects;

/** A Markdown heading. */
public class Heading extends Text {
    private final int level;

    /** Creates a heading with a level from 1 to 6. */
    public Heading(String text, int level) {
        super(text);
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Heading level must be between 1 and 6");
        }
        this.level = level;
    }

    @Override
    public String toString() {
        return "#".repeat(level) + " " + text;
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        Heading heading = (Heading) other;
        return level == heading.level;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), level);
    }
}
