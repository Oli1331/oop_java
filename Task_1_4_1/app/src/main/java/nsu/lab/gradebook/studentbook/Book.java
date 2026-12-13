package nsu.lab.gradebook.studentbook;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import nsu.lab.gradebook.person.Student;
import nsu.lab.gradebook.studentbook.subject.Attempt;
import nsu.lab.gradebook.studentbook.subject.Subject;
import nsu.lab.gradebook.studentbook.subject.SubjectKey;

/**
 * Represents a student's gradebook containing semesters and evaluation logic.
 */
public class Book {
    private static final int DEFAULT_TOTAL_PLANNED = 46;

    private final Map<Integer, Semester> semesters = new TreeMap<>();
    private final Student student;
    private int currentSemester;
    private final int totalPlanned;

    /**
     * Constructs a gradebook for a student with default planned subjects count.
     *
     * @param student         target student
     * @param currentSemester target current semester (1-8)
     */
    public Book(Student student, int currentSemester) {
        this(student, currentSemester, DEFAULT_TOTAL_PLANNED);
    }

    /**
     * Constructs a gradebook for a student with custom planned subjects count.
     *
     * @param student         target student
     * @param currentSemester target current semester (1-8)
     * @param totalPlanned    total planned diploma subjects in curriculum
     */
    public Book(Student student, int currentSemester, int totalPlanned) {
        this.student = Objects.requireNonNull(student, "Student can't be null");
        if (totalPlanned < 0) {
            throw new IllegalArgumentException("totalPlanned must be non-negative");
        }
        this.totalPlanned = totalPlanned;
        setCurrentSemester(currentSemester);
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
     * @param currentSemester target current semester (1-8)
     */
    public void setCurrentSemester(int currentSemester) {
        if (currentSemester < 1 || currentSemester > 8) {
            throw new IllegalArgumentException("Semester must be between 1 and 8");
        }
        this.currentSemester = currentSemester;
    }

    /**
     * Adds an attempt for a subject to the specified semester.
     *
     * @param numSemester semester number
     * @param key         subject identifier (control type + name)
     * @param attempt     attempt with date and grade
     * @return true if added successfully, false if semester is out of valid range
     */
    public boolean addAttempt(int numSemester, SubjectKey key, Attempt attempt) {
        Objects.requireNonNull(key, "SubjectKey can't be null");
        Objects.requireNonNull(attempt, "Attempt can't be null");
        if (numSemester <= 0 || numSemester > currentSemester) {
            return false;
        }
        Semester semester = semesters.computeIfAbsent(numSemester, Semester::new);
        semester.addAttempt(key, attempt);
        return true;
    }

    /**
     * Convenience overload to add an attempt by raw parameters.
     *
     * @param numSemester semester number
     * @param subjectName subject name
     * @param controlType control type
     * @param grade       received grade
     * @param date        date of the attempt
     * @return true if added successfully, false if semester is out of valid range
     */
    public boolean addAttempt(
            int numSemester,
            String subjectName,
            ControlType controlType,
            int grade,
            LocalDate date
    ) {
        return addAttempt(
                numSemester,
                new SubjectKey(controlType, subjectName),
                new Attempt(date, grade)
        );
    }

    /**
     * Finds a subject in the specified semester.
     *
     * @param numSemester semester number
     * @param key         subject identifier
     * @return subject if present, or null if not found
     */
    public Subject getSubject(int numSemester, SubjectKey key) {
        Semester semester = semesters.get(numSemester);
        if (semester == null) {
            return null;
        }
        return semester.getSubject(key);
    }

    /**
     * Computes average grade of all passed graded subjects using their last positive attempts.
     *
     * @return average grade or 0 if no passed graded subjects exist
     */
    public float getAverageGrade() {
        int sum = 0;
        int count = 0;
        for (Semester semester : semesters.values()) {
            Semester.GradeStats stats = semester.getGradeStats();
            sum += stats.sum();
            count += stats.count();
        }
        if (count == 0) {
            return 0;
        }
        return (float) sum / count;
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
            Semester semester = semesters.get(i);
            if (semester == null || !semester.hasNoExamThrees()) {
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
        Map<String, Integer> finalGrades = new HashMap<>();

        for (Semester semester : semesters.values()) {
            if (semester.hasNonExcellentThesis()) {
                return false;
            }
            finalGrades.putAll(semester.getDiplomaGrades());
        }

        int excellentCount = 0;
        for (int grade : finalGrades.values()) {
            if (grade < 4) {
                return false;
            }
            if (grade == 5) {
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
        return previousSemester != null && previousSemester.isAllExcellent();
    }
}