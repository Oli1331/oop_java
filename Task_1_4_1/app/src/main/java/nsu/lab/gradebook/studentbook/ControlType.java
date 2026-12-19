package nsu.lab.gradebook.studentbook;

/**
 * Types of academic control for student assignments and exams.
 */
public enum ControlType {
    /** Assignment control type. */
    ASSIGNMENT(true, false),
    /** Control work control type. */
    CONTROL_WORK(true, false),
    /** Colloquium control type. */
    COLLOQUIUM(true, false),
    /** Exam control type. */
    EXAM(true, true),
    /** Differentiated credit control type. */
    DIFFERENTIATED_CREDIT(true, true),
    /** Credit control type. */
    CREDIT(false, false),
    /** Internship defense control type. */
    INTERNSHIP_DEFENSE(true, true),
    /** Thesis defense control type. */
    THESIS_DEFENSE(true, true);

    private final boolean graded;
    private final boolean diplomaIncluded;

    ControlType(boolean graded, boolean diplomaIncluded) {
        this.graded = graded;
        this.diplomaIncluded = diplomaIncluded;
    }

    /**
     * Checks if control type has a numeric grade.
     *
     * @return true if graded, false otherwise
     */
    public boolean isGraded() {
        return graded;
    }

    /**
     * Checks if control type is included in diploma evaluation.
     *
     * @return true if included in diploma, false otherwise
     */
    public boolean isDiplomaIncluded() {
        return diplomaIncluded;
    }
}
