package nsu.lab.gradebook.studentbook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Semester {
    private final int number;
    private final List<BookRecord> records = new ArrayList<>();

    public Semester(int number) {
        if (number < 1 || number > 8) {
            throw new IllegalArgumentException("semester < 1 or semester>8");
        }
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void addRecord(BookRecord record) {
        if (record == null) {
            throw new NullPointerException("Record can't be null");
        }
        records.add(record);
    }

    public List<BookRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public boolean hasNoExamThrees() {
        for (var record : records) {
            if (record.controlType() == ControlType.EXAM && record.grade() <= 3) {
                return false;
            }
        }
        return true;
    }

    public boolean isAllExcellent() {
        if (records.isEmpty()) {
            return false;
        }
        for (var record : records) {
            if (record.controlType().isGraded() && record.grade() < 5) {
                return false;
            }
        }
        return true;
    }

    public int getGradedSum() {
        int sum = 0;
        for (var record : records) {
            if (record.controlType().isGraded()) {
                sum += record.grade();
            }
        }
        return sum;
    }

    public int getGradedCount() {
        int count = 0;
        for (var record : records) {
            if (record.controlType().isGraded()) {
                count++;
            }
        }
        return count;
    }
}