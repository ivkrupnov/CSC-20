/*
 * TriangleCount - Building Java Programs arrays lab: max, printForward, printBackward, minGap
 * and percentEven on int arrays (started from the triangle-number debugging exercise).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main2.TriangleCount
 */
// Building Java Programs labs: arrays
// This program is to be used as part of a debugging exercise.
//
// The program counts the occurrences of the last two digits of the
// "triangle numbers".  The nth triangle number is equal to the sum of
// the first n integers (1 + 2 + 3 + ... + n) and also equals n * (n + 1) / 2.
//
// The program looks at the last two digits of the first ten thousand triangle
// numbers and counts how many triangle numbers end with the digits 00, 01, 02,
// ..., 10, 11, ..., 98, and 99, then prints out the counts of each.
package Main2;

public class TriangleCount {
	public static void main(String[] args) {
		int[] array = {1, 3, 6, 2, 12};
		
		//int min = TriangleCount.minGap(array);
		double proc = TriangleCount.percentEven(array);
		//int max = TriangleCount.max(array); 
		//TriangleCount.printForward(array);
		//TriangleCount.printBackward(array);
		System.out.println(proc);
		
	}
	// Largest value in the array. O(n).
	public static int max(int[] data) {
	    int max = data[0];                      // start with the first value
	    for (int i = 1; i < data.length; i++) {
	        if (data[i] > max) {
	            max = data[i];
	        }
	    }
	    return max;
	}
	
	// One value per line, first to last.
	public static void printForward(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
	}
	
	// One value per line, last to first.
	public static void printBackward(int[] array) {
		for (int i = array.length - 1; i >= 0; i--) {
			System.out.println(array[i]);
		}
	}
	
	// Smallest gap between neighbours (array[i+1] - array[i]); 0 if fewer than 2 values. O(n).
	public static int minGap(int[] array) {
		if (array.length < 2) {
			return 0;
		}
		
		int minGap = array[1] - array[0];            // first gap
		
		for (int i = 1; i < array.length - 1; i++) {
			int gap = array[i + 1] - array[i]; 
			if (gap < minGap) {
				minGap = gap;
			}
		}
		return minGap;
	}
	
	// Percent of the values that are even, e.g. 60.0 for {1, 3, 6, 2, 12}; 0.0 for an empty array.
	public static double percentEven(int[] array) {
		if (array.length == 0) {
			return 0.0;                              // avoid dividing by zero
		}
		int evenCount = 0;
		
		
		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {                 // remainder 0 = even
				evenCount++;
			}
		}
		
		return 100.0 * evenCount / array.length;   // 100.0 makes it decimal division (1 of 3 -> 33.33, not 33)
	}
}