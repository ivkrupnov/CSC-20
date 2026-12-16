/*
 *  Student1.java  -  blueprint for a Student1 object.
 *  Stores an ID and a name in PRIVATE fields (encapsulation) and can print itself.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/Java_OOP_Student_Teacher_CourseSection"
 *    javac -d out *.java
 *    java -cp out Main13
 */
public class Student1 {

    private int studentID;                                         // FIELD: student ID number
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    /** Constructor: runs on "new Student1(id, first, last)" and fills in the fields. */
    public Student1(int studentID, String firstName, String lastName) {
        this.studentID = studentID;                                // "this." = this object's field
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /** Prints "ID: 1, Name: Ali Ahmad". Time: O(1). */
    public void displayStudent() {
        System.out.println("ID: " + studentID +
                           ", Name: " + firstName + " " + lastName);
    }
}
