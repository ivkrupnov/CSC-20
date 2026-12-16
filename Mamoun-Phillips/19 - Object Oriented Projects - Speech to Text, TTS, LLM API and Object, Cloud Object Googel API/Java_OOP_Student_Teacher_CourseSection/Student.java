/*
 *  Student.java  -  blueprint for a Student object.
 *  Stores an ID and a name in PRIVATE fields (encapsulation) and can print itself.
 *  Run the program from Main.java (this class has no main()).
 */
public class Student {

    private int studentID;                                         // FIELD: student ID number
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    /** Constructor: runs on "new Student(id, first, last)" and fills in the fields. */
    public Student(int studentID, String firstName, String lastName) {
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
