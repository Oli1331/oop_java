package nsu.lab.markdown.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MarkdownTest {
    @Test
    void rendersPlainAndFormattedText() {
        Text plain = new Text("word");
        Text bold = new Text.Bold("word");

        assertEquals("word", plain.toString());
        assertEquals("**word**", bold.toString());
        assertEquals("_word_", new Text.Italic("word").toString());
        assertEquals("~~word~~", new Text.Crossed("word").toString());
        assertEquals("`word`", new Text.Code("word").toString());
        assertEquals(new Text.Bold("word"), bold);
        assertNotEquals(plain, bold);
        assertNotEquals(new Text.Bold("other"), bold);
    }

    @Test
    void rendersHeadingsAndQuotes() {
        Heading heading = new Heading("Markdown", 2);
        Quote quote = new Quote("first\r\n\r\nsecond");

        assertEquals("## Markdown", heading.toString());
        assertEquals("> first\n> \n> second", quote.toString());
        assertEquals(new Heading("Markdown", 2), heading);
        assertEquals(new Quote("first\r\n\r\nsecond"), quote);
        assertNotEquals(new Heading("Markdown", 1), heading);
        assertNotEquals(new Quote("other"), quote);
        assertThrows(IllegalArgumentException.class, () -> new Heading("Markdown", 7));
    }

    @Test
    void rendersCodeBlockWithSeparateLines() {
        CodeBlocks block = new CodeBlocks.Builder().withLanguage("java")
                .addLine("int x = 1;").addLine("").addLine("int y = 2;").build();
        CodeBlocks sameBlock = new CodeBlocks.Builder().withLanguage("java")
                .addLine("int x = 1;").addLine("").addLine("int y = 2;").build();
        CodeBlocks noLanguage = new CodeBlocks.Builder().addLine("echo hello").build();

        assertEquals("```java\nint x = 1;\n\nint y = 2;\n```", block.toString());
        assertEquals("```\necho hello\n```", noLanguage.toString());
        assertEquals(sameBlock, block);
        assertNotEquals(noLanguage, block);
    }

    @Test
    void rendersLinksAndImages() {
        Link link = new Link("docs", "https://example.com");
        Image image = new Image("logo", "logo.png");

        assertEquals("[docs](https://example.com)", link.toString().stripTrailing());
        assertEquals("![logo](logo.png)", image.toString().stripTrailing());
        assertEquals(new Link("docs", "https://example.com"), link);
        assertEquals(new Image("logo", "logo.png"), image);
        assertNotEquals(new Link("docs", "https://example.org"), link);
        assertNotEquals(new Image("logo", "other.png"), image);
    }

    @Test
    void rendersListsAndTasks() {
        List list = new List.Builder().addItem("first").addElement(new Text.Bold("second")).build();
        Task completed = new Task("review", true);
        Task pending = new Task("review", false);

        assertEquals("- first\n- **second**", list.toString());
        assertEquals("- [x] review", completed.toString());
        assertEquals("- [ ] review", pending.toString());
        assertEquals("- - [x] review\n- - [ ] review",
                new List.Builder().addElement(completed).addElement(pending).build().toString());
        List sameList = new List.Builder().addItem("first")
                .addElement(new Text.Bold("second")).build();
        assertEquals(sameList, list);
        assertNotEquals(new List.Builder().addItem("first").build(), list);
        assertEquals(new Task(new Text("review"), true), completed);
        assertNotEquals(completed, pending);
    }

    @Test
    void rendersTable() {
        Table.Builder builder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT, Table.ALIGN_CENTER)
                .withRowLimit(2)
                .addRow("Index", "Random", "Label")
                .addRow(1, new Text.Bold("8"), "first");
        Table expected = builder.build();
        Table limited = builder.addRow(2, 3, "second").build();

        assertEquals("""
                |\tIndex\t|\tRandom\t|\tLabel\t|\t
                |\t-----:\t|\t:-----\t|\t:----:\t|\t
                |\t1\t|\t**8**\t|\tfirst\t|\t
                """, limited.toString());
        assertEquals("", new Table.Builder().build().toString());
        assertEquals(expected, limited);
        assertEquals(expected.hashCode(), limited.hashCode());
        assertNotEquals(builder.withRowLimit(3).build(), limited);
    }
}
