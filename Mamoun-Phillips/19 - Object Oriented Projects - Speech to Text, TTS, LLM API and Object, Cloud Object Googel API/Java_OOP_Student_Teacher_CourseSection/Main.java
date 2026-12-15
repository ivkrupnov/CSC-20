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

        // Create a CourseSection and assign its teacher
        CourseSection c1 = new CourseSection(
                "CSC130",
                "Data Structures",
                t1
        );

        // Add students to the section
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);

        // Display section information
        c1.displaySection();
    }
}
