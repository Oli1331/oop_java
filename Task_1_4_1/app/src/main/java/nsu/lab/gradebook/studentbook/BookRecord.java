package nsu.lab.gradebook.studentbook;

/**
 * Represents an academic record in a student gradebook.
 *
 * @param subject     subject name
 * @param semester    semester number
 * @param controlType type of control
 * @param grade       grade earned
 */
public record BookRecord(String subject,
                         int semester,
                         ControlType controlType,
                         int grade) {
}
