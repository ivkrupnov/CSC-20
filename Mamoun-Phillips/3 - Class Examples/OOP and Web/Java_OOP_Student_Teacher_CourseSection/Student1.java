/*
 * Student1 - a student object: an ID and a name in private fields, and a method to print itself.
 * No main() here: run Main13.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/Java_OOP_Student_Teacher_CourseSection"
 *   javac -d out *.java
 *   java -cp out Main13
 */

public class Student1 {

    private int studentID;                                     // private: only this class can change it
    private String firstName;
    private String lastName;

    /** Constructor: runs on "new Student1(id, first, last)" and fills in the fields. */
    public Student1(int studentID, String firstName, String lastName) {
        this.studentID = studentID;                            // this.studentID = the field
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /** Prints "ID: 1, Name: Ali Ahmad". Time: O(1). */
    public void displayStudent() {
        System.out.println("ID: " + studentID +
                           ", Name: " + firstName + " " + lastName);
    }
}
