package nsu.lab.markdown.entity;

import java.util.Objects;

/** A checklist item with a completion state. */
public class Task extends Element {
    private final Element content;
    private final boolean completed;

    public Task(Element content, boolean completed) {
        this.content = Objects.requireNonNull(content, "Content cannot be null");
        this.completed = completed;
    }

    public Task(String text, boolean completed) {
        this(new Text(text), completed);
    }

    @Override
    public String toString() {
        return (completed ? "- [x] " : "- [ ] ") + content;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Task other = (Task) obj;
        return completed == other.completed && Objects.equals(content, other.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, completed);
    }
}
