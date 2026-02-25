package students.christopherbennett;

public class Student extends Person {

    private int gradeLevel;
    private double gpa;

    public Student(int id, String firstName, String lastName, String email, int gradeLevel, double gpa) {
        super(id, firstName, lastName, email);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;
    }

    @Override
    public void getSummary() {
        System.out.println("-----------------------------------------------------");
        System.out.println("Student: " + getFirstName() + " " + getLastName() + " | " +
                " Grade Level: " + getGradeLevel() + " | GPA: " + getGpa() +
                " | Honor Roll: " + isOnHonorRoll());
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public double getGpa() {
        return gpa;
    }

    boolean isOnHonorRoll() {

        if(gpa >= 3.0) {
            return true;
        }
        return false;
    }
}
