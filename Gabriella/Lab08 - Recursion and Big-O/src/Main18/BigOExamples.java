/*
 * BigOExamples - Lab Practice 8: one small method for each common Big-O class, each counting the basic
 * steps it takes. main() prints the step counts for n = 10, 100 and 1000, so you can see how fast each
 * one grows: O(1) stays the same, O(log n) barely grows, O(n) grows 10x, O(n^2) grows 100x.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab08 - Recursion and Big-O"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main18.BigOExamples
 */
package Main18;

public class BigOExamples {
	public static void main(String[] args) {
		System.out.printf("%-6s %8s %10s %8s %12s %10s %12s%n", "n", "O(1)", "O(log n)", "O(n)", "O(n log n)", "O(n^2)", "O(2^n)");
		for (int n : new int[] {10, 100, 1000}) {
			String exponential = n <= 20 ? "" + exponential(n) : "too many";   // 2^100 steps would never finish
			System.out.printf("%-6d %8d %10d %8d %12d %10d %12s%n",
					n, constant(n), logarithmic(n), linear(n), linearithmic(n), quadratic(n), exponential);
		}
	}

	// O(1): the same work no matter how big n is (e.g. reading array[0]).
	public static long constant(int n) {
		return 1;
	}

	// O(log n): n is cut in half each step (like binary search).
	public static long logarithmic(int n) {
		long steps = 0;
		for (int i = n; i > 1; i /= 2) {
			steps++;
		}
		return Math.max(steps, 1);
	}

	// O(n): one step per element (like linear search or summing an array).
	public static long linear(int n) {
		long steps = 0;
		for (int i = 0; i < n; i++) {
			steps++;
		}
		return steps;
	}

	// O(n log n): n elements, each touched about log n times (like merge sort).
	public static long linearithmic(int n) {
		long steps = 0;
		for (int i = 0; i < n; i++) {
			for (int j = n; j > 1; j /= 2) {
				steps++;
			}
		}
		return steps;
	}

	// O(n^2): a loop inside a loop over the same data (like selection sort or comparing every pair).
	public static long quadratic(int n) {
		long steps = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				steps++;
			}
		}
		return steps;
	}

	// O(2^n): each call makes two more calls (like starString or the naive Fibonacci).
	public static long exponential(int n) {
		if (n == 0) {
			return 1;
		}
		return exponential(n - 1) + exponential(n - 1);
	}
}
