/*
 * ============================================================================
 *  Lab09.java  (package Main)  -  Recursive array SUM and MAX
 * ============================================================================
 *  WHAT IT DOES
 *    Computes the sum and the maximum of {3,2,6,4,15,7,9,8,6} WITHOUT loops,
 *    using recursion. Each public "wrapper" method hides the extra index
 *    parameter and calls a private recursive "helper" that starts at index 0.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab09 - Recursive Array Sum and Maximum".
 *    2. Open src/Main/Lab09.java and click "Run" above main().
 *    Expected output:
 *        60
 *        15
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Lab09 - Recursive Array Sum and Maximum/src"
 *    javac Main/Lab09.java
 *    java Main.Lab09
 *
 *  RECURSION CHECKLIST
 *    1) BASE CASE that stops   : sum -> index == length (return 0)
 *                                max -> index == last index (return a[index])
 *    2) PROGRESS toward it     : every call uses index + 1
 *    3) COMBINE the results    : sum -> a[index] + rest
 *                                max -> bigger of a[index] and max of the rest
 *
 *  BIG-O : both O(n) time (one call per element) and O(n) stack space
 *          (n frames are on the program call stack at the deepest point).
 *
 *  TRACE recurseSum on a short array {3,2,6}
 *    sum(0) = 3 + sum(1)
 *    sum(1) = 2 + sum(2)
 *    sum(2) = 6 + sum(3)
 *    sum(3) = 0            <- base case (index == length)
 *    unwinding: 6+0=6, 2+6=8, 3+8=11
 *
 *  TRACE recurseMax on {3,2,6}
 *    max(2) = a[2] = 6     <- base case (last index)
 *    max(1): max=6, a[1]=2 is not > 6 -> 6
 *    max(0): max=6, a[0]=3 is not > 6 -> 6
 *
 *  EDGE CASE: for an EMPTY array, recurseMax's base case is index == -1, which
 *    never matches (index starts at 0 and only grows), so it recurses forever
 *    and throws StackOverflowError.
 *    A fix would be: if (a.length == 0) return Integer.MIN_VALUE; in the wrapper.
 *    recurseSum on an empty array is fine: returns 0 immediately.
 * ============================================================================
 */
package Main;                                             // file lives in src/Main

public class Lab09{
	public static void main(String[] args){               // entry point
		// My tests (DO NOT MODIFY!)
		int[] a = {3,2,6,4,15,7,9,8,6};                   // test data (9 elements)
		p(recurseSum(a));				// Sum should be 60
		p(recurseMax(a));				// Max should be 15
		// End of tests!
	}

	// Recursive methods below here...
	// WRAPPER: public, simple signature. Starts the recursion at index 0.
	public static int recurseSum(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method

		return recurseSum(a, 0);                          // OVERLOADING: same name, different parameters
	}

	// HELPER: returns the sum of a[index] .. a[a.length - 1].
	private static int recurseSum(int[] a, int index) {

		if (index == a.length) {                          // BASE CASE: past the last element
			return 0;                                     // sum of nothing is 0
		}

		return a[index] + recurseSum(a, index + 1);       // this element + sum of the rest (recursive call)
	}

	// WRAPPER for max.
	public static int recurseMax(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method

		return recurseMax(a, 0);                          // start at the first index
	}

	// HELPER: returns the largest value in a[index] .. a[a.length - 1].
	private static int recurseMax(int[] a, int index) {
		if (index == a.length -1) {                       // BASE CASE: only one element left
			return a[index];                              // it is the max of itself
		}

		int max = recurseMax(a, index + 1);               // largest value in the REST of the array

		if(a[index] > max) {                              // is the current element bigger?
			return a[index];                              // yes -> it wins
		}

		return max;                                       // no -> the max of the rest wins
	}

	// End recursive methods

	/* Method to make printing text easy */
	public static <E> void p(E item){
		System.out.println(item);
	}
}