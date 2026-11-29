package nsu.lab.gradebook.studentbook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import nsu.lab.gradebook.person.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Book} class functionality.
 */
public class BookTest {
    Student student;
    Book book;

    @BeforeEach
    void generateBook() {
        student = new Student("Eugene", false, 3);
        book = new Book(student);
        book.addRecord(new BookRecord("Мат. анализ",
                1, ControlType.EXAM, 4));
        book.addRecord(new BookRecord("Дискретная математика",
                1, ControlType.EXAM, 5));
        book.addRecord(new BookRecord("Императивное программирование",
                1, ControlType.DIFFERENTIATED_CREDIT, 5));
        book.addRecord(new BookRecord("Английский",
                1, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("История",
                1, ControlType.EXAM, 4));
        book.addRecord(new BookRecord("ОРГ",
                1, ControlType.DIFFERENTIATED_CREDIT, 4));
        book.addRecord(new BookRecord("ФИЗРА",
                1, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("ФИЗРА2",
                1, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("Цифровые платформы",
                1, ControlType.CREDIT, 1));


        book.addRecord(new BookRecord("Мат. анализ",
                2, ControlType.EXAM, 5));
        book.addRecord(new BookRecord("Дискретная математика",
                2, ControlType.EXAM, 4));
        book.addRecord(new BookRecord("Декларативное программирование",
                2, ControlType.DIFFERENTIATED_CREDIT, 4));
        book.addRecord(new BookRecord("Императивное программирование",
                2, ControlType.EXAM, 5));
        book.addRecord(new BookRecord("Английский",
                2, ControlType.DIFFERENTIATED_CREDIT, 5));
        book.addRecord(new BookRecord("История",
                2, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("ФИЗРА",
                2, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("ФИЗРА2",
                2, ControlType.CREDIT, 1));
        book.addRecord(new BookRecord("Цифровые платформы",
                2, ControlType.DIFFERENTIATED_CREDIT, 4));
    }

    @Test
    void getAverageGradeTest() {
        assertEquals(4.5f, book.getAverageGrade(), 0.05);
        Book clearBook = new Book(student);
        assertEquals(0, clearBook.getAverageGrade());

    }

    @Test
    void canTransferToBudgetTest() {
        assertFalse(book.canTransferToBudget());
        student.setOnPaidBasis(true);
        assertTrue(book.canTransferToBudget());

        book.addRecord(new BookRecord("Плохой предмет", 2, ControlType.EXAM, 3));
        assertFalse(book.canTransferToBudget());

    }

    @Test
    void canGetRedDiplomaTest() {
        assertTrue(book.canGetRedDiploma());
        book.addRecord(new BookRecord("Плохой предмет", 3, ControlType.EXAM, 3));
        assertFalse(book.canGetRedDiploma());

        Book badBook = new Book(student, 3);
        assertTrue(badBook.canGetRedDiploma());

        badBook.addRecord(new BookRecord("Плохой предмет", 2, ControlType.EXAM, 4));
        assertFalse(badBook.canGetRedDiploma());

        Book thesisDefenseBook = new Book(student);
        assertFalse(thesisDefenseBook.addRecord(new BookRecord("THESIS_DEFENSE", 8,
                ControlType.THESIS_DEFENSE,
                4)));
        student.setSemester(8);
        assertTrue(thesisDefenseBook.addRecord(new BookRecord("THESIS_DEFENSE", 8,
                ControlType.THESIS_DEFENSE,
                4)));
        assertFalse(thesisDefenseBook.canGetRedDiploma());


    }


    @Test
    void canGetIncreasedScholarshipTest() {
        assertFalse(book.canGetIncreasedScholarship());
        Book goodBook = new Book(student);
        goodBook.addRecord(new BookRecord("Легкий предмет", 2, ControlType.EXAM, 5));
        assertTrue(goodBook.canGetIncreasedScholarship());
        student.setOnPaidBasis(true);
        assertFalse(goodBook.canGetIncreasedScholarship());
    }

    @Test
    void setBadSemestrToStudent() {
        assertThrows(IllegalArgumentException.class, () -> student.setSemester(9));
    }

}
