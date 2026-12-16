/*
 * ============================================================================
 *  SearchOneDimArrayExample1.java  -  Linear search in a 1-D char array
 * ============================================================================
 *  WHAT IT DOES
 *    Prints the array {A, B, C, D, E, F}, asks the user for ONE character,
 *    then walks the array from left to right (linear search) and prints the
 *    index where it was found, or "was not found".
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/08 - Week 8 - Introduction to Recursion, Nodes , List and Trees/Array Search Examples"
 *    javac -d out src/*.java
 *    java -cp out SearchOneDimArrayExample1
 *
 *  DATA STRUCTURE : 1-D array of char (fixed size, index 0..5).
 *  TIME           : O(n) worst case (target at the end or missing),
 *                   O(1) best case (target is letters[0]).
 *  SPACE          : O(1) extra (just index and the loop counter).
 *
 *  TRACE (input D)
 *    i=0 'A'!='D' -> i=1 'B' -> i=2 'C' -> i=3 'D'=='D' -> index=3, break
 *    Output: "D found at index 3"
 *  TRACE (input Z) : no match in 6 checks -> index stays -1 -> "Z was not found."
 * ============================================================================
 */
import java.util.Scanner;                                 // Scanner reads the keyboard (System.in)
public class SearchOneDimArrayExample1 {                  // class name must match the file name

    public static void main(String[] args) {              // program starts here
        Scanner input = new Scanner(System.in);           // create ONE Scanner object tied to the keyboard

        // Create a one-dimensional character array
        char[] letters = {'A', 'B', 'C', 'D', 'E', 'F'}; // 6 chars, indexes 0..5 (length = 6)

        // Display the array
        System.out.print("Array: ");                     // label, print (no newline)
        for (int i = 0; i < letters.length; i++) {        // visit every index 0..length-1
            System.out.print(letters[i] + " ");           // print the char followed by a space
        }

        // Get the character to search for
        System.out.print("\nEnter a character to search: "); // \n moves to a new line first
        char target = input.next().charAt(0);             // read one word, keep only its FIRST char

        // Search the array
        int index = -1;                                   // -1 means "not found yet" (no real index is -1)

        for (int i = 0; i < letters.length; i++) {        // LINEAR SEARCH: check each element in order
            if (letters[i] == target) {                   // char compare with == (primitive, so == is correct)
                index = i;                                // remember WHERE we found it
                break;                                    // stop early, no need to keep looking
            }
        }

        // Display the result
        if (index != -1) {                                // index changed -> it was found
            System.out.println(
                    target + " found at index " + index   // e.g. "D found at index 3"
            );
        } else {                                          // index still -1 -> not in the array
            System.out.println(target + " was not found.");
        }

        input.close();                                    // release the Scanner (good habit)
    }
}
