/*
 * =====================================================================================
 *  Main13.java  -  Java OOP: Student1, Teacher1, and CourseSection1 (one class per file)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Creates one Teacher1, five Students, and one CourseSection1, adds the students to
 *    the section, and prints the roster.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/Java_OOP_Student_Teacher_CourseSection"
 *    javac -d out *.java
 *    java -cp out Main13
 *
 *  WHERE OBJECTS ARE CREATED: every "new" below. WHERE DATA IS STORED: the private
 *  fields inside Student1, Teacher1 and CourseSection1. WHICH METHOD CHANGES STATE:
 *  addStudent() (the list grows).
 * =====================================================================================
 */
public class Main13 {

    public static void main(String[] args) {                       // program entry point

        // Create a Teacher1 object
        Teacher1 t1 = new Teacher1(101, "Mamoun", "A.");             // calls Teacher1's constructor

        // Create five Student1 objects
        Student1 s1 = new Student1(1, "Ali", "Ahmad");               // each line creates one Student1 object
        Student1 s2 = new Student1(2, "Sara", "Khalil");
        Student1 s3 = new Student1(3, "Omar", "Hassan");
        Student1 s4 = new Student1(4, "Lina", "Yousef");
        Student1 s5 = new Student1(5, "Noor", "Salem");

        // Create a CourseSection1 and assign its teacher
        CourseSection1 c1 = new CourseSection1(                      // calls CourseSection1's constructor
                "CSC130",                                          // courseID
                "Data Structures",                                 // courseName
                t1                                                 // the Teacher1 object created above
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
