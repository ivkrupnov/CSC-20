/*
 * Lab09 - sum and max of an array using recursion (no loops).
 * Each public method is a wrapper that starts a private recursive helper at index 0.
 * Sum: base case index == length returns 0. Max: base case is the last element.
 * Both are O(n) time and use O(n) stack. Note: recurseMax on an EMPTY array never stops (StackOverflowError).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Recursive Array Sum and Maximum - Lab09"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab09
 */

package Main;

public class Lab09{
	public static void main(String[] args){
		// My tests (DO NOT MODIFY!)
		int[] a = {3,2,6,4,15,7,9,8,6};
		p(recurseSum(a));				// Sum should be 60
		p(recurseMax(a));				// Max should be 15
		// End of tests!
	}

	// Recursive methods below here...
	// Wrapper: hides the index parameter.
	public static int recurseSum(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method

		return recurseSum(a, 0);                                     // start at index 0 (overloading: same name)
	}

	// Helper: sum of a[index] to the end.
	private static int recurseSum(int[] a, int index) {

		if (index == a.length) {                                     // base case: past the end
			return 0;
		}

		return a[index] + recurseSum(a, index + 1);                  // this element + sum of the rest
	}

	// WRAPPER for max.
	public static int recurseMax(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method

		return recurseMax(a, 0);
	}

	// Helper: largest value from a[index] to the end.
	private static int recurseMax(int[] a, int index) {
		if (index == a.length -1) {                                  // base case: one element left
			return a[index];
		}

		int max = recurseMax(a, index + 1);                          // max of the rest

		if(a[index] > max) {
			return a[index];
		}

		return max;
	}

	// End recursive methods

	/* Method to make printing text easy */
	public static <E> void p(E item){
		System.out.println(item);
	}
}