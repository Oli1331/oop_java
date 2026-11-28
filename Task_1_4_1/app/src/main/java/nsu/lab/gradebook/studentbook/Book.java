package nsu.lab.gradebook.studentbook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nsu.lab.gradebook.person.Student;

public class Book {
    private final List<BookRecord> grade = new ArrayList<>();
    private final Student student;
    private int totalPlanned = 46;


    public Book(Student student) {
        this.student = student;
    }

    public Book(Student student, int totalPlanned) {
        this.student = student;
        this.totalPlanned = totalPlanned;
    }

    public void addRecord(BookRecord record) {
        grade.add(record);
    }

    public float getAverageGrade() {
        float res = 0;
        int count = 0;
        for (var el : grade) {
            if (el.controlType().isGraded()) {
                res += el.grade();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return res / count;
    }

    public boolean canTransferToBudget() {
        if (!student.isOnPaidBasis() || student.getSemester() < 3) {
            return false;
        }
        for (var el : grade) {
            if (el.controlType() == ControlType.EXAM && el.semester() >= (student.getSemester() - 2)) {
                if (el.grade() <= 3) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean canGetRedDiploma() {
        Map<String, BookRecord> finalGradeOnSubject = new HashMap<>();
        for (var el : grade) {
            BookRecord lastGrade = finalGradeOnSubject.getOrDefault(el.subject(), el);
            if (lastGrade.semester() <= el.semester() && el.controlType().isDiplomaIncluded()) {
                finalGradeOnSubject.put(el.subject(), el);
            }
            if (el.controlType() == ControlType.THESIS_DEFENSE && el.grade() < 5) {
                return false;
            }
        }
        if (finalGradeOnSubject.isEmpty()) {
            return true;
        }
        int countGreatFinalGrade = 0;
        for (var el : finalGradeOnSubject.entrySet()) {
            if (el.getValue().grade() < 4) {
                return false;
            }
            if (el.getValue().grade() == 5) {
                countGreatFinalGrade++;
            }
        }

        float average =
                (float) (countGreatFinalGrade + totalPlanned - finalGradeOnSubject.size()) / totalPlanned;
        return average >= 0.75;
    }

    public boolean canGetIncreasedScholarship() {
        if (student.isOnPaidBasis() || student.getSemester() < 1) {
            return false;
        }
        for (var el : grade) {
            if (el.semester() == (student.getSemester() - 1)
                    && ((el.controlType().isGraded() && el.grade() < 5)
                    || (!el.controlType().isGraded() && el.grade() > 0))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        res.append(student.getName()).append("\n===\n");
        for (var el : grade) {
            res.append("Subject: ").append(el.subject())
                    .append("\nControl Type: ").append(el.controlType())
                    .append("\nGrade: ").append(el.grade())
                    .append("\n---\n");
        }
        return res.toString();
    }
}
