package nsu.lab.gradebook.studentbook.subject;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Attempt of subject
 *
 * @param date type of control
 * @param grade       grade earned
 */
public record Attempt(LocalDate date, int grade) {
    public Attempt {
        Objects.requireNonNull(date, "Date must not be null");
    }
}