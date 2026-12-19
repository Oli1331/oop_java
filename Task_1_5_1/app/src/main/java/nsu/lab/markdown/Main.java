package nsu.lab.markdown;


import nsu.lab.markdown.entity.List;
import nsu.lab.markdown.entity.Table;
import nsu.lab.markdown.entity.Task;
import nsu.lab.markdown.entity.Text;

/** Demonstrates Markdown generation. */
public class Main {
    /** Prints an example table and list. */
    public static void main(String[] args) {
        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");
        for (int i = 1; i < 5; i++) {
            final var value = (int) (Math.random() * 10);
            if (value > 5) {
                tableBuilder.addRow(i, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i, (int) (Math.random() * 10));
            }
        }
        System.out.println(tableBuilder.build());

        List list = new List.Builder()
                .addElement(new Text.Bold("FIRST"))
                .addElement(new Text.Crossed("SECOND"))
                .addElement(new Task("Third", true))
                .build();
        System.out.println(list);
    }
}
