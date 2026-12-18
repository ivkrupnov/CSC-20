/*
 * Main13 - the Student / Teacher / CourseSection example with one class per file
 * (Student1, Teacher1, CourseSection1). Creates a teacher, five students and a section, then prints
 * the roster. Java_OOP_SingleFile_Main is the same program in one file.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/Java_OOP_Student_Teacher_CourseSection"
 *   javac -d out *.java
 *   java -cp out Main13
 */

public class Main13 {

    public static void main(String[] args) {

        // Create a Teacher1 object
        Teacher1 t1 = new Teacher1(101, "Mamoun", "A.");       // calls Teacher1's constructor

        // Create five Student1 objects
        Student1 s1 = new Student1(1, "Ali", "Ahmad");
        Student1 s2 = new Student1(2, "Sara", "Khalil");
        Student1 s3 = new Student1(3, "Omar", "Hassan");
        Student1 s4 = new Student1(4, "Lina", "Yousef");
        Student1 s5 = new Student1(5, "Noor", "Salem");

        // Create a CourseSection1 and assign its teacher
        CourseSection1 c1 = new CourseSection1(
                "CSC130",
                "Data Structures",
                t1                                             // the Teacher1 object created above
        );

        // Add students to the section
        c1.addStudent(s1);                                     // list: [s1]
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);                                     // [s1, s2, s3, s4, s5]

        // Display section information
        c1.displaySection();
    }
}
