package nsu.lab.gradebook.studentbook.subject;

import nsu.lab.gradebook.studentbook.ControlType;

import java.util.Objects;

/**
 * Attempt of subject
 *
 * @param controlType type of control
 * @param name       name of subject
 */
public record SubjectKey(ControlType controlType, String name) {
    public SubjectKey {
        Objects.requireNonNull(controlType, "ControlType must not be null");
        Objects.requireNonNull(name, "Name must not be null");
    }
}