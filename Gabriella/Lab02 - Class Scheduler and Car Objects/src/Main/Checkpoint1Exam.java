/*
 * Checkpoint1Exam - checkpoint practice: sumAll() adds up the EVEN values of an int array
 * (2 + 4 + 6 = 12 for {1, 2, 3, 4, 5, 6}).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Checkpoint1Exam
 */
package Main;

public class Checkpoint1Exam {
	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4, 5, 6};
		int evenSum = 0;

		int sum = Checkpoint1Exam.sumAll(a);      // static method: called on the class
		System.out.println(sum);                  // 12
	}

	private int[] numbers;

	public Checkpoint1Exam(int[] array) {
		this.numbers = array;
	}

	// Sum of the even values. O(n).
	public static int sumAll(int[] array) {
		int sumEven = 0;

		for(int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {              // remainder 0 = even
				sumEven += array[i];
			}
		}

		return sumEven;
	}
}
