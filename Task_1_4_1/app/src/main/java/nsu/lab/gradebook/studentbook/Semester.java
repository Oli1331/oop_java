package nsu.lab.gradebook.studentbook;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import nsu.lab.gradebook.studentbook.subject.Attempt;
import nsu.lab.gradebook.studentbook.subject.Subject;
import nsu.lab.gradebook.studentbook.subject.SubjectKey;

/**
 * Represents a semester with academic subjects and their attempts.
 */
public class Semester {
    private final int number;
    private final Map<SubjectKey, Subject> subjects = new HashMap<>();

    /**
     * Holds sum and count of grades for single-pass average calculation.
     *
     * @param sum   sum of positive grades
     * @param count number of passed graded subjects
     */
    public record GradeStats(int sum, int count) {
    }

    /**
     * Constructs a semester.
     *
     * @param number semester number (1-8)
     */
    public Semester(int number) {
        if (number < 1 || number > 8) {
            throw new IllegalArgumentException("Semester must be between 1 and 8");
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
     * Adds an attempt for a subject in this semester (creates the subject if needed).
     *
     * @param key     subject identifier (control type + name)
     * @param attempt attempt with date and grade
     */
    public void addAttempt(SubjectKey key, Attempt attempt) {
        Objects.requireNonNull(key, "SubjectKey can't be null");
        Objects.requireNonNull(attempt, "Attempt can't be null");

        Subject subject = subjects.computeIfAbsent(
                key, k -> new Subject(k.controlType(), k.name())
        );
        subject.addAttempt(attempt);
    }

    /**
     * Convenience overload to add an attempt without manually creating key and attempt objects.
     *
     * @param subjectName subject name
     * @param controlType control type
     * @param grade       received grade
     * @param date        date of the attempt
     */
    public void addAttempt(String subjectName, ControlType controlType, int grade, LocalDate date) {
        addAttempt(new SubjectKey(controlType, subjectName), new Attempt(date, grade));
    }

    /**
     * Gets an unmodifiable collection of subjects in this semester.
     *
     * @return collection of subjects
     */
    public Collection<Subject> getSubjects() {
        return Collections.unmodifiableCollection(subjects.values());
    }

    /**
     * Finds a subject in this semester by its key.
     *
     * @param key subject identifier
     * @return subject if present, or null if not found
     */
    public Subject getSubject(SubjectKey key) {
        return subjects.get(key);
    }

    /**
     * Collects sum and count of last positive grades for all graded subjects in one pass.
     * Failed subjects (without positive attempts) are excluded.
     *
     * @return grade statistics for this semester
     */
    public GradeStats getGradeStats() {
        int sum = 0;
        int count = 0;
        for (Subject subject : subjects.values()) {
            if (subject.getControlType().isGraded()) {
                Attempt lastPositive = subject.getLastPositiveAttempt();
                if (lastPositive != null) {
                    sum += lastPositive.grade();
                    count++;
                }
            }
        }
        return new GradeStats(sum, count);
    }

    /**
     * Checks if all exams in this semester are passed with a grade higher than 3.
     *
     * @return true if there are no failed exams or exams with grade 3, false otherwise
     */
    public boolean hasNoExamThrees() {
        for (Subject subject : subjects.values()) {
            if (subject.getControlType() == ControlType.EXAM) {
                Attempt lastPositive = subject.getLastPositiveAttempt();
                if (lastPositive == null || lastPositive.grade() <= 3) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if all subjects in this semester are passed and all graded ones are 5.
     *
     * @return true if semester is non-empty, has no failed subjects, and all graded are 5
     */
    public boolean isAllExcellent() {
        if (subjects.isEmpty()) {
            return false;
        }
        for (Subject subject : subjects.values()) {
            Attempt lastPositive = subject.getLastPositiveAttempt();
            if (lastPositive == null) {
                return false;
            }
            if (subject.getControlType().isGraded() && lastPositive.grade() < 5) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if the thesis defense in this semester was failed or graded below 5.
     *
     * @return true if thesis defense exists and is not excellent
     */
    public boolean hasNonExcellentThesis() {
        for (Subject subject : subjects.values()) {
            if (subject.getControlType() == ControlType.THESIS_DEFENSE) {
                Attempt lastPositive = subject.getLastPositiveAttempt();
                if (lastPositive == null || lastPositive.grade() < 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Returns map of subject names to their last positive grades for diploma-included subjects.
     *
     * @return map of subject name to grade
     */
    public Map<String, Integer> getDiplomaGrades() {
        Map<String, Integer> diplomaGrades = new HashMap<>();
        for (Subject subject : subjects.values()) {
            if (subject.getControlType().isDiplomaIncluded()) {
                Attempt lastPositive = subject.getLastPositiveAttempt();
                if (lastPositive != null) {
                    diplomaGrades.put(subject.getName(), lastPositive.grade());
                }
            }
        }
        return diplomaGrades;
    }
}