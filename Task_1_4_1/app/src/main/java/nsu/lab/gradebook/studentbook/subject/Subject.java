package nsu.lab.gradebook.studentbook.subject;

import nsu.lab.gradebook.studentbook.ControlType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Subject {
    private final ControlType controlType;
    private final String name;
    private final List<Attempt> attempts = new ArrayList<>();
    private Attempt lastPositiveAttempt;

    public Subject(ControlType controlType, String name) {
        this.controlType = Objects.requireNonNull(controlType);
        this.name = Objects.requireNonNull(name);
    }

    public void addAttempt(Attempt attempt) {
        Objects.requireNonNull(attempt, "Attempt must not be null");
        attempts.add(attempt);

        if (isPositive(attempt.grade())
                && (lastPositiveAttempt == null
                || !attempt.date().isBefore(lastPositiveAttempt.date()))) {
            lastPositiveAttempt = attempt;
        }
    }

    private boolean isPositive(int grade) {
        return controlType.isGraded() ? grade >= 3 : grade > 0;
    }

    public SubjectStatus getStatus() {
        return lastPositiveAttempt != null ? SubjectStatus.PASSED : SubjectStatus.FAILED;
    }

    public Attempt getLastPositiveAttempt() {
        return lastPositiveAttempt;
    }

    public ControlType getControlType() {
        return controlType;
    }

    public String getName() {
        return name;
    }

    public List<Attempt> getAttempts() {
        return Collections.unmodifiableList(attempts);
    }
}