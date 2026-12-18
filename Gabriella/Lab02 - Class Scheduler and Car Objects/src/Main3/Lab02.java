/*
 * Lab02 - checkpoint practice on int arrays: hasDifference (do two values differ by d?),
 * countPairs (how many pairs MULTIPLY to the target) and closestPair (smallest gap between any two values).
 * Same methods as Main11/CheckPoint.java.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main3.Lab02
 */
// Your name here: Ivan Krupnov

package Main3;


public class Lab02{
	public static void main(String[] args){
		int[] a = {3, 8, 12, 17, 21};
		int[] b = {2, 3, 4, 5, 6};
		int[] c = {18, 4, 27, 11, 15};
		System.out.println(Lab02.hasDifference(a, 9));     // true  (21 - 12)
		System.out.println(Lab02.hasDifference(a, 20));    // false
		System.out.println(Lab02.hasDifference(a, 18));    // true  (21 - 3)
		System.out.println(Lab02.hasDifference(a, 5));     // true  (8 - 3, 17 - 12)
		System.out.println(Lab02.hasDifference(a, 3));     // false

		System.out.println(Lab02.countPairs(b, 12));       // 2  (2*6, 3*4)
		System.out.println(Lab02.countPairs(b, 6));        // 1  (2*3)
		System.out.println(Lab02.countPairs(b, 20));       // 1  (4*5)
		System.out.println(Lab02.countPairs(b, 0));        // 0
		System.out.println(Lab02.countPairs(b, 46));       // 0
		System.out.println(Lab02.countPairs(b, 100));      // 0

		System.out.println(Lab02.closestPair(c));          // 3  (18 and 15)
	}

	// True if some pair of values is exactly 'difference' apart. Checks every pair: O(n^2).
	public static boolean hasDifference(int[] a, int difference) {

		for(int i = 0; i < a.length - 1; i++) {
			for(int k = i + 1; k < a.length; k++) {         // every value after a[i]
				int diff = Math.abs(a[i]-a[k]);

				if (diff == difference) {

					return true;                             // found one: stop
				}
			}
		}

		return false;
	}

	// How many pairs multiply to 'target'. O(n^2).
	public static int countPairs(int[] b, int target) {
		int count = 0;

		for(int i = 0; i < b.length -1; i++) {
			for(int k = i + 1; k < b.length; k ++) {
				int multiple = b[i] * b[k];

				if(multiple == target) {
					count++;
				}
			}
		}
		return count;
	}

	// Smallest gap between any two values; 0 if there are fewer than 2. O(n^2).
	public static int closestPair(int[] c) {
		if (c.length < 2) {
			return 0;
		}

		int minDiff = Math.abs(c[0] - c[1]);                  // abs: a gap is never negative


		for(int i = 0; i < c.length -1; i++) {
			for(int k = i + 1; k < c.length; k ++) {
				int diff = Math.abs(c[i]-c[k]);

				if(diff < minDiff ) {
					minDiff = diff;
				}
			}


		}
		return minDiff;
	}
}
