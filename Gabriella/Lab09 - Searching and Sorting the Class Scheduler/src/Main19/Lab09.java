/*
 * Lab09 - Lab Practice 9: a Scanner menu for the class scheduler. List the 12 classes, sort them by
 * name and section, professor or time (selection sort) or by name with merge sort, and find a class
 * by name and section with binary search, then enroll in it.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab09 - Searching and Sorting the Class Scheduler"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main19.Lab09
 */
package Main19;

import java.util.Scanner;

public class Lab09 {
	public static void main(String[] args) {
		ClassScheduler scheduler = new ClassScheduler();
		scheduler.addCourse(new Course("MATH 30", "05", "BRH 204", "Lopez", "MWF", "08:00"));
		scheduler.addCourse(new Course("CSC 130", "01", "RVR 1010", "Kim", "MW", "15:00"));
		scheduler.addCourse(new Course("CSC 20", "02", "RVR 1012", "Mamoun", "TR", "12:00"));
		scheduler.addCourse(new Course("ENGL 20", "04", "MRP 1002", "Davis", "TR", "15:00"));
		scheduler.addCourse(new Course("CSC 28", "01", "RVR 2004", "Nguyen", "MW", "13:30"));
		scheduler.addCourse(new Course("CSC 20", "01", "RVR 1010", "Phillips", "MW", "09:00"));
		scheduler.addCourse(new Course("PHYS 11A", "01", "SQU 120", "Brown", "MW", "11:00"));
		scheduler.addCourse(new Course("CSC 35", "01", "SCL 1102", "Garcia", "TR", "09:00"));
		scheduler.addCourse(new Course("MATH 31", "02", "BRH 206", "Chen", "TR", "10:30"));
		scheduler.addCourse(new Course("CSC 60", "03", "RVR 3008", "Patel", "F", "10:00"));
		scheduler.addCourse(new Course("CSC 131", "02", "RVR 5029", "Kim", "TR", "16:30"));
		scheduler.addCourse(new Course("CSC 15", "06", "RVR 1002", "Gabriella", "MW", "12:00"));

		Scanner input = new Scanner(System.in);
		System.out.print("Your name: ");
		String student = input.hasNextLine() ? input.nextLine().trim() : "Student";

		while (true) {
			System.out.println("\n1. List  2. Sort by name & section  3. Sort by professor  4. Sort by time");
			System.out.println("5. Merge sort by name & section  6. Find a class (binary search) and enroll  0. Quit");
			System.out.print("Choice: ");
			if (!input.hasNextLine()) {
				break;
			}
			String choice = input.nextLine().trim();
			if (choice.equals("0")) {
				break;
			} else if (choice.equals("1")) {
				list(scheduler);
			} else if (choice.equals("2")) {
				scheduler.selectionSortByNameSection();
				list(scheduler);
			} else if (choice.equals("3")) {
				scheduler.selectionSortByProfessor();
				list(scheduler);
			} else if (choice.equals("4")) {
				scheduler.selectionSortByTime();
				list(scheduler);
			} else if (choice.equals("5")) {
				scheduler.mergeSortByNameSection();
				list(scheduler);
			} else if (choice.equals("6")) {
				System.out.print("Class name (e.g. CSC 20): ");
				String name = input.hasNextLine() ? input.nextLine() : "";
				System.out.print("Section (e.g. 01): ");
				String section = input.hasNextLine() ? input.nextLine().trim() : "";
				Course c = scheduler.binarySearch(name, section);
				System.out.println("(binary search took " + scheduler.getLastComparisons() + " comparisons for "
						+ scheduler.getCourses().size() + " classes)");
				if (c == null) {
					System.out.println("No such class.");
				} else if (c.addStudent(student)) {
					System.out.println("Enrolled " + student + " in " + c);
				} else {
					System.out.println("You are already in " + c.getName() + " sec " + c.getSection() + ".");
				}
			}
		}
		input.close();
	}

	private static void list(ClassScheduler scheduler) {
		for (Course c : scheduler.getCourses()) {
			System.out.println("  " + c);
		}
	}
}
