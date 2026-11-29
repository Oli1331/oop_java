package nsu.lab.gradebook;

import nsu.lab.gradebook.person.Student;
import nsu.lab.gradebook.studentbook.Book;
import nsu.lab.gradebook.studentbook.BookRecord;
import nsu.lab.gradebook.studentbook.ControlType;

/**
 * Main application entry point for gradebook demonstration.
 */
public class Main {
    /**
     * Entry point of the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        Book studentBook = new Book(new Student("Eugene Ustimov", false, 3));
        studentBook.addRecord(new BookRecord("Мат. анализ", 1, ControlType.EXAM, 4));
        studentBook.addRecord(new BookRecord("Мат. анализ", 2, ControlType.EXAM, 5));
        studentBook.addRecord(new BookRecord("ТФКП", 3, ControlType.EXAM, 5));

        System.out.println(studentBook);

    }
}
