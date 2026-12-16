/*
 * =====================================================================================
 *  Lab07.java  -  Linear Search, Selection Sort, Binary Search on an int array
 * =====================================================================================
 *  HOW TO RUN IN VS CODE
 *    File > Open Folder... -> "Lab07 - Linear Search, Selection Sort, and Binary Search"
 *    (VS Code reads the Eclipse .project/.classpath, or uses src/ as the source folder).
 *    Open src/Main/Lab07.java and click "Run" above main().
 *  TERMINAL (from the Lab07 folder):
 *    javac -d bin src/Main/Lab07.java   then   java -cp bin Main.Lab07
 *    ("Main" is the PACKAGE name, so the full class name is Main.Lab07)
 *  EXPECTED OUTPUT:  false  true  -1  2
 *
 *  DATA STRUCTURE: int[] - fixed-size array with O(1) access by index.
 *
 *  ALGORITHMS + BIG-O
 *    linearSearch   check each element left to right ........ O(n) worst, O(1) best
 *                   works on UNSORTED data
 *    selectionSort  each pass finds the smallest remaining value and swaps it into
 *                   position i ....................................... O(n^2) always
 *    binarySearch   look at the middle, throw away half each time .. O(log n)
 *                   REQUIRES SORTED data (that is why selectionSort runs first)
 *
 *  TRACES (exam style)
 *    linearSearch([8, 3, 5], 5): i=0 8!=5, i=1 3!=5, i=2 5==5 -> true
 *    linearSearch on an EMPTY array: loop runs 0 times -> false (the "not found" result)
 *    selectionSort {9,1,8,2,7,3,6,4,5}:
 *      pass i=0: smallest is 1 (index 1) -> swap with index 0 -> {1,9,8,2,7,3,6,4,5}
 *      pass i=1: smallest of the rest is 2 (index 3) -> swap -> {1,2,8,9,7,3,6,4,5}
 *      ... after 9 passes -> {1,2,3,4,5,6,7,8,9}
 *    binarySearch({1..9}, 3): min=0,max=8 mid=4 (5>3) max=3 | mid=1 (2<3) min=2 | mid=2 (3) -> 2
 *    binarySearch([2,4,7,9,12], 9): min=0,max=4 mid=2 (7<9) min=3 | mid=3 (9==9) -> 3
 * =====================================================================================
 */
package Main;                                                      // this class lives in package "Main" (folder src/Main)

public class Lab07{
	public static void main(String[] args){
		// Do NOT modify this method! This portion is provided just so you can see how I will grade the assignment.
		int[] a = {9,1,8,2,7,3,6,4,5};                             // unsorted test data
		System.out.println(linearSearch(a, 0));		// This should return false
		System.out.println(linearSearch(a, 3));		// This should return true
		selectionSort(a);							// This should sort the array

		System.out.println(binarySearch(a, 0));		// This should return -1
		System.out.println(binarySearch(a, 3));		// This should return 2 (the index of value 3 once array is sorted)
		// END OF TEST DATA
	}

	////////////// DO ALL OF YOUR CODING BELOW THIS LINE! //////////////////////////////////

	// LINEAR SEARCH. Inputs: array a, value to find.  Returns: true if found, false if not.
	// Time: O(n) worst case (value is last or missing).
	public static boolean linearSearch(int[] a, int value){


		if (a == null) {                                           // edge case: no array at all
			return false;
		}

		for (int i = 0; i < a.length; i++) {                       // visit every index 0 .. length-1
			if (a[i] == value) {                                   // is this the value?
				return true;                                       // found -> stop immediately
			}
		}

		return false;                                              // looked at everything, not found
	}

	// SELECTION SORT (ascending, in place - changes the array passed in).
	// Time: O(n^2) - the inner loop runs (n-1) + (n-2) + ... + 1 times.
	public static void selectionSort(int[] a){


		int min;                                                   // index of the smallest value found so far

		for(int i = 0; i < a.length; i++) {                        // i = position we are filling next
			min = i;                                               // assume a[i] is the smallest for now

			for(int s = i + 1; s < a.length; s++) {                // scan the unsorted part to the right of i
				if(a[s] < a[min]) {                                // found something smaller?
					min = s;                                       // remember its index
				}
			}

			int temp = a[min];                                     // SWAP a[min] and a[i] using a temporary variable
			a[min] = a[i];
			a[i] = temp;                                           // now a[0..i] is sorted
		}


	}

	// BINARY SEARCH on a SORTED array. Returns the index of value, or -1 if not found.
	// Time: O(log n) - the search range is cut in half every loop.
	public static int binarySearch(int[] a, int value){


		if(a == null || a.length == 0) {                           // edge case: nothing to search
			return -1;
		}


		int min = 0;                                               // lowest index still possible
		int max = a.length -1;                                     // highest index still possible

		while(min <= max) {                                        // while the range is not empty
			int midpoint = min + (max - min) / 2;                  // middle index (written this way to avoid int overflow)

			if (a[midpoint] == value) {                            // hit
				return midpoint;
			}

			else if (a[midpoint] > value) {                        // middle is too big -> value must be on the LEFT
				max = midpoint - 1;
			}

			else {                                                 // middle is too small -> value must be on the RIGHT
				min = midpoint + 1;
			}
		}



		return -1;                                                 // range became empty -> not found
	}
}