/*
 * exercise14 - array exercises: equals, append, swapAll and longestSortedSequence
 * (Building Java Programs chapter 7).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main3.exercise14
 */
package Main3;
import java.util.*;

public class exercise14 {
	public static void main(String[] args) {
		int[] a1 = {10, 20, 30, 40, 50, 60};
		int[] a2 = {60, 50, 40, 30, 20, 10};
		int[] a3 = {20, 3, 50, 10, 68};
		int[] a4 = {0, 0, 1, 4, 6, 3, 2, 2, 3, 3, 4, 4, 0, 1, 2, 3, 4, 5, 6};
		
		int[] array = exercise14.append(a1, a2);
		int[] array2 = exercise14.append(a1, a3);
		
		boolean equal = exercise14.equals(a1, a2);
		boolean equal2 = exercise14.equals(a1, a3);
		
		System.out.println(equal);                    // false
		System.out.println(equal2);                   // false (different lengths)
		
		System.out.println(Arrays.toString(array));
		System.out.println(Arrays.toString(array2));
		
		exercise14.swapAll(a1, a2);                   // a1 and a2 trade contents
		
		int count = exercise14.longestSortedSequence(a4);
		System.out.println(count);                    // 7 (0 1 2 3 4 5 6 at the end)
		
	}
	
	// True only if both arrays have the same length and the same values in the same order.
	public static boolean equals(int[] array1, int[] array2) {
		if (array1.length != array2.length) {
			return false;
		}
		
		for(int i = 0; i < array1.length; i++) {
			if (array1[i] != array2[i]) {
				return false;                    // first difference: not equal
			}
		}
		
		return true;
	}
	
	// New array: all of array1 followed by all of array2.
	public static int[] append(int[] array1, int[] array2) {
		int[] array = new int[array1.length + array2.length];
		int k = 0;                                    // next free slot in the new array
		for(int i = 0; i < array1.length; i++) {
			array[k] = array1[i];
			k++;
		}
		
		for(int i = 0; i < array2.length; i++) {
			array[k] = array2[i];
			k++;
		}
		return array;
	}
	
	// Swaps the CONTENTS of two same-length arrays. (Swapping the variables, array1 = array2, only
	// changes the local copies of the references, so the caller's arrays would stay the same.)
	public static void swapAll(int[] array1, int[] array2) {
		for (int i = 0; i < array1.length; i++) {
			int temp = array1[i];                         // save one value
			array1[i] = array2[i];
			array2[i] = temp;
		}
		
		System.out.println(Arrays.toString(array1));
		System.out.println(Arrays.toString(array2));
	}
	
	// Length of the longest run of values that never go down, e.g. 7 for a4 above; 0 for an empty array.
	public static int longestSortedSequence(int[] array) {
		int sequenceCount = 1;                            // length of the current run
		int maxSequenceCount = array.length == 0 ? 0 : 1;  // a single value is a run of 1
		
		for (int i = 0; i < array.length - 1; i++) {
	        if (array[i + 1] >= array[i]) {              // still sorted: the run grows
	            sequenceCount++;
	        } else {
	            sequenceCount = 1;                        // went down: start a new run
	        }

	        if (sequenceCount > maxSequenceCount) {
	            maxSequenceCount = sequenceCount;
	        }
	    }
		return maxSequenceCount;
	}
 	
}
