package nsu.lab.gradebook.studentbook;

public record BookRecord(String subject,
                         int semester,
                         ControlType controlType,
                         int grade) {
}
