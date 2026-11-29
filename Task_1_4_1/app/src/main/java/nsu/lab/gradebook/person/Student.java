package nsu.lab.gradebook.person;

/**
 * Represents a student with name, study payment basis, and current semester.
 */
public class Student {
    private final String name;
    private boolean onPaidBasis;
    private int semester;

    /**
     * Constructs a student instance.
     *
     * @param name      student's full name
     * @param paidBasis true if student pays for tuition, false if on budget
     * @param semester  current semester number (1-8)
     */
    public Student(String name, boolean paidBasis, int semester) {
        this.name = name;
        onPaidBasis = paidBasis;
        this.semester = semester;
    }

    /**
     * Gets student's name.
     *
     * @return student's name
     */
    public String getName() {
        return name;
    }

    /**
     * Checks if student is on paid basis.
     *
     * @return true if on paid basis, false otherwise
     */
    public boolean isOnPaidBasis() {
        return onPaidBasis;
    }

    /**
     * Sets whether student is on paid basis.
     *
     * @param onPaidBasis true if paid, false if budget
     */
    public void setOnPaidBasis(boolean onPaidBasis) {
        this.onPaidBasis = onPaidBasis;
    }

    /**
     * Gets current semester of student.
     *
     * @return semester number
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Sets current semester of student.
     *
     * @param semester semester number (must be 1-8)
     */
    public void setSemester(int semester) {
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("semester < 1 or semester>8");
        }
        this.semester = semester;
    }
}
