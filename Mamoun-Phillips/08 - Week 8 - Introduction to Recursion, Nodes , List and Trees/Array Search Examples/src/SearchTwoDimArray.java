/*
 * ============================================================================
 *  SearchTwoDimArray.java  -  Linear search in a 2-D int array (a matrix)
 * ============================================================================
 *  WHAT IT DOES
 *    Prints a 3x3 matrix, asks for a number, then checks every cell row by
 *    row (row-major order) and prints "found at row R, column C" or
 *    "was not found".
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick the "Array Search Examples" folder.
 *    2. Open src/SearchTwoDimArray.java and click "Run" above main().
 *    3. Type a whole number in the TERMINAL panel and press Enter.
 *       (Typing letters throws InputMismatchException: nextInt() needs an int.)
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Array Search Examples/src"
 *    javac SearchTwoDimArray.java
 *    java SearchTwoDimArray
 *
 *  DATA STRUCTURE : 2-D array = an array of rows; numbers[row][col].
 *                   numbers.length = number of rows (3),
 *                   numbers[row].length = number of columns in that row (3).
 *  TIME           : O(rows * cols) = O(n) where n = total cells (9 here).
 *  SPACE          : O(1) extra.
 *
 *  TRACE (input 50)
 *    row 0: 10, 20, 30 no match
 *    row 1: 40 no, 50 YES -> foundRow=1, foundCol=1, inner break
 *    outer loop sees foundRow != -1 -> outer break
 *    Output: "50 found at row 1, column 1"
 *  WHY TWO BREAKS? 'break' only leaves the innermost loop, so the outer loop
 *    needs its own check to stop too.
 * ============================================================================
 */

import java.util.Scanner;                                 // for reading keyboard input
public class SearchTwoDimArray {                          // class name = file name
    public static void main(String[] args) {              // entry point
        Scanner input = new Scanner(System.in);           // Scanner object reading System.in

        // Create a two-dimensional integer array
        int[][] numbers = {                               // 3 rows x 3 columns
                {10, 20, 30},                             // row 0
                {40, 50, 60},                             // row 1
                {70, 80, 90}                              // row 2
        };

        // Display the array
        System.out.println("Array:");                    // heading line

        for (int row = 0; row < numbers.length; row++) {           // outer loop: each row
            for (int col = 0; col < numbers[row].length; col++) {  // inner loop: each column in that row
                System.out.print(numbers[row][col] + "\t");        // value + TAB keeps columns lined up
            }
            System.out.println();                                  // end of row -> new line
        }

        // Get the number to search for
        System.out.print("Enter a number to search: ");  // prompt
        int target = input.nextInt();                     // read an int from the keyboard

        // Search the array
        int foundRow = -1;                                // -1 = "not found yet"
        int foundCol = -1;                                // -1 = "not found yet"

        for (int row = 0; row < numbers.length; row++) {           // go through rows top to bottom
            for (int col = 0; col < numbers[row].length; col++) {  // go through columns left to right
                if (numbers[row][col] == target) {                 // match?
                    foundRow = row;                                // save the row
                    foundCol = col;                                // save the column
                    break;                                         // leave the INNER loop only
                }
            }

            if (foundRow != -1) {                         // was it found in that row?
                break;                                    // then leave the OUTER loop too
            }
        }

        // Display the result
        if (foundRow != -1) {                             // found
            System.out.println(
                    target + " found at row " + foundRow
                            + ", column " + foundCol      // e.g. "50 found at row 1, column 1"
            );
        } else {                                          // not found anywhere
            System.out.println(target + " was not found.");
        }

        input.close();                                    // close the Scanner
    }
}
