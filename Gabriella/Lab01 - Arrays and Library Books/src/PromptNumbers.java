/*
 * PromptNumbers - the CSE 142 Lab 7 starter (from the loose 'practice' file in Eclipse), now finished:
 * reads some numbers into an array, then prints them forwards and backwards.
 * (src/Main/LabPractice.java is your earlier finished copy of the same lab.)
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out PromptNumbers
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

import java.util.Scanner;

public class PromptNumbers {
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		System.out.print("How many numbers will you enter? ");
		int count = console.nextInt();                  // how many numbers to read
		int[] numbers = new int[count];                 // one slot per number

		for (int i = 0; i < count; i++) {
			// your code goes here; store the numbers
			System.out.print("Type a number: ");
			numbers[i] = console.nextInt();             // store it at index i
		}
		
		System.out.println();
		System.out.println("Your numbers in forward order:");
		
		for (int i = 0; i < count; i++) {
			// your code goes here; print the numbers in forward order
			System.out.println(numbers[i]);
		}

		System.out.println();
		System.out.println("Your numbers in backward order:");
		
		// your code goes here; print the numbers in backward order
		for (int i = count - 1; i >= 0; i--) {          // last index down to 0
			System.out.println(numbers[i]);
		}
	}
}
