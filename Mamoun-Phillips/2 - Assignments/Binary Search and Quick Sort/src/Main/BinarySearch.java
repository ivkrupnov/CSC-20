/*
 * BinarySearch - binary search on a sorted int array (loop version).
 * Each step checks the middle and throws away the half that can't hold the value: O(log n).
 * Returns the index of the value, or -1 if it is not there.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Binary Search and Quick Sort"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.BinarySearch
 */

package Main;

//Binary Search only works on sorted arrays

public class BinarySearch {
	public static void main(String[] args) {

		int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
		System.out.println(binarySearch(a, 0));                      // 0
		System.out.println(binarySearch(a, 3));                      // 3
		System.out.println(binarySearch(a, 10));                     // -1: not in the array

	}

	// Inputs: sorted array a, value to find.  Returns: index of value, or -1.
	public static int binarySearch(int[] a, int value){


		if(a == null || a.length == 0) {                             // empty or missing array
			return -1;
		}


		int min = 0;                                                 // low end of the range
		int max = a.length -1;                                       // high end of the range

		while(min <= max) {
			int midpoint = min + (max - min) / 2;                       // middle index (avoids int overflow)

			if (a[midpoint] == value) {
				return midpoint;
			}

			else if (a[midpoint] > value) {                             // too big: search the left half
				max = midpoint - 1;
			}

			else {                                                      // too small: search the right half
				min = midpoint + 1;
			}
		}



		return -1;                                                 // not found
	}
}
