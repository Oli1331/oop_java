package nsu.lab.markdown.entity;

import java.util.List;

public class Table extends Element {
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;
    List<Alignment> alignments;

    public enum Alignment {
        LEFT,
        RIGHT,
        CENTER
    }

    public static class Builder {
        List<Alignment> alignments;



        public Builder withAlignments(Alignment... alignments) {
            this.alignments = List.of(alignments);
            return this;
        }
    }


}
