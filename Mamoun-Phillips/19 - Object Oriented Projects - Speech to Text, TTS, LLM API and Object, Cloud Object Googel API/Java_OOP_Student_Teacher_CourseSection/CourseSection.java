/*
 *  CourseSection.java  -  one class section: a course ID/name, ONE teacher, MANY students.
 *
 *  OOP: COMPOSITION ("has-a") - the section stores a reference to a Teacher object and
 *  an ArrayList of Student objects. Fields are private (encapsulation).
 *  DATA STRUCTURE: ArrayList<Student> - resizable array; add() O(1) amortized,
 *  looping over all n students O(n). Good fit because the class size can change.
 *  Run the program from Main.java (this class has no main()).
 */
import java.util.ArrayList;                                        // ArrayList lives in the java.util package

public class CourseSection {

    private String courseID;                                       // FIELD: e.g. "CSC130"
    private String courseName;                                     // FIELD: e.g. "Data Structures"
    private Teacher teacher;                                       // FIELD: the Teacher object for this section
    private ArrayList<Student> students;                           // FIELD: all Student objects enrolled

    /** Constructor: stores the course info and teacher, and starts an empty student list. */
    public CourseSection(String courseID, String courseName, Teacher teacher) {
        this.courseID = courseID;                                  // field = parameter
        this.courseName = courseName;                              // field = parameter
        this.teacher = teacher;                                    // keep a reference to the same Teacher object
        students = new ArrayList<>();                              // new empty list (size 0)
    }

    /** Adds one student to the end of the list. Changes object state. Time: O(1) amortized. */
    public void addStudent(Student student) {
        students.add(student);                                     // append to the ArrayList
    }

    /** Prints the course header, the teacher, every student, and the total. Time: O(n). */
    public void displaySection() {
        System.out.println("\n================================");
        System.out.println("Course ID: " + courseID);
        System.out.println("Course Name: " + courseName);
        System.out.println("================================");

        teacher.displayTeacher();                                  // delegate: the Teacher prints itself

        System.out.println("\nStudents in this section:");
        for (Student s : students) {                               // visit each Student in insertion order
            s.displayStudent();                                    // delegate: each Student prints itself
        }

        System.out.println("\nTotal Students: " + students.size()); // number of elements in the list
    }
}
