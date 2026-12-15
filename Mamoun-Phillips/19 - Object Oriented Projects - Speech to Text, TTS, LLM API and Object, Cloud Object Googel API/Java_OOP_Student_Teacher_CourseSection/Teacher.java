public class Teacher {

    private int teacherID;
    private String firstName;
    private String lastName;

    public Teacher(int teacherID, String firstName, String lastName) {
        this.teacherID = teacherID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void displayTeacher() {
        System.out.println("Teacher: " + firstName + " " + lastName +
                           " (ID: " + teacherID + ")");
    }
}
