package nsu.lab.gradebook.studentbook;

public enum ControlType {
    ASSIGNMENT(true, false),
    CONTROL_WORK(true, false),
    COLLOQUIUM(true, false),
    EXAM(true, true),
    DIFFERENTIATED_CREDIT(true, true),
    CREDIT(false, false),
    INTERNSHIP_DEFENSE(true, true),
    THESIS_DEFENSE(true, true);

    private final boolean graded;
    private final boolean diplomaIncluded;

    ControlType(boolean graded, boolean diplomaIncluded) {
        this.graded = graded;
        this.diplomaIncluded = diplomaIncluded;
    }

    public boolean isGraded() {
        return graded;
    }

    public boolean isDiplomaIncluded() {
        return diplomaIncluded;
    }
}