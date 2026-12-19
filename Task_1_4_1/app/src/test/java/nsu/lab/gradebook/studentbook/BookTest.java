package nsu.lab.gradebook.studentbook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import nsu.lab.gradebook.person.Student;
import nsu.lab.gradebook.studentbook.subject.Subject;
import nsu.lab.gradebook.studentbook.subject.SubjectKey;
import nsu.lab.gradebook.studentbook.subject.SubjectStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Book} class functionality.
 */
public class BookTest {
    private static final LocalDate SEM1_DATE = LocalDate.of(2025, 1, 20);
    private static final LocalDate SEM2_DATE = LocalDate.of(2025, 6, 20);
    private static final LocalDate SEM3_DATE = LocalDate.of(2026, 1, 20);
    private static final LocalDate SEM8_DATE = LocalDate.of(2028, 6, 20);

    private Student student;
    private Book book;

    @BeforeEach
    void generateBook() {
        student = new Student("Eugene", false);
        book = new Book(student, 3);

        book.addAttempt(1, "Мат. анализ", ControlType.EXAM, 4, SEM1_DATE);
        book.addAttempt(1, "Дискретная математика", ControlType.EXAM, 5, SEM1_DATE);
        book.addAttempt(1, "Императивное программирование",
                ControlType.DIFFERENTIATED_CREDIT, 5, SEM1_DATE);
        book.addAttempt(1, "Английский", ControlType.CREDIT, 1, SEM1_DATE);
        book.addAttempt(1, "История", ControlType.EXAM, 4, SEM1_DATE);
        book.addAttempt(1, "ОРГ", ControlType.DIFFERENTIATED_CREDIT, 4, SEM1_DATE);
        book.addAttempt(1, "ФИЗРА", ControlType.CREDIT, 1, SEM1_DATE);
        book.addAttempt(1, "ФИЗРА2", ControlType.CREDIT, 1, SEM1_DATE);
        book.addAttempt(1, "Цифровые платформы", ControlType.CREDIT, 1, SEM1_DATE);

        book.addAttempt(2, "Мат. анализ", ControlType.EXAM, 5, SEM2_DATE);
        book.addAttempt(2, "Дискретная математика", ControlType.EXAM, 4, SEM2_DATE);
        book.addAttempt(2, "Декларативное программирование",
                ControlType.DIFFERENTIATED_CREDIT, 4, SEM2_DATE);
        book.addAttempt(2, "Императивное программирование", ControlType.EXAM, 5, SEM2_DATE);
        book.addAttempt(2, "Английский", ControlType.DIFFERENTIATED_CREDIT, 5, SEM2_DATE);
        book.addAttempt(2, "История", ControlType.CREDIT, 1, SEM2_DATE);
        book.addAttempt(2, "ФИЗРА", ControlType.CREDIT, 1, SEM2_DATE);
        book.addAttempt(2, "ФИЗРА2", ControlType.CREDIT, 1, SEM2_DATE);
        book.addAttempt(2, "Цифровые платформы",
                ControlType.DIFFERENTIATED_CREDIT, 4, SEM2_DATE);
    }

    @Test
    void getAverageGradeTest() {
        assertEquals(4.5f, book.getAverageGrade(), 0.05f);
        Book clearBook = new Book(student, 3);
        assertEquals(0.0f, clearBook.getAverageGrade(), 0.001f);
    }

    @Test
    void canTransferToBudgetTest() {
        assertFalse(book.canTransferToBudget());
        student.setOnPaidBasis(true);
        assertTrue(book.canTransferToBudget());

        book.addAttempt(2, "Плохой предмет", ControlType.EXAM, 3, SEM2_DATE);
        assertFalse(book.canTransferToBudget());
    }

    @Test
    void canGetRedDiplomaTest() {
        assertTrue(book.canGetRedDiploma());
        book.addAttempt(3, "Плохой предмет", ControlType.EXAM, 3, SEM3_DATE);
        assertFalse(book.canGetRedDiploma());

        Book badBook = new Book(student, 3, 3);
        assertTrue(badBook.canGetRedDiploma());

        badBook.addAttempt(2, "Плохой предмет", ControlType.EXAM, 4, SEM2_DATE);
        assertFalse(badBook.canGetRedDiploma());

        Book thesisDefenseBook = new Book(student, 3);
        assertFalse(thesisDefenseBook.addAttempt(8, "THESIS_DEFENSE",
                ControlType.THESIS_DEFENSE, 4, SEM8_DATE));
        thesisDefenseBook.setCurrentSemester(8);
        assertTrue(thesisDefenseBook.addAttempt(8, "THESIS_DEFENSE",
                ControlType.THESIS_DEFENSE, 4, SEM8_DATE));
        assertFalse(thesisDefenseBook.canGetRedDiploma());
    }

    @Test
    void canGetIncreasedScholarshipTest() {
        assertFalse(book.canGetIncreasedScholarship());
        Book goodBook = new Book(student, 3);
        goodBook.addAttempt(2, "Легкий предмет", ControlType.EXAM, 5, SEM2_DATE);
        assertTrue(goodBook.canGetIncreasedScholarship());

        student.setOnPaidBasis(true);
        assertFalse(goodBook.canGetIncreasedScholarship());
    }

    @Test
    void setBadSemesterToBookTest() {
        assertThrows(IllegalArgumentException.class, () -> book.setCurrentSemester(9));
        assertThrows(IllegalArgumentException.class, () -> book.setCurrentSemester(0));
    }

    @Test
    void failedAttemptStatusAndExclusionFromAverageTest() {
        Book testBook = new Book(new Student("Ivan", true), 3);
        testBook.addAttempt(1, "Алгебра", ControlType.EXAM, 5, SEM1_DATE);
        testBook.addAttempt(2, "Физика", ControlType.EXAM, 2, SEM2_DATE);
        testBook.addAttempt(2, "Физкультура", ControlType.CREDIT, 0, SEM2_DATE);

        Subject physics = testBook.getSubject(2, new SubjectKey(ControlType.EXAM, "Физика"));
        Subject pe = testBook.getSubject(2, new SubjectKey(ControlType.CREDIT, "Физкультура"));

        assertNotNull(physics);
        assertNotNull(pe);
        assertEquals(SubjectStatus.FAILED, physics.getStatus());
        assertEquals(SubjectStatus.FAILED, pe.getStatus());
        assertNull(physics.getLastPositiveAttempt());
        assertNull(pe.getLastPositiveAttempt());

        assertEquals(5.0f, testBook.getAverageGrade(), 0.001f);
        assertFalse(testBook.canTransferToBudget());
    }

    @Test
    void retakeChangesStatusAndRecalculatesAllMetricsTest() {
        Student paidStudent = new Student("Anna", true);
        Book testBook = new Book(paidStudent, 3);

        testBook.addAttempt(1, "Алгебра", ControlType.EXAM, 5, SEM1_DATE);
        testBook.addAttempt(2, "Мат. анализ", ControlType.EXAM, 2, LocalDate.of(2025, 6, 10));
        testBook.addAttempt(2, "Английский", ControlType.CREDIT, 0, LocalDate.of(2025, 6, 12));

        assertFalse(testBook.canTransferToBudget());

        testBook.addAttempt(2, "Мат. анализ", ControlType.EXAM, 5, LocalDate.of(2025, 6, 25));
        testBook.addAttempt(2, "Английский", ControlType.CREDIT, 1, LocalDate.of(2025, 6, 26));

        Subject math = testBook.getSubject(2, new SubjectKey(ControlType.EXAM, "Мат. анализ"));
        assertNotNull(math);
        assertEquals(SubjectStatus.PASSED, math.getStatus());
        assertEquals(2, math.getAttempts().size());
        assertEquals(5, math.getLastPositiveAttempt().grade());

        assertEquals(5.0f, testBook.getAverageGrade(), 0.001f);
        assertTrue(testBook.canTransferToBudget());

        paidStudent.setOnPaidBasis(false);
        assertTrue(testBook.canGetIncreasedScholarship());
    }

    @Test
    void latestPositiveAttemptByDateIsUsedTest() {
        Book testBook = new Book(new Student("Petr", false), 8);

        testBook.addAttempt(2, "ООП", ControlType.EXAM, 2, LocalDate.of(2025, 6, 10));
        testBook.addAttempt(2, "ООП", ControlType.EXAM, 5, LocalDate.of(2025, 6, 20));
        testBook.addAttempt(2, "ООП", ControlType.EXAM, 4, LocalDate.of(2025, 6, 15));

        Subject oop = testBook.getSubject(2, new SubjectKey(ControlType.EXAM, "ООП"));
        assertNotNull(oop);
        assertEquals(3, oop.getAttempts().size());
        assertEquals(5, oop.getLastPositiveAttempt().grade());
        assertEquals(5.0f, testBook.getAverageGrade(), 0.001f);

        testBook.addAttempt(2, "ООП", ControlType.EXAM, 3, LocalDate.of(2025, 6, 30));
        assertEquals(3, oop.getLastPositiveAttempt().grade());
        assertEquals(3.0f, testBook.getAverageGrade(), 0.001f);
        assertFalse(testBook.canGetRedDiploma());

        Book thesisBook = new Book(new Student("Olga", false), 8);
        thesisBook.addAttempt(8, "ВКР", ControlType.THESIS_DEFENSE, 2, LocalDate.of(2028, 6, 10));
        assertFalse(thesisBook.canGetRedDiploma());

        thesisBook.addAttempt(8, "ВКР", ControlType.THESIS_DEFENSE, 5, LocalDate.of(2028, 6, 25));
        assertTrue(thesisBook.canGetRedDiploma());
    }
}