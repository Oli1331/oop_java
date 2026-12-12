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
        student = new Student("Eugene", false);
        book = new Book(student, 3);
        book.addRecord(1, new BookRecord("Мат. анализ",
                ControlType.EXAM, 4));
        book.addRecord(1, new BookRecord("Дискретная математика",
                ControlType.EXAM, 5));
        book.addRecord(1, new BookRecord("Императивное программирование",
                ControlType.DIFFERENTIATED_CREDIT, 5));
        book.addRecord(1, new BookRecord("Английский",
                ControlType.CREDIT, 1));
        book.addRecord(1, new BookRecord("История",
                ControlType.EXAM, 4));
        book.addRecord(1, new BookRecord("ОРГ",
                ControlType.DIFFERENTIATED_CREDIT, 4));
        book.addRecord(1, new BookRecord("ФИЗРА",
                ControlType.CREDIT, 1));
        book.addRecord(1, new BookRecord("ФИЗРА2",
                ControlType.CREDIT, 1));
        book.addRecord(1, new BookRecord("Цифровые платформы",
                ControlType.CREDIT, 1));


        book.addRecord(2, new BookRecord("Мат. анализ",
                ControlType.EXAM, 5));
        book.addRecord(2, new BookRecord("Дискретная математика",
                ControlType.EXAM, 4));
        book.addRecord(2, new BookRecord("Декларативное программирование",
                ControlType.DIFFERENTIATED_CREDIT, 4));
        book.addRecord(2, new BookRecord("Императивное программирование",
                ControlType.EXAM, 5));
        book.addRecord(2, new BookRecord("Английский",
                ControlType.DIFFERENTIATED_CREDIT, 5));
        book.addRecord(2, new BookRecord("История",
                ControlType.CREDIT, 1));
        book.addRecord(2, new BookRecord("ФИЗРА",
                ControlType.CREDIT, 1));
        book.addRecord(2, new BookRecord("ФИЗРА2",
                ControlType.CREDIT, 1));
        book.addRecord(2, new BookRecord("Цифровые платформы",
                ControlType.DIFFERENTIATED_CREDIT, 4));
    }

    @Test
    void getAverageGradeTest() {
        assertEquals(4.5f, book.getAverageGrade(), 0.05);
        Book clearBook = new Book(student, 3);
        assertEquals(0, clearBook.getAverageGrade());

    }

    @Test
    void canTransferToBudgetTest() {
        assertFalse(book.canTransferToBudget());
        student.setOnPaidBasis(true);
        assertTrue(book.canTransferToBudget());

        book.addRecord(2, new BookRecord("Плохой предмет", ControlType.EXAM, 3));
        assertFalse(book.canTransferToBudget());

    }

    @Test
    void canGetRedDiplomaTest() {
        assertTrue(book.canGetRedDiploma());
        book.addRecord(3, new BookRecord("Плохой предмет", ControlType.EXAM, 3));
        assertFalse(book.canGetRedDiploma());

        Book badBook = new Book(student, 3, 3);
        assertTrue(badBook.canGetRedDiploma());

        badBook.addRecord(2, new BookRecord("Плохой предмет", ControlType.EXAM, 4));
        assertFalse(badBook.canGetRedDiploma());

        Book thesisDefenseBook = new Book(student, 3);
        assertFalse(thesisDefenseBook.addRecord(8, new BookRecord("THESIS_DEFENSE",
                ControlType.THESIS_DEFENSE,
                4)));
        thesisDefenseBook.setCurrentSemester(8);
        assertTrue(thesisDefenseBook.addRecord(8, new BookRecord("THESIS_DEFENSE",
                ControlType.THESIS_DEFENSE,
                4)));
        assertFalse(thesisDefenseBook.canGetRedDiploma());


    }


    @Test
    void canGetIncreasedScholarshipTest() {
        assertFalse(book.canGetIncreasedScholarship());
        Book goodBook = new Book(student, 3);
        goodBook.addRecord(2, new BookRecord("Легкий предмет", ControlType.EXAM, 5));
        assertTrue(goodBook.canGetIncreasedScholarship());
        student.setOnPaidBasis(true);
        assertFalse(goodBook.canGetIncreasedScholarship());
    }

    @Test
    void setBadSemestrToStudent() {
        assertThrows(IllegalArgumentException.class, () -> book.setCurrentSemester(9));
    }

}
