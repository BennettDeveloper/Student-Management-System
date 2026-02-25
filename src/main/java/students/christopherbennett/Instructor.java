package students.christopherbennett;

import java.util.ArrayList;

public class Instructor extends Person {

    private String department;
    private ArrayList<Student> studentList = new ArrayList<>();

    public Instructor(int id, String firstName, String lastName, String email, String department, ArrayList<Student> studentList) {
        super(id, firstName, lastName, email);
        this.department = department;
        this.studentList = studentList;
    }

    @Override
    public void getSummary() {
        System.out.println("---------------------------------------------------");
        System.out.println(getFirstName() + " " + getLastName() + "'s Roster");
        System.out.println("---------------------------------------------------");
        printStudentRoster();
    }

    public String getDepartment() {
        return department;
    }

    public ArrayList<Student> getStudentList() {
        return studentList;
    }

    public void addStudent(Student student)  {
        studentList.add(student);
    }

    public void printStudentRoster() {
        for(Student student: studentList) {
            System.out.println(student.getFirstName() + " | " + " Grade Level: " + student.getGradeLevel() + " | GPA: " + student.getGpa());
        }
    }

    public void createAnnouncement(String message) {
        System.out.println(message);
    }

}
