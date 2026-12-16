/*
 * =====================================================================================
 *  BinarySearch.java  -  iterative binary search on a sorted int array
 * =====================================================================================
 *  HOW TO RUN IN VS CODE
 *    Open the "Binary Search and Quick Sort" folder, open src/Main/BinarySearch.java,
 *    click "Run" above main().
 *  TERMINAL:  javac -d bin src/Main/*.java   then   java -cp bin Main.BinarySearch
 *  OUTPUT:  0  3  -1
 *
 *  WHY SORTED? Binary search decides "go left or go right" by comparing with the middle.
 *  That only works if everything left of the middle is smaller and everything right is larger.
 *  Time: O(log n) - each loop halves the range (10 items -> at most 4 checks).
 *
 *  TRACE search 3 in {0..9}:  min=0 max=9 mid=4 (4>3) max=3 | mid=1 (1<3) min=2
 *                             | mid=2 (2<3) min=3 | mid=3 (3==3) -> return 3
 *  TRACE search 10: mid=4 -> min=5, mid=7 -> min=8, mid=8 -> min=9, mid=9 -> min=10 > max -> -1
 * =====================================================================================
 */
package Main;                                                      // package = folder src/Main

//Binary Search only works on sorted arrays

public class BinarySearch {
	public static void main(String[] args) {

		int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};                  // already sorted
		System.out.println(binarySearch(a, 0));                    // 0 (first element)
		System.out.println(binarySearch(a, 3));                    // 3
		System.out.println(binarySearch(a, 10));                   // -1 (not in the array)

	}

	// Inputs: sorted array a, value to find.  Returns: index of value, or -1.
	public static int binarySearch(int[] a, int value){


		if(a == null || a.length == 0) {                           // edge case: empty or missing array
			return -1;
		}


		int min = 0;                                               // low end of the search range
		int max = a.length -1;                                     // high end of the search range

		while(min <= max) {                                        // range still has at least one element
			int midpoint = min + (max - min) / 2;                  // middle index (avoids overflow of min+max)

			if (a[midpoint] == value) {                            // found it
				return midpoint;
			}

			else if (a[midpoint] > value) {                        // middle too big -> search the left half
				max = midpoint - 1;
			}

			else {                                                 // middle too small -> search the right half
				min = midpoint + 1;
			}
		}



		return -1;                                                 // not found
	}
}
