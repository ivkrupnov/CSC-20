/*
 *  Teacher.java  -  blueprint for a Teacher object.
 *  Stores an ID and a name in PRIVATE fields (encapsulation) and can print itself.
 *  Run the program from Main.java (this class has no main()).
 */
public class Teacher {

    private int teacherID;                                         // FIELD: teacher ID number
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    /** Constructor: runs on "new Teacher(id, first, last)" and fills in the fields. */
    public Teacher(int teacherID, String firstName, String lastName) {
        this.teacherID = teacherID;                                // "this." = this object's field
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /** Prints "Teacher: Mamoun A. (ID: 101)". Time: O(1). */
    public void displayTeacher() {
        System.out.println("Teacher: " + firstName + " " + lastName +
                           " (ID: " + teacherID + ")");
    }
}
