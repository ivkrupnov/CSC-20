/*
 * Exercise5 - CSE 142 Lab 7 (read numbers, print them forwards and backwards) plus the Building Java
 * Programs chapter 7 array exercises: minGap, percentEven, copyRange, equals, append, swapAll and
 * longestSortedSequence. Type how many numbers, then the numbers.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Lab1.Exercise5
 */
/*
CSE 142 Lab 7

This program prompts the user to enter several numbers,
stores the numbers into an array,
then prints the numbers in forwards and backwards order.

Expected example output:

How many numbers will you enter? 4
Type a number: 12
Type a number: 8
Type a number: -2
Type a number: 39

Your numbers in forward order:
12
8
-2
39

Your numbers in backward order:
39
-2
8
12
*/
package Lab1;
import java.util.Scanner;
import java.util.*;

public class Exercise5 {
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		System.out.print("How many numbers will you enter? ");
		int count = console.nextInt();
		
		int[] numbers = new int[count];
		
		int[] a1 = {10, 20, 30, 40, 50, 60};
		int[] a2 = {91, 92, 93, 94, 95, 96};
		int[] a3 = {10, 20, 30, 40, 50, 60};
		
		
		
		
		for (int i = 0; i < count; i++) {
			// your code goes here; store the numbers
			
			System.out.print("Type a number: ");
			numbers[i] = console.nextInt();
			
			
		}
		
		int gap = Exercise5.minGap(numbers);
		double percent = Exercise5.percentEven(numbers);
		//int[] copyArrays = Exercise5.copyRange(a1, a2, 0, 2, 3);
		boolean equals = Exercise5.equals(a1, a3);
		int[] sumArrays = Exercise5.append(a1, a2);
		Exercise5.swapAll(a1, a2);
		
		System.out.println(gap);
		System.out.println(percent);
		//System.out.println(Arrays.toString(copyArrays));
		System.out.println(equals);
		System.out.println(Arrays.toString(sumArrays));
		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));
		
		
		
		System.out.println();
		System.out.println("Your numbers in forward order:");
		
		for (int i = 0; i < numbers.length; i++) {
			// your code goes here; print the numbers in forward order
			
			System.out.println(numbers[i]);              // one per line, like the expected output
		}

		System.out.println();
		System.out.println("Your numbers in backward order:");
		
		// your code goes here; print the numbers in backward order
		
		for(int i = numbers.length - 1; i >=0; i--) {   // last index down to 0
			System.out.println(numbers[i]);
		}

		System.out.println("Longest sorted run: " + Exercise5.longestSortedSequence(numbers));
		
	}
	
	// Smallest gap between neighbours; 0 if there are fewer than 2 values. O(n).
	public static int minGap(int[] array) {
		if (array.length < 2) {
			return 0;                                   // no neighbours to compare
		}
		int minGap = array[1] - array[0];
		int gap = 0;
		
		for(int i = 1; i < array.length - 1; i++) {
			gap = array[i + 1] - array[i];
			if (gap < minGap) {
				minGap = gap;
			}
		}
		
		return minGap;
	}
	
	
	// Percent of the values that are even; 0.0 for an empty array.
	public static double percentEven(int[] array) {
		int evenCount = 0;
		
		if(array == null || array.length == 0) {
			return 0.0;
		}
		
		
		
		for(int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				evenCount++;
			}
			
		}
		
		if (evenCount == 0) {
			return 0.0;
		}
		
		double evenPercent = 100.0 * evenCount / array.length;   // 100.0: decimal division (1 of 3 -> 33.33)
		return evenPercent;
		
	}
	
	// Copies 'length' values from array1 (from index1) into array2 (from index2), via a temporary array.
	public static int[] copyRange(int[] array1, int[] array2, int index1, int index2, int length) {
		int[] tempArray = new int[length];
		int k = 0;
		
		for(int i = index1; i < index1 + length; i++) {
			tempArray[k] = array1[i];
			k++;
		}
		
		k = 0;
		
		for(int i = index2; i < index2 + length; i++) {
			array2[i] = tempArray[k];
			k++;
		}
		
		return array2;
	}
	
	// True only if both arrays have the same length and the same values in the same order.
	// (It used to return true as soon as ONE position matched.)
	public static boolean equals(int[] array1, int[] array2) {
		if(array1.length != array2.length) {
			return false;
		}

		for(int i = 0; i < array1.length; i++) {
			if (array1[i] != array2[i]) {
				return false;                           // first difference: not equal
			}
		}

		return true;
	}
	
	// New array: all of array1 followed by all of array2.
	public static int[] append(int[] array1, int[] array2) {
		int[] sumArray = new int[array1.length + array2.length];
		int k = 0;
		
		for(int i = 0; i < array1.length; i++) {
			sumArray[k] = array1[i];
			k++;
		}
		
		for(int i = 0; i < array2.length; i++) {
			sumArray[k] = array2[i];
			k++;
		}
		
		return sumArray;
	}
	
	// Swaps the contents of two same-length arrays, element by element.
	public static void swapAll(int[] array1, int[] array2) {
		
		
		for (int i = 0; i < array1.length; i++) {
			int tempArray1 = array1[i];
			array1[i] = array2[i];
			array2[i] = tempArray1;
		}
		
		System.out.println(Arrays.toString(array1));
		System.out.println(Arrays.toString(array2));
	}
	
	// Length of the longest run of values that never go down; 0 for an empty array. O(n).
	public static int longestSortedSequence(int[] array) {
		if (array.length == 0) {
			return 0;
		}
		int sortLength = 1;                             // length of the current run
		int longest = 1;

		for(int i = 1; i < array.length; i++) {
			if (array[i] >= array[i - 1]) {
				sortLength++;                           // still sorted: the run grows
			} else {
				sortLength = 1;                         // went down: start a new run
			}
			if (sortLength > longest) {
				longest = sortLength;
			}
		}
		return longest;
	}
	

}
