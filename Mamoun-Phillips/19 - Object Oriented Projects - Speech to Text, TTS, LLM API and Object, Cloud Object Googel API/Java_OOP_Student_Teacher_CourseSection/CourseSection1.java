/*
 *  CourseSection1.java  -  one class section: a course ID/name, ONE teacher, MANY students.
 *
 *  OOP: COMPOSITION ("has-a") - the section stores a reference to a Teacher1 object and
 *  an ArrayList of Student1 objects. Fields are private (encapsulation).
 *  DATA STRUCTURE: ArrayList<Student1> - resizable array; add() O(1) amortized,
 *  looping over all n students O(n). Good fit because the class size can change.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/Java_OOP_Student_Teacher_CourseSection"
 *    javac -d out *.java
 *    java -cp out Main13
 */
import java.util.ArrayList;                                        // ArrayList lives in the java.util package

public class CourseSection1 {

    private String courseID;                                       // FIELD: e.g. "CSC130"
    private String courseName;                                     // FIELD: e.g. "Data Structures"
    private Teacher1 teacher;                                       // FIELD: the Teacher1 object for this section
    private ArrayList<Student1> students;                           // FIELD: all Student1 objects enrolled

    /** Constructor: stores the course info and teacher, and starts an empty student list. */
    public CourseSection1(String courseID, String courseName, Teacher1 teacher) {
        this.courseID = courseID;                                  // field = parameter
        this.courseName = courseName;                              // field = parameter
        this.teacher = teacher;                                    // keep a reference to the same Teacher1 object
        students = new ArrayList<>();                              // new empty list (size 0)
    }

    /** Adds one student to the end of the list. Changes object state. Time: O(1) amortized. */
    public void addStudent(Student1 student) {
        students.add(student);                                     // append to the ArrayList
    }

    /** Prints the course header, the teacher, every student, and the total. Time: O(n). */
    public void displaySection() {
        System.out.println("\n================================");
        System.out.println("Course ID: " + courseID);
        System.out.println("Course Name: " + courseName);
        System.out.println("================================");

        teacher.displayTeacher();                                  // delegate: the Teacher1 prints itself

        System.out.println("\nStudents in this section:");
        for (Student1 s : students) {                               // visit each Student1 in insertion order
            s.displayStudent();                                    // delegate: each Student1 prints itself
        }

        System.out.println("\nTotal Students: " + students.size()); // number of elements in the list
    }
}
