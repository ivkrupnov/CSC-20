/*
 * ClassScheduler - Lab Practice 9: the Lab 2 scheduler with searching and sorting.
 * Three selection sorts (by class name and section, by professor, by time), a merge sort by
 * class name and section (the "extra mile"), and a binary search by class name and section.
 * No main() here: run Lab09.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab09 - Searching and Sorting the Class Scheduler"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main19.Lab09
 */
package Main19;

import java.util.ArrayList;

public class ClassScheduler {
	private ArrayList<Course> courses = new ArrayList<>();
	private boolean sortedByNameSection = false;     // binary search needs this order
	private int lastComparisons = 0;                 // how many steps the last binary search took

	public void addCourse(Course c) {
		courses.add(c);
		sortedByNameSection = false;                 // a new course may break the order
	}

	public ArrayList<Course> getCourses() {
		return courses;
	}

	public int getLastComparisons() {
		return lastComparisons;
	}

	// ---------- Selection sorts: O(n^2). Find the smallest of the unsorted part, swap it to the front. ----------

	public void selectionSortByNameSection() {
		for (int i = 0; i < courses.size() - 1; i++) {
			int min = i;
			for (int j = i + 1; j < courses.size(); j++) {
				if (courses.get(j).compareNameSection(courses.get(min)) < 0) {
					min = j;
				}
			}
			swap(i, min);
		}
		sortedByNameSection = true;
	}

	public void selectionSortByProfessor() {
		for (int i = 0; i < courses.size() - 1; i++) {
			int min = i;
			for (int j = i + 1; j < courses.size(); j++) {
				int result = courses.get(j).getProfessor().compareToIgnoreCase(courses.get(min).getProfessor());
				if (result == 0) {
					result = courses.get(j).compareNameSection(courses.get(min));   // same professor: by class
				}
				if (result < 0) {
					min = j;
				}
			}
			swap(i, min);
		}
		sortedByNameSection = false;
	}

	public void selectionSortByTime() {
		for (int i = 0; i < courses.size() - 1; i++) {
			int min = i;
			for (int j = i + 1; j < courses.size(); j++) {
				int result = courses.get(j).getStartTime().compareTo(courses.get(min).getStartTime());
				if (result == 0) {
					result = courses.get(j).getDays().compareTo(courses.get(min).getDays());   // same time: by days
				}
				if (result < 0) {
					min = j;
				}
			}
			swap(i, min);
		}
		sortedByNameSection = false;
	}

	private void swap(int i, int j) {
		Course temp = courses.get(i);
		courses.set(i, courses.get(j));
		courses.set(j, temp);
	}

	// ---------- Extra mile: merge sort by name and section, O(n log n). ----------

	public void mergeSortByNameSection() {
		courses = mergeSort(courses);
		sortedByNameSection = true;
	}

	// Split in half, sort each half (recursively), then merge the two sorted halves.
	private ArrayList<Course> mergeSort(ArrayList<Course> list) {
		if (list.size() <= 1) {
			return list;                                 // 0 or 1 items are already sorted
		}
		int mid = list.size() / 2;
		ArrayList<Course> left = mergeSort(new ArrayList<>(list.subList(0, mid)));
		ArrayList<Course> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())));

		ArrayList<Course> merged = new ArrayList<>();
		int i = 0, j = 0;
		while (i < left.size() && j < right.size()) {    // take the smaller front item each time
			if (left.get(i).compareNameSection(right.get(j)) <= 0) {
				merged.add(left.get(i++));
			} else {
				merged.add(right.get(j++));
			}
		}
		while (i < left.size()) merged.add(left.get(i++));   // whatever is left over
		while (j < right.size()) merged.add(right.get(j++));
		return merged;
	}

	// ---------- Binary search by name and section: O(log n). ----------

	// The course with this name and section, or null. Sorts by name and section first if needed,
	// because binary search only works on sorted data.
	public Course binarySearch(String name, String section) {
		if (!sortedByNameSection) {
			selectionSortByNameSection();
		}
		lastComparisons = 0;
		int low = 0;
		int high = courses.size() - 1;
		while (low <= high) {
			int mid = (low + high) / 2;                  // look in the middle of what's left
			lastComparisons++;
			int result = courses.get(mid).compareNameSection(name, section);
			if (result == 0) {
				return courses.get(mid);
			} else if (result < 0) {
				low = mid + 1;                           // the middle is too small: search the right half
			} else {
				high = mid - 1;                          // too big: search the left half
			}
		}
		return null;
	}
}
