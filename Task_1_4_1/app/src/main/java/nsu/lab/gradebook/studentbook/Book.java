package nsu.lab.gradebook.studentbook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nsu.lab.gradebook.person.Student;

/**
 * Represents a student's gradebook containing academic records and logic for evaluations.
 */
public class Book {
    private final Map<Integer, Semester> semesters = new HashMap<>();
    private final Student student;
    private int currentSemester;
    private int totalPlanned = 46;

    /**
     * Constructs a gradebook for a student with default planned subjects count.
     *
     * @param student         target student
     * @param currentSemester target current semester
     */
    public Book(Student student, int currentSemester) {
        this.student = student;
        this.currentSemester = currentSemester;
    }

    /**
     * Gets current semester number.
     *
     * @return current semester number
     */
    public int getCurrentSemester() {
        return currentSemester;
    }

    /**
     * Sets current semester for a student with validation.
     *
     * @param currentSemester target currentSemester
     */
    public void setCurrentSemester(int currentSemester) {
        if (currentSemester < 1 || currentSemester > 8) {
            throw new IllegalArgumentException("semester < 1 or semester>8");
        }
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
     * Adds an academic record to the specified semester.
     *
     * @param numSemester semester number
     * @param record      record to add
     * @return true if added successfully, false if semester is invalid
     */
    public boolean addRecord(int numSemester, BookRecord record) {
        if (numSemester <= 0 || numSemester > currentSemester) {
            return false;
        }
        Semester sem = semesters.computeIfAbsent(numSemester, Semester::new);
        sem.addRecord(record);
        return true;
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
        for (int i = currentSemester - 2; i < currentSemester; i++) {
            if (!semesters.get(i).hasNoExamThrees()) {
                return false;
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
        Map<String, BookRecord> finalGrades = new HashMap<>();
        List<Integer> sortedSemesters = new ArrayList<>(semesters.keySet());
        Collections.sort(sortedSemesters);

        for (int semesterNumber : sortedSemesters) {
            Semester semester = semesters.get(semesterNumber);
            for (BookRecord record : semester.getRecords()) {
                if (record.controlType() == ControlType.THESIS_DEFENSE && record.grade() < 5) {
                    return false;
                }
                if (!record.controlType().isDiplomaIncluded()) {
                    continue;
                }
                finalGrades.put(record.subject(), record);
            }
        }

        int excellentCount = 0;
        for (BookRecord record : finalGrades.values()) {
            if (record.grade() < 4) {
                return false;
            }
            if (record.grade() == 5) {
                excellentCount++;
            }
        }

        int completed = finalGrades.size();
        int remaining = Math.max(0, totalPlanned - completed);
        int total = completed + remaining;

        if (total == 0) {
            return true;
        }

        double maxPossibleExcellentRatio = (double) (excellentCount + remaining) / total;
        return maxPossibleExcellentRatio >= 0.75;
    }


    /**
     * Checks if student is eligible for an increased scholarship.
     *
     * @return true if eligible, false otherwise
     */
    public boolean canGetIncreasedScholarship() {
        if (student.isOnPaidBasis() || currentSemester < 2) {
            return false;
        }
        Semester previousSemester = semesters.get(currentSemester - 1);
        if (previousSemester == null) {
            return false;
        }
        return previousSemester.isAllExcellent();
    }
}
