// Java OOP Example: Student, Teacher, and CourseSection
// All classes are in one file: Main.java
// Compile: javac Main.java
// Run:     java Main
//
// =====================================================================================
//  HOW TO RUN IN VS CODE
//    File > Open Folder... -> pick the Java_OOP_SingleFile_Main folder.
//    Open Main.java and click "Run" above "public static void main".
//    (Terminal: javac Main.java   then   java Main)
//
//  OOP CONCEPTS TO TALK ABOUT
//    - CLASS = a blueprint (Student, Teacher, CourseSection).
//    - OBJECT = one thing built from the blueprint with "new" (t1, s1..s5, c1 in main).
//    - FIELDS store each object's data; they are "private" (ENCAPSULATION) so only the
//      class's own methods can read/change them.
//    - CONSTRUCTOR = special method that runs on "new" and fills in the fields.
//    - COMPOSITION / "has-a": a CourseSection HAS a Teacher and HAS a list of Students.
//    - Only ONE public class is allowed per file, and the file must be named after it
//      (Main.java). Student, Teacher and CourseSection have no "public", so they can
//      live in the same file.
//
//  DATA STRUCTURE: ArrayList<Student> - a resizable array. add() is O(1) amortized,
//  looping over all students is O(n). It fits because the number of students can grow.
// =====================================================================================

class Student {                                                    // blueprint for a student (package-private, not public)

    private int studentID;                                         // FIELD: the student's ID number
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    // Constructor
    public Student(int studentID, String firstName, String lastName) { // runs when we write new Student(...)
        this.studentID = studentID;                                // this.studentID = field, studentID = parameter
        this.firstName = firstName;                                // copy parameter into the object's field
        this.lastName = lastName;                                  // copy parameter into the object's field
    }

    // Prints this student's data on one line. Time: O(1).
    public void displayStudent() {
        System.out.println("ID: " + studentID +                    // "+" joins (concatenates) strings
                           ", Name: " + firstName + " " + lastName);
    }
}

class Teacher {                                                    // blueprint for a teacher

    private int teacherID;                                         // FIELD: teacher ID
    private String firstName;                                      // FIELD: first name
    private String lastName;                                       // FIELD: last name

    // Constructor
    public Teacher(int teacherID, String firstName, String lastName) {
        this.teacherID = teacherID;                                // store the ID
        this.firstName = firstName;                                // store the first name
        this.lastName = lastName;                                  // store the last name
    }

    // Prints the teacher's name and ID. Time: O(1).
    public void displayTeacher() {
        System.out.println("Teacher: " + firstName + " " + lastName +
                           " (ID: " + teacherID + ")");
    }
}

class CourseSection {                                              // blueprint for one class section

    private String courseID;                                       // FIELD: e.g. "CSC130"
    private String courseName;                                     // FIELD: e.g. "Data Structures"
    private Teacher teacher;                                       // FIELD: reference to a Teacher object (has-a)
    private java.util.ArrayList<Student> students;                 // FIELD: list of Student objects (has-many)

    // Constructor
    public CourseSection(String courseID, String courseName, Teacher teacher) {
        this.courseID = courseID;                                  // store the course ID
        this.courseName = courseName;                              // store the course name
        this.teacher = teacher;                                    // store the reference to the teacher
        students = new java.util.ArrayList<>();                    // start with an EMPTY list of students
    }

    // Add a student to this section
    // Input: a Student object.  Changes the object's state: the list grows by 1.  Time: O(1) amortized.
    public void addStudent(Student student) {
        students.add(student);                                     // append to the end of the ArrayList
    }

    // Display course, teacher, and students
    // Time: O(n) where n = number of students (one print per student).
    public void displaySection() {
        System.out.println("\n================================");  // \n = start with a blank line
        System.out.println("Course ID: " + courseID);
        System.out.println("Course Name: " + courseName);
        System.out.println("================================");

        teacher.displayTeacher();                                  // ask the Teacher object to print itself

        System.out.println("\nStudents in this section:");
        for (Student s : students) {                               // for-each: s is each Student in the list, in order
            s.displayStudent();                                    // ask that Student object to print itself
        }

        System.out.println("\nTotal Students: " + students.size()); // size() = how many items are in the list
    }
}

// Main class (the file must be named Main.java)
public class Main {

    public static void main(String[] args) {                       // program starts here

        // Create a Teacher object
        Teacher t1 = new Teacher(101, "Mamoun", "A.");             // OBJECT CREATED: constructor fills its 3 fields

        // Create five Student objects
        Student s1 = new Student(1, "Ali", "Ahmad");               // each "new" makes a separate object in memory
        Student s2 = new Student(2, "Sara", "Khalil");
        Student s3 = new Student(3, "Omar", "Hassan");
        Student s4 = new Student(4, "Lina", "Yousef");
        Student s5 = new Student(5, "Noor", "Salem");

        // Create the course section and assign the teacher
        CourseSection c1 = new CourseSection("CSC130", "Data Structures", t1); // section stores a reference to t1

        // Add the five students to the section
        c1.addStudent(s1);                                         // list now: [s1]
        c1.addStudent(s2);                                         // [s1, s2]
        c1.addStudent(s3);                                         // [s1, s2, s3]
        c1.addStudent(s4);                                         // [s1, s2, s3, s4]
        c1.addStudent(s5);                                         // [s1, s2, s3, s4, s5]

        // Display the section information
        c1.displaySection();                                       // prints course, teacher, all 5 students, and the total
    }
}
