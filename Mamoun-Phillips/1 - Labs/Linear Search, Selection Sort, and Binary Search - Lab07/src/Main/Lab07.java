/*
 * Lab07 - Linear Search, Selection Sort and Binary Search on an int array
 * linearSearch checks every element (O(n)). selectionSort repeatedly swaps the smallest remaining
 * value into place (O(n^2)). binarySearch needs a sorted array and halves the range each step (O(log n)).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Linear Search, Selection Sort, and Binary Search - Lab07"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab07
 */

package Main;

public class Lab07{
	public static void main(String[] args){
		// Do NOT modify this method! This portion is provided just so you can see how I will grade the assignment.
		int[] a = {9,1,8,2,7,3,6,4,5};                               // unsorted test data
		System.out.println(linearSearch(a, 0));		// This should return false
		System.out.println(linearSearch(a, 3));		// This should return true
		selectionSort(a);							// This should sort the array

		System.out.println(binarySearch(a, 0));		// This should return -1
		System.out.println(binarySearch(a, 3));		// This should return 2 (the index of value 3 once array is sorted)
		// END OF TEST DATA
	}

	////////////// DO ALL OF YOUR CODING BELOW THIS LINE! //////////////////////////////////

	// Linear search: true if value is in the array. O(n).
	public static boolean linearSearch(int[] a, int value){


		if (a == null) {                                           // edge case: no array at all
			return false;
		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] == value) {
				return true;                                               // found: stop early
			}
		}

		return false;
	}

	// Selection sort, ascending, in place. O(n^2).
	public static void selectionSort(int[] a){


		int min;                                                     // index of the smallest value so far

		for(int i = 0; i < a.length; i++) {                        // i = position we are filling next
			min = i;                                                    // assume a[i] is the smallest

			for(int s = i + 1; s < a.length; s++) {                     // look through the unsorted part
				if(a[s] < a[min]) {
					min = s;
				}
			}

			int temp = a[min];                                          // swap a[min] and a[i]
			a[min] = a[i];
			a[i] = temp;                                                // now a[0..i] is sorted
		}


	}

	// Binary search on a SORTED array: index of value, or -1. O(log n).
	public static int binarySearch(int[] a, int value){


		if(a == null || a.length == 0) {                           // edge case: nothing to search
			return -1;
		}


		int min = 0;                                                 // lowest possible index
		int max = a.length -1;                                       // highest possible index

		while(min <= max) {                                        // while the range is not empty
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



		return -1;                                                   // range is empty: not found
	}
}

//Bubble Sort o(n^2) worst case time complexity
//Merge Sort o(n log n) worst case time complexity