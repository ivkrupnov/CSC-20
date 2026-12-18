/*
 * exercise13 - copyRange(): copies part of one array into another (Building Java Programs chapter 7).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main3.exercise13
 */
package Main3;
import java.util.*;

public class exercise13 {
	public static void main(String[] args) {
		int[] a1 = {10, 20, 30, 40, 50, 60};
		int[] a2 = {91, 92, 93, 94, 95, 96};
		int[] res = exercise13.copyRange(a1, a2, 0, 2, 3);   // a1[0..2] -> a2[2..4]
		System.out.println(Arrays.toString(res));            // [91, 92, 10, 20, 30, 96]
	}
	
	// Copies 'length' values from array1 (starting at index1) into array2 (starting at index2). O(length).
	public static int[] copyRange(int[] array1, int[] array2, int index1, int index2, int length) {
		for (int i = 0; i < length; i++) {                   // exactly 'length' values
			array2[index2 + i] = array1[index1 + i];
		}
		
		return array2;
	}
}
