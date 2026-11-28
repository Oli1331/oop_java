package nsu.lab.gradebook.person;

public class Student {
    private String name;
    private boolean onPaidBasis;
    private int semester;

    public Student(String name, boolean paidBasis, int semester){
        this.name = name;
        onPaidBasis = paidBasis;
        this.semester = semester;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name can't be null");
        }
        this.name = name;
    }

    public boolean isOnPaidBasis() {
        return onPaidBasis;
    }

    public void setOnPaidBasis(boolean onPaidBasis) {
        this.onPaidBasis = onPaidBasis;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("semester < 1 or semester>8");
        }
        this.semester = semester;
    }
}
