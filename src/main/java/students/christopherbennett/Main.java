package students.christopherbennett;

import java.util.ArrayList;

public class Main {


    public static void main(String[] args) {

        Student student1 = new Student(11, "Chris", "Bee", "cbee@gmail.com", 12, 2.8);
        Student student2 = new Student(1, "Coreye", "Ross", "cross@gmail.com", 6, 3.9);
        Student student3 = new Student(8, "Samantha", "Kooman", "skoom@gmail.com", 6, 4.0);

        ArrayList<Student> studentList = new ArrayList<>();
        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);

        Instructor jordan = new Instructor(8, "Jordan", "Eldridge", "jeldridge@gmail.com", "Math", studentList);
        Instructor james = new Instructor(21, "James","Barclay", "jbarclay@gmail.com", "English", studentList);

        jordan.createAnnouncement("Welcome to Code Differently Class!");
        //Store mix of Student and Instructor objects in a single list.
        ArrayList<Person> people = new ArrayList<>();

        people.add(jordan);
        people.add(james);

        people.add(student1);
        people.add(student2);
        people.add(student3);

        //Print each of their summaries.
        for(Person person: people) {
            person.getSummary();
        }

    }




}
