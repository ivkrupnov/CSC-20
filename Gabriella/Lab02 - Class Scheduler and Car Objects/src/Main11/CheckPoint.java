/*
 * CheckPoint - checkpoint practice on int arrays (another version of Main3/Lab02.java):
 * hasDifference (do two values differ by d?), countPairs (how many pairs MULTIPLY to the target)
 * and closestPair (smallest gap between any two values).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main11.CheckPoint
 */
package Main11;

public class CheckPoint {
	public static void main(String[] args) {
		int[] a = {3, 8, 12, 17, 21};
		int[] b = {2, 3, 4, 5, 6};
		int[] c = {18, 4, 27, 11, 15};
		System.out.println(CheckPoint.hasDifference(a, 9));      // true  (21 - 12)
		System.out.println(CheckPoint.hasDifference(a, 20));     // false

		System.out.println(CheckPoint.countPairs(b, 12));        // 2  (2*6 and 3*4)

		System.out.println(CheckPoint.closestPair(c));           // 3  (18 and 15)

	}

	// True if some pair of values is exactly 'difference' apart. Checks every pair: O(n^2).
	public static boolean hasDifference(int[] a, int difference) {

		for(int i = 0; i < a.length -1; i++) {
			for(int k = i + 1; k < a.length; k++) {               // every value after a[i]
				int numDifference = Math.abs(a[i] - a[k]);

				if (numDifference == difference) {
					return true;                                   // found one: stop
				}
			}
		}

		return false;
	}

	// How many pairs multiply to 'target'. O(n^2).
	public static int countPairs(int[] b, int target) {
		int count = 0;

		for(int i = 0; i < b.length - 1; i++) {
			for(int k = i + 1; k < b.length; k++) {
				int multiple = b[i] * b[k];

				if (multiple == target) {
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
		int smallestDifference = Math.abs(c[0] - c[1]);            // abs: a gap is never negative

		for(int i = 0; i < c.length - 1; i++) {
			for (int k = i + 1; k < c.length; k++) {
				int numberDifference = Math.abs(c[i] - c[k]);

				if(numberDifference < smallestDifference) {
					smallestDifference = numberDifference;
				}
			}
		}
		return smallestDifference;
	}
}
