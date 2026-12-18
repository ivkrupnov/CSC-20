/*
 * Teacher1 - a teacher object: an ID and a name in private fields, and a method to print itself.
 * No main() here: run Main13.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/Java_OOP_Student_Teacher_CourseSection"
 *   javac -d out *.java
 *   java -cp out Main13
 */

public class Teacher1 {

    private int teacherID;                                     // private: only this class can change it
    private String firstName;
    private String lastName;

    /** Constructor: runs on "new Teacher1(id, first, last)" and fills in the fields. */
    public Teacher1(int teacherID, String firstName, String lastName) {
        this.teacherID = teacherID;                            // this.teacherID = the field
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /** Prints "Teacher1: Mamoun A. (ID: 101)". Time: O(1). */
    public void displayTeacher() {
        System.out.println("Teacher: " + firstName + " " + lastName +
                           " (ID: " + teacherID + ")");
    }
}
