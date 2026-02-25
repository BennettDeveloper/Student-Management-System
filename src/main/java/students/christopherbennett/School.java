package students.christopherbennett;

import java.util.ArrayList;

public class School {
    private ArrayList<Student> studentList = new ArrayList<>();
    private ArrayList<Instructor> instructorList = new ArrayList<>();

    public ArrayList<Instructor> getInstructorList() {
        return instructorList;
    }

    public ArrayList<Student> getStudentList() {
        return studentList;
    }

    void printStudentList() {
        for(Student student : studentList) {
            System.out.println(student);
        }
    }

    void printInstructorList() {
        for(Instructor instructor : instructorList) {
            System.out.println();
        }
    }
}
