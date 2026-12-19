package nsu.lab.markdown.entity;

import java.util.Objects;

/** A link with a label and a destination. */
public class Link extends Element {
    private final String alternativeText;
    private final String linkText;

    public Link(String alternativeText, String linkText) {
        this.alternativeText = alternativeText;
        this.linkText = linkText;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Link link = (Link) o;
        return Objects.equals(alternativeText, link.alternativeText)
                && Objects.equals(linkText, link.linkText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alternativeText, linkText);
    }

    @Override
    public String toString() {
        return '[' + alternativeText + ']' + '(' + linkText + ')' + '\n';
    }
}
