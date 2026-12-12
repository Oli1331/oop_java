package nsu.lab.gradebook.studentbook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a semester with academic records.
 */
public class Semester {
    private final int number;
    private final List<BookRecord> records = new ArrayList<>();

    /**
     * Constructs a semester.
     *
     * @param number semester number (1-8)
     */
    public Semester(int number) {
        if (number < 1 || number > 8) {
            throw new IllegalArgumentException("semester < 1 or semester>8");
        }
        this.number = number;
    }

    /**
     * Gets the semester number.
     *
     * @return semester number
     */
    public int getNumber() {
        return number;
    }

    /**
     * Adds an academic record to the semester.
     *
     * @param record record to add
     */
    public void addRecord(BookRecord record) {
        if (record == null) {
            throw new NullPointerException("Record can't be null");
        }
        records.add(record);
    }

    /**
     * Gets unmodifiable list of records in this semester.
     *
     * @return list of academic records
     */
    public List<BookRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    /**
     * Checks if there are no grades equal to 3 or lower for exams.
     *
     * @return true if no exam grade is 3 or below, false otherwise
     */
    public boolean hasNoExamThrees() {
        for (var record : records) {
            if (record.controlType() == ControlType.EXAM && record.grade() <= 3) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if all graded records in this semester have excellent grade (5).
     *
     * @return true if all graded records are 5, false if empty or has non-5 grades
     */
    public boolean isAllExcellent() {
        if (records.isEmpty()) {
            return false;
        }
        for (var record : records) {
            if (record.controlType().isGraded() && record.grade() < 5) {
                return false;
            }
        }
        return true;
    }
}
