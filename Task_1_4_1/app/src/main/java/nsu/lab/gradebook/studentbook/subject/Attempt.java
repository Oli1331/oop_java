package nsu.lab.gradebook.studentbook.subject;

import java.time.LocalDate;
import java.util.Objects;

public record Attempt(LocalDate date, int grade) {
    public Attempt {
        Objects.requireNonNull(date, "Date must not be null");
    }
}