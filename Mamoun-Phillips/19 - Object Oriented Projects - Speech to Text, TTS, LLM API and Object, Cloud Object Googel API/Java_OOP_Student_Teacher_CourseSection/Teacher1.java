/*
 *  Teacher1.java  -  blueprint for a Teacher1 object.
 *  Stores an ID and a name in PRIVATE fields (encapsulation) and can print itself.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/Java_OOP_Student_Teacher_CourseSection"
 *    javac -d out *.java
 *    java -cp out Main13
 */
public class Teacher1 {

    private int teacherID;                                         // FIELD: teacher ID number
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    /** Constructor: runs on "new Teacher1(id, first, last)" and fills in the fields. */
    public Teacher1(int teacherID, String firstName, String lastName) {
        this.teacherID = teacherID;                                // "this." = this object's field
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /** Prints "Teacher1: Mamoun A. (ID: 101)". Time: O(1). */
    public void displayTeacher() {
        System.out.println("Teacher: " + firstName + " " + lastName +
                           " (ID: " + teacherID + ")");
    }
}
