import java.util.ArrayList;

public class CourseSection {

    private String courseID;
    private String courseName;
    private Teacher teacher;
    private ArrayList<Student> students;

    public CourseSection(String courseID, String courseName, Teacher teacher) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.teacher = teacher;
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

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
