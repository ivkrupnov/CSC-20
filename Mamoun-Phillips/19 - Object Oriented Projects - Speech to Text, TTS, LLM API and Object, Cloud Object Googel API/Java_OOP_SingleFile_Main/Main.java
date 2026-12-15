// Java OOP Example: Student, Teacher, and CourseSection
// All classes are in one file: Main.java
// Compile: javac Main.java
// Run:     java Main

class Student {

    private int studentID;
    private String firstName;
    private String lastName;

    // Constructor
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

class Teacher {

    private int teacherID;
    private String firstName;
    private String lastName;

    // Constructor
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

class CourseSection {

    private String courseID;
    private String courseName;
    private Teacher teacher;
    private java.util.ArrayList<Student> students;

    // Constructor
    public CourseSection(String courseID, String courseName, Teacher teacher) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.teacher = teacher;
        students = new java.util.ArrayList<>();
    }

    // Add a student to this section
    public void addStudent(Student student) {
        students.add(student);
    }

    // Display course, teacher, and students
    public void displaySection() {
        System.out.println("\n================================");
        System.out.println("Course ID: " + courseID);
        System.out.println("Course Name: " + courseName);
        System.out.println("================================");

        teacher.displayTeacher();

        System.out.println("\nStudents in this section:");
        for (Student s : students) {
            s.displayStudent();
        }

        System.out.println("\nTotal Students: " + students.size());
    }
}

// Main class (the file must be named Main.java)
public class Main {

    public static void main(String[] args) {

        // Create a Teacher object
        Teacher t1 = new Teacher(101, "Mamoun", "A.");

        // Create five Student objects
        Student s1 = new Student(1, "Ali", "Ahmad");
        Student s2 = new Student(2, "Sara", "Khalil");
        Student s3 = new Student(3, "Omar", "Hassan");
        Student s4 = new Student(4, "Lina", "Yousef");
        Student s5 = new Student(5, "Noor", "Salem");

        // Create the course section and assign the teacher
        CourseSection c1 = new CourseSection("CSC130", "Data Structures", t1);

        // Add the five students to the section
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);

        // Display the section information
        c1.displaySection();
    }
}
