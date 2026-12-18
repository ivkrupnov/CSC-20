/*
 * Java OOP Example: Student, Teacher, and CourseSection
 * All classes are in one file: Main12.java
 *
 * A CourseSection HAS-A Teacher and HAS-MANY Students (an ArrayList). main() creates a teacher,
 * five students and one section, adds the students, and prints the section.
 * Java_OOP_Student_Teacher_CourseSection is the same program split into separate files.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/Java_OOP_SingleFile_Main"
 *   javac -d out *.java
 *   java -cp out Main12
 */

class Student {                                                // a class is a blueprint for objects

    private int studentID;                                     // private fields: only this class can change them
    private String firstName;
    private String lastName;

    // Constructor
    public Student(int studentID, String firstName, String lastName) {  // constructor: runs on new Student(...)
        this.studentID = studentID;                            // this.studentID = the field, studentID = the parameter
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
    private Teacher teacher;                                   // has-a: a reference to a Teacher object
    private java.util.ArrayList<Student> students;             // has-many: a list of Student objects

    // Constructor
    public CourseSection(String courseID, String courseName, Teacher teacher) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.teacher = teacher;
        students = new java.util.ArrayList<>();                // start with an empty list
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

        teacher.displayTeacher();                              // the Teacher object prints itself

        System.out.println("\nStudents in this section:");
        for (Student s : students) {                           // for-each: s = each Student in turn
            s.displayStudent();
        }

        System.out.println("\nTotal Students: " + students.size());
    }
}

public class Main12 {

    public static void main(String[] args) {

        // Create a Teacher object
        Teacher t1 = new Teacher(101, "Mamoun", "A.");         // object created: the constructor fills its fields

        // Create five Student objects
        Student s1 = new Student(1, "Ali", "Ahmad");
        Student s2 = new Student(2, "Sara", "Khalil");
        Student s3 = new Student(3, "Omar", "Hassan");
        Student s4 = new Student(4, "Lina", "Yousef");
        Student s5 = new Student(5, "Noor", "Salem");

        // Create the course section and assign the teacher
        CourseSection c1 = new CourseSection("CSC130", "Data Structures", t1);  // the section keeps a reference to t1

        // Add the five students to the section
        c1.addStudent(s1);                                     // list: [s1]
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);                                     // [s1, s2, s3, s4, s5]

        // Display the section information
        c1.displaySection();
    }
}
