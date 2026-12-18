/*
 * Course - one class in the scheduler: name, section, room, professor, time and its student list.
 * No main() here: run LabPractice2.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.LabPractice2
 */
package Main;

import java.util.ArrayList;

public class Course {
	private String name;                         // e.g. "CSC 20"
	private String section;                      // e.g. "01"
	private String room;
	private String professor;
	private String time;
	private ArrayList<String> students = new ArrayList<>();   // grows as students enroll

	public Course(String name, String section, String room, String professor, String time) {
		this.name = name;
		this.section = section;
		this.room = room;
		this.professor = professor;
		this.time = time;
	}

	public String getName() { return name; }
	public String getSection() { return section; }
	public String getRoom() { return room; }
	public String getProfessor() { return professor; }
	public String getTime() { return time; }
	public ArrayList<String> getStudents() { return students; }

	// Adds a student unless they are already in this class.
	public boolean addStudent(String student) {
		if (students.contains(student)) {
			return false;
		}
		students.add(student);
		return true;
	}

	public String toString() {
		return name + " sec " + section + " | " + time + " | room " + room + " | " + professor
				+ " | " + students.size() + " enrolled";
	}
}
