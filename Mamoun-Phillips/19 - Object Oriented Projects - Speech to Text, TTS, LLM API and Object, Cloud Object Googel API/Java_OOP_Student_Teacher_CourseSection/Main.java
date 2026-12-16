/*
 * =====================================================================================
 *  Main.java  -  Java OOP: Student, Teacher, and CourseSection (one class per file)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Creates one Teacher, five Students, and one CourseSection, adds the students to
 *    the section, and prints the roster.
 *
 *  HOW TO RUN IN VS CODE
 *    File > Open Folder... -> pick the Java_OOP_Student_Teacher_CourseSection folder.
 *    Open Main.java and click "Run" above main(). VS Code compiles all 4 files for you.
 *  TERMINAL (in this folder):   javac *.java   then   java Main
 *
 *  WHERE OBJECTS ARE CREATED: every "new" below. WHERE DATA IS STORED: the private
 *  fields inside Student, Teacher and CourseSection. WHICH METHOD CHANGES STATE:
 *  addStudent() (the list grows).
 * =====================================================================================
 */
public class Main {

    public static void main(String[] args) {                       // program entry point

        // Create a Teacher object
        Teacher t1 = new Teacher(101, "Mamoun", "A.");             // calls Teacher's constructor

        // Create five Student objects
        Student s1 = new Student(1, "Ali", "Ahmad");               // each line creates one Student object
        Student s2 = new Student(2, "Sara", "Khalil");
        Student s3 = new Student(3, "Omar", "Hassan");
        Student s4 = new Student(4, "Lina", "Yousef");
        Student s5 = new Student(5, "Noor", "Salem");

        // Create a CourseSection and assign its teacher
        CourseSection c1 = new CourseSection(                      // calls CourseSection's constructor
                "CSC130",                                          // courseID
                "Data Structures",                                 // courseName
                t1                                                 // the Teacher object created above
        );

        // Add students to the section
        c1.addStudent(s1);                                         // students list: [s1]
        c1.addStudent(s2);                                         // [s1, s2]
        c1.addStudent(s3);                                         // [s1, s2, s3]
        c1.addStudent(s4);                                         // [s1, s2, s3, s4]
        c1.addStudent(s5);                                         // [s1, s2, s3, s4, s5]

        // Display section information
        c1.displaySection();                                       // prints header, teacher, 5 students, total
    }
}
