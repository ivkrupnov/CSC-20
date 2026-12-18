/*
 * LabPractice2 - Lab Practice 2, Option 1: a class scheduler like Sacramento State's.
 * main() creates 10 classes; a Scanner menu lets you list them, search by name, section, room,
 * professor or time, and select a class by name and section, which adds you to its student list.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.LabPractice2
 */
package Main;

import java.util.ArrayList;
import java.util.Scanner;

public class LabPractice2 {
	public static void main(String[] args) {
		ClassScheduler scheduler = new ClassScheduler();
		scheduler.addCourse(new Course("CSC 20", "01", "RVR 1010", "Phillips", "MW 9:00"));
		scheduler.addCourse(new Course("CSC 20", "02", "RVR 1012", "Mamoun", "TR 12:00"));
		scheduler.addCourse(new Course("CSC 28", "01", "RVR 2004", "Nguyen", "MW 13:30"));
		scheduler.addCourse(new Course("CSC 35", "01", "SCL 1102", "Garcia", "TR 9:00"));
		scheduler.addCourse(new Course("CSC 60", "03", "RVR 3008", "Patel", "F 10:00"));
		scheduler.addCourse(new Course("CSC 130", "01", "RVR 1010", "Kim", "MW 15:00"));
		scheduler.addCourse(new Course("MATH 30", "05", "BRH 204", "Lopez", "MWF 8:00"));
		scheduler.addCourse(new Course("MATH 31", "02", "BRH 206", "Chen", "TR 10:30"));
		scheduler.addCourse(new Course("PHYS 11A", "01", "SQU 120", "Brown", "MW 11:00"));
		scheduler.addCourse(new Course("ENGL 20", "04", "MRP 1002", "Davis", "TR 15:00"));

		Scanner input = new Scanner(System.in);
		System.out.print("Your name: ");
		String student = input.nextLine().trim();

		while (true) {
			System.out.println("\n1. List classes  2. Search  3. Select a class  0. Quit");
			System.out.print("Choice: ");
			String choice = input.nextLine().trim();
			if (choice.equals("0")) {
				break;
			} else if (choice.equals("1")) {
				print(scheduler.getCourses());
			} else if (choice.equals("2")) {
				System.out.print("Search by (name, section, room, professor, time): ");
				String field = input.nextLine().trim().toLowerCase();
				System.out.print("Keyword: ");
				print(scheduler.search(field, input.nextLine().trim()));
			} else if (choice.equals("3")) {
				System.out.print("Class name (e.g. CSC 20): ");
				String name = input.nextLine().trim();
				System.out.print("Section (e.g. 01): ");
				Course c = scheduler.select(name, input.nextLine().trim());
				if (c == null) {
					System.out.println("No such class.");
				} else if (c.addStudent(student)) {
					System.out.println("Added " + student + " to " + c);   // the student list grows
				} else {
					System.out.println("You are already in that class.");
				}
			}
		}
		input.close();
	}

	// Prints each course on its own line, or a message if the list is empty.
	private static void print(ArrayList<Course> list) {
		if (list.isEmpty()) {
			System.out.println("No classes found.");
		}
		for (Course c : list) {
			System.out.println(c);
		}
	}
}
