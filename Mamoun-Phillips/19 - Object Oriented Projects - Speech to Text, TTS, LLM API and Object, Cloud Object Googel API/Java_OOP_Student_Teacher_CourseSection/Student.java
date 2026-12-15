public class Student {

    private int studentID;
    private String firstName;
    private String lastName;

    public Student(int studentID, String firstName, String lastName) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void displayStudent() {
        System.out.println("ID: " + studentID +
                           ", Name: " + firstName + " " + lastName);
    }
}
