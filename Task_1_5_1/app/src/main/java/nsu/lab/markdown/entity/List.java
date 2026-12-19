package nsu.lab.markdown.entity;

import java.util.ArrayList;
import java.util.Objects;

/** An unordered Markdown list. */
public class List extends Element {
    java.util.List<Element> items;

    private List(Builder builder) {
        this.items = java.util.List.copyOf(builder.elements);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        List list = (List) o;
        return Objects.equals(items, list.items);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append("- ").append(items.get(i));
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(items);
    }

    /** Builds an unordered list. */
    public static class Builder {
        java.util.List<Element> elements = new ArrayList<>();

        public Builder addElement(Element el) {
            elements.add(el);
            return this;
        }

        public Builder addItem(String text) {
            return addElement(new Text(text));
        }

        public List build() {
            return new List(this);
        }
    }
}
