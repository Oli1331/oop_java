package nsu.lab.gradebook.person;

/**
 * Represents a student with name, study payment basis, and current semester.
 */
public class Student {
    private final String name;
    private boolean onPaidBasis;

    /**
     * Constructs a student instance.
     *
     * @param name      student's full name
     * @param paidBasis true if student pays for tuition, false if on budget
     * @param semester  current semester number (1-8)
     */
    public Student(String name, boolean paidBasis) {
        this.name = name;
        onPaidBasis = paidBasis;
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


}
