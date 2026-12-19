package nsu.lab.markdown.entity;

import java.util.Objects;

/** Plain Markdown text. */
public class Text extends Element {
    protected final String text;

    /** Creates a text element from a non-null string. */
    public Text(String text) {
        if (Objects.isNull(text)) {
            throw new IllegalArgumentException("String cannot be NULL");
        }
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (Objects.isNull(obj)) {
            return false;
        }
        if (obj.getClass() != this.getClass()) {
            return false;
        }
        Text objAsText = (Text) obj;
        return Objects.equals(objAsText.text, this.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text);
    }

    /** Bold text. */
    public static class Bold extends Text {
        public Bold(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "**" + super.text + "**";
        }
    }

    /** Italic text. */
    public static class Italic extends Text {
        public Italic(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "_" + super.text + "_";
        }
    }

    /** Strikethrough text. */
    public static class Crossed extends Text {
        public Crossed(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "~~" + super.text + "~~";
        }
    }

    /** Inline code. */
    public static class Code extends Text {
        public Code(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "`" + super.text + "`";
        }
    }
}
