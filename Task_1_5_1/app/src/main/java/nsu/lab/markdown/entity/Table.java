package nsu.lab.markdown.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** A Markdown table with a header row. */
public class Table extends Element {
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;
    private final List<Alignment> alignments;
    private final List<List<Element>> rows;

    private Table(Builder builder) {
        this.alignments = builder.alignments;
        int limit = Math.min(builder.rows.size(), builder.rowLimit);
        this.rows = List.copyOf(builder.rows.subList(0, limit));
    }

    /** Column alignment options. */
    public enum Alignment {
        LEFT(":-----"),
        RIGHT("-----:"),
        CENTER(":----:");

        private final String divider;

        Alignment(String divider) {
            this.divider = divider;
        }

        public String getDivider() {
            return divider;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Table table = (Table) o;
        return Objects.equals(alignments, table.alignments) && Objects.equals(rows, table.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alignments, rows);
    }

    @Override
    public String toString() {
        if (rows.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("|\t");
        for (var el : rows.get(0)) {
            sb.append(el.toString()).append("\t|\t");
        }
        sb.append("\n|\t");
        int columns = rows.get(0).size();
        for (int i = 0; i < columns; i++) {
            String divider = "-----";
            if (i < alignments.size()) {
                divider = alignments.get(i).getDivider();
            }
            sb.append(divider).append("\t|\t");
        }
        sb.append("\n");
        for (int i = 1; i < rows.size(); i++) {
            sb.append("|\t");
            for (var el : rows.get(i)) {
                sb.append(el.toString()).append("\t|\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /** Builds a table from rows and column alignments. */
    public static class Builder {
        private List<Alignment> alignments = List.of();
        private final List<List<Element>> rows;
        private int rowLimit = Integer.MAX_VALUE;

        public Builder() {
            rows = new ArrayList<>();
        }

        public Builder withRowLimit(int rowLimit) {
            this.rowLimit = rowLimit;
            return this;
        }

        public Builder withAlignments(Alignment... alignments) {
            this.alignments = List.of(alignments);
            return this;
        }

        /** Adds a row and converts non-element cells to text. */
        public Builder addRow(Object... cells) {
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                if (cell instanceof Element) {
                    row.add((Element) cell);
                } else {
                    row.add(new Text(cell.toString()));
                }
            }
            rows.add(row);
            return this;
        }

        public Table build() {
            return new Table(this);
        }
    }


}
