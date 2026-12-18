/*
 * Course - one class in the Lab 9 scheduler (the Lab Practice 2 Course plus days and a 24-hour start
 * time so classes can be sorted by time). No main() here: run Lab09.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab09 - Searching and Sorting the Class Scheduler"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main19.Lab09
 */
package Main19;

import java.util.ArrayList;

public class Course {
	private String name;                         // e.g. "CSC 20"
	private String section;                      // e.g. "01"
	private String room;
	private String professor;
	private String days;                         // e.g. "MW"
	private String startTime;                    // 24-hour "HH:MM", so it sorts as text: "09:00" < "13:30"
	private ArrayList<String> students = new ArrayList<>();

	public Course(String name, String section, String room, String professor, String days, String startTime) {
		this.name = name;
		this.section = section;
		this.room = room;
		this.professor = professor;
		this.days = days;
		this.startTime = startTime;
	}

	public String getName() { return name; }
	public String getSection() { return section; }
	public String getRoom() { return room; }
	public String getProfessor() { return professor; }
	public String getDays() { return days; }
	public String getStartTime() { return startTime; }
	public ArrayList<String> getStudents() { return students; }

	public boolean addStudent(String student) {
		if (students.contains(student)) {
			return false;
		}
		students.add(student);
		return true;
	}

	// Compares by class name, then section. "CSC 20" comes before "CSC 130": the subject is compared
	// as text and the course number as a number.
	public int compareNameSection(String otherName, String otherSection) {
		String[] a = name.trim().toUpperCase().split("\\s+");
		String[] b = otherName.trim().toUpperCase().split("\\s+");
		int result = a[0].compareTo(b[0]);                               // subject: CSC, MATH, ...
		if (result == 0 && a.length > 1 && b.length > 1) {
			result = Integer.compare(number(a[1]), number(b[1]));        // 20 vs 130
			if (result == 0) {
				result = a[1].compareTo(b[1]);                           // 11A vs 11B
			}
		}
		if (result == 0) {
			result = section.compareTo(otherSection);
		}
		return result;
	}

	public int compareNameSection(Course other) {
		return compareNameSection(other.name, other.section);
	}

	// The leading digits of "11A" -> 11.
	private static int number(String s) {
		String digits = s.replaceAll("\\D.*$", "");
		return digits.isEmpty() ? 0 : Integer.parseInt(digits);
	}

	public String toString() {
		return String.format("%-8s sec %s | %-3s %s | room %-8s | %-8s | %d enrolled",
				name, section, days, startTime, room, professor, students.size());
	}
}
