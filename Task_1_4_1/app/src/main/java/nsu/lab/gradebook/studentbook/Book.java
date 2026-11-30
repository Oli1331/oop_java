package nsu.lab.gradebook.studentbook;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import nsu.lab.gradebook.person.Student;

/**
 * Represents a student's gradebook containing academic records and logic for evaluations.
 */
public class Book {
    private final Map<Integer, Semester> semesters = new HashMap<>();
    private final Student student;
    private final int currentSemester;
    private int totalPlanned = 46;

    /**
     * Constructs a gradebook for a student with default planned subjects count.
     *
     * @param student target student
     * @param currentSemester target currentSemester
     */
    public Book(Student student, int currentSemester) {
        this.student = student;
        this.currentSemester = currentSemester;
    }

    /**
     * Constructs a gradebook for a student with custom planned subjects count.
     *
     * @param student      target student
     * @param totalPlanned total planned records in curriculum
     * @param currentSemester target currentSemester
     */
    public Book(Student student, int currentSemester, int totalPlanned) {
        this.student = student;
        this.totalPlanned = totalPlanned;
        this.currentSemester = currentSemester;

    }

    /**
     * Adds an academic record to the gradebook.
     *
     * @param record record to add
     * @return true if record's semester is less or equal to student's current semester, false otherwise
     */
    public boolean addRecord(int numSemester, BookRecord record) {
        if (numSemester <= currentSemester && numSemester > 0) {
            Semester sem = semesters.get(numSemester - 1);
            if (Objects.isNull(sem)) {
                sem = new Semester(numSemester - 1);
            }
            sem.addRecord(record);
        }
        return false;
    }

    /**
     * Computes average grade of all graded records.
     *
     * @return average grade or 0 if no graded records exist
     */
    public float getAverageGrade() {
        float res = 0;
        int count = 0;
        for (var s : semesters.values()) {
            for (var sub : s.getRecords()) {

                if (sub.controlType().isGraded()) {
                    res += sub.grade();
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0;
        }
        return res / count;
    }

    /**
     * Checks if student is eligible to transfer from paid to budget status.
     *
     * @return true if eligible, false otherwise
     */
    public boolean canTransferToBudget() {
        if (!student.isOnPaidBasis() || currentSemester < 3) {
            return false;
        }
        for (var el : grade) {
            if (el.controlType() == ControlType.EXAM && el.semester() >= (student.getSemester() - 2)) {
                if (el.grade() <= 3) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if student is eligible for a red diploma.
     *
     * @return true if eligible, false otherwise
     */
    public boolean canGetRedDiploma() {
        Map<String, BookRecord> finalGradeOnSubject = new HashMap<>();
        for (var el : grade) {
            BookRecord lastGrade = finalGradeOnSubject.getOrDefault(el.subject(), el);
            if (lastGrade.semester() <= el.semester() && el.controlType().isDiplomaIncluded()) {
                finalGradeOnSubject.put(el.subject(), el);
            }
            if (el.controlType() == ControlType.THESIS_DEFENSE && el.grade() < 5) {
                return false;
            }
        }
        if (finalGradeOnSubject.isEmpty()) {
            return true;
        }
        int countGreatFinalGrade = 0;
        for (var el : finalGradeOnSubject.entrySet()) {
            if (el.getValue().grade() < 4) {
                return false;
            }
            if (el.getValue().grade() == 5) {
                countGreatFinalGrade++;
            }
        }

        float average =
                (float) (countGreatFinalGrade + totalPlanned - finalGradeOnSubject.size()) / totalPlanned;
        return average >= 0.75;
    }

    /**
     * Checks if student is eligible for an increased scholarship.
     *
     * @return true if eligible, false otherwise
     */
    public boolean canGetIncreasedScholarship() {
        if (student.isOnPaidBasis() || student.getSemester() < 1) {
            return false;
        }
        for (var el : grade) {
            if (el.semester() == (student.getSemester() - 1)
                    && ((el.controlType().isGraded() && el.grade() < 5)
                    || (!el.controlType().isGraded() && el.grade() > 0))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        res.append(student.getName()).append("\n===\n");
        for (var el : grade) {
            res.append("Subject: ").append(el.subject())
                    .append("\nControl Type: ").append(el.controlType())
                    .append("\nGrade: ").append(el.grade())
                    .append("\n---\n");
        }
        return res.toString();
    }
}
