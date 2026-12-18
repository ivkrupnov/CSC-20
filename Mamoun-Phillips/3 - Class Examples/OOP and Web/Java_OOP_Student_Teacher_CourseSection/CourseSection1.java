/*
 * CourseSection1 - one class section: a course ID and name, ONE teacher and MANY students.
 * Composition (has-a): it keeps a reference to a Teacher1 and an ArrayList of Student1 objects. No main() here: run Main13.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/Java_OOP_Student_Teacher_CourseSection"
 *   javac -d out *.java
 *   java -cp out Main13
 */

import java.util.ArrayList;

public class CourseSection1 {

    private String courseID;
    private String courseName;
    private Teacher1 teacher;                                  // has-a: the section's teacher
    private ArrayList<Student1> students;                      // has-many: the enrolled students

    /** Constructor: stores the course info and teacher, and starts an empty student list. */
    public CourseSection1(String courseID, String courseName, Teacher1 teacher) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.teacher = teacher;
        students = new ArrayList<>();                          // start with an empty list
    }

    /** Adds one student to the end of the list. Changes object state. Time: O(1) amortized. */
    public void addStudent(Student1 student) {
        students.add(student);
    }

    /** Prints the course header, the teacher, every student, and the total. Time: O(n). */
    public void displaySection() {
        System.out.println("\n================================");
        System.out.println("Course ID: " + courseID);
        System.out.println("Course Name: " + courseName);
        System.out.println("================================");

        teacher.displayTeacher();                              // the Teacher1 object prints itself

        System.out.println("\nStudents in this section:");
        for (Student1 s : students) {                          // each student, in the order added
            s.displayStudent();
        }

        System.out.println("\nTotal Students: " + students.size());
    }
}
