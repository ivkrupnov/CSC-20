/*
 * ClassScheduler - holds the Course objects and can search them by any field or select one
 * by class name and section. No main() here: run LabPractice2.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.LabPractice2
 */
package Main;

import java.util.ArrayList;

public class ClassScheduler {
	private ArrayList<Course> courses = new ArrayList<>();

	public void addCourse(Course c) {
		courses.add(c);
	}

	public ArrayList<Course> getCourses() {
		return courses;
	}

	// Every course whose chosen field contains the keyword (ignoring capital letters). O(n).
	// field: "name", "section", "room", "professor" or "time".
	public ArrayList<Course> search(String field, String keyword) {
		ArrayList<Course> found = new ArrayList<>();
		String key = keyword.toLowerCase();
		for (Course c : courses) {
			String value;
			switch (field) {
				case "name":      value = c.getName(); break;
				case "section":   value = c.getSection(); break;
				case "room":      value = c.getRoom(); break;
				case "professor": value = c.getProfessor(); break;
				default:          value = c.getTime(); break;
			}
			if (value.toLowerCase().contains(key)) {
				found.add(c);
			}
		}
		return found;
	}

	// The course with this exact name and section, or null if there is none. O(n).
	public Course select(String name, String section) {
		for (Course c : courses) {
			if (c.getName().equalsIgnoreCase(name) && c.getSection().equals(section)) {
				return c;
			}
		}
		return null;
	}
}
