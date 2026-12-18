/*
 * RecursionPractice - Lab Practice 8: Building Java Programs chapter 12 / CodeStepByStep recursion
 * problems, each solved with recursion (no loops): starString, writeNums, writeSequence, doubleDigits,
 * writeBinary, sumTo, repeat, isReverse, countToBy and multiplyEvens. main() prints each one's result.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab08 - Recursion and Big-O"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main18.RecursionPractice
 */
package Main18;

public class RecursionPractice {
	public static void main(String[] args) {
		System.out.println("starString(3): " + starString(3));             // ******** (2^3 stars)
		System.out.print("writeNums(5): ");
		writeNums(5);                                                       // 1, 2, 3, 4, 5
		System.out.println();
		System.out.print("writeSequence(6): ");
		writeSequence(6);                                                   // 3 2 1 1 2 3
		System.out.println();
		System.out.println("doubleDigits(-348): " + doubleDigits(-348));   // -334488
		System.out.print("writeBinary(44): ");
		writeBinary(44);                                                    // 101100
		System.out.println();
		System.out.println("sumTo(4): " + sumTo(4));                       // 1 + 1/2 + 1/3 + 1/4 = 2.083...
		System.out.println("repeat(\"hi\", 3): " + repeat("hi", 3));      // hihihi
		System.out.println("isReverse(\"Java\", \"AVAJ\"): " + isReverse("Java", "AVAJ"));   // true
		System.out.print("countToBy(25, 4): ");
		countToBy(25, 4);                                                   // 1, 5, 9, 13, 17, 21, 25
		System.out.println();
		System.out.println("multiplyEvens(4): " + multiplyEvens(4));       // 2*4*6*8 = 384
	}

	// 2^n stars. Each call doubles the result of the call below it.
	public static String starString(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("n must be >= 0");
		}
		if (n == 0) {
			return "*";                                  // base case: 2^0 = 1 star
		}
		return starString(n - 1) + starString(n - 1);
	}

	// Prints 1, 2, ..., n. Print everything before n first, then n.
	public static void writeNums(int n) {
		if (n < 1) {
			throw new IllegalArgumentException("n must be >= 1");
		}
		if (n == 1) {
			System.out.print(1);
		} else {
			writeNums(n - 1);                            // 1 .. n-1 first
			System.out.print(", " + n);
		}
	}

	// Symmetric sequence that counts down to 1 then back up: 5 -> 3 2 1 2 3, 6 -> 3 2 1 1 2 3.
	public static void writeSequence(int n) {
		if (n < 1) {
			throw new IllegalArgumentException("n must be >= 1");
		}
		int outer = (n + 1) / 2;                         // the number on both ends
		if (n == 1) {
			System.out.print(1);
		} else if (n == 2) {
			System.out.print("1 1");
		} else {
			System.out.print(outer + " ");
			writeSequence(n - 2);                        // the middle is the same problem, 2 shorter
			System.out.print(" " + outer);
		}
	}

	// Every digit twice: 348 -> 334488, -12 -> -1122.
	public static int doubleDigits(int n) {
		if (n < 0) {
			return -doubleDigits(-n);
		}
		if (n < 10) {
			return n * 11;                               // one digit d -> dd
		}
		return doubleDigits(n / 10) * 100 + doubleDigits(n % 10);   // the rest, then the last digit
	}

	// Prints n in base 2: the higher bits come from n / 2, the last bit is n % 2.
	public static void writeBinary(int n) {
		if (n < 0) {
			System.out.print("-");
			writeBinary(-n);
		} else if (n < 2) {
			System.out.print(n);
		} else {
			writeBinary(n / 2);
			System.out.print(n % 2);
		}
	}

	// 1 + 1/2 + 1/3 + ... + 1/n (0 when n is 0).
	public static double sumTo(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("n must be >= 0");
		}
		if (n == 0) {
			return 0.0;
		}
		return sumTo(n - 1) + 1.0 / n;
	}

	// s repeated n times.
	public static String repeat(String s, int n) {
		if (n < 0) {
			throw new IllegalArgumentException("n must be >= 0");
		}
		if (n == 0) {
			return "";
		}
		return s + repeat(s, n - 1);
	}

	// True if b is a backwards a, ignoring case: compare a's first char with b's last char, then recurse inward.
	public static boolean isReverse(String a, String b) {
		if (a.length() != b.length()) {
			return false;
		}
		if (a.length() == 0) {
			return true;
		}
		char first = Character.toLowerCase(a.charAt(0));
		char last = Character.toLowerCase(b.charAt(b.length() - 1));
		return first == last && isReverse(a.substring(1), b.substring(0, b.length() - 1));
	}

	// Prints numbers from n down by m until it reaches 1..m, in increasing order: (25, 4) -> 1, 5, ..., 25.
	public static void countToBy(int n, int m) {
		if (n < 1 || m < 1) {
			throw new IllegalArgumentException("n and m must be >= 1");
		}
		if (n <= m) {
			System.out.print(n);                         // the smallest number in the list
		} else {
			countToBy(n - m, m);
			System.out.print(", " + n);
		}
	}

	// Product of the first n even numbers: 2 * 4 * ... * 2n.
	public static int multiplyEvens(int n) {
		if (n < 1) {
			throw new IllegalArgumentException("n must be >= 1");
		}
		if (n == 1) {
			return 2;
		}
		return multiplyEvens(n - 1) * (2 * n);
	}
}
