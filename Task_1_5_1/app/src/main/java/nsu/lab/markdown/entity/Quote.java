package nsu.lab.markdown.entity;

/** A Markdown block quote. */
public class Quote extends Text {
    public Quote(String text) {
        super(text);
    }

    @Override
    public String toString() {
        String lines = text.replace("\r\n", "\n").replace('\r', '\n');
        return "> " + lines.replace("\n", "\n> ");
    }
}
