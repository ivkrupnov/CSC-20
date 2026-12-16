/*
 * ============================================================================
 *  LinearSearch.java  (package LinearSearch3D)  -  Linear search in a 3-D array
 * ============================================================================
 *  WHAT IT DOES
 *    Holds a 3x2x3 int array, asks the user for a target number, and calls
 *    linSearch(), which checks every cell in order [i][j][k] and prints the
 *    FIRST position where the target is found, or "<target> not found."
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick the "LinearSearch3D - 3D Array Linear
 *       Search" folder (the one that contains src/).
 *    2. Open src/LinearSearch3D/LinearSearch.java and click "Run" above main().
 *    3. Type a number in the TERMINAL panel and press Enter.
 *
 *  HOW TO RUN IN A TERMINAL (because of the package, run from src/)
 *    cd "LinearSearch3D - 3D Array Linear Search/src"
 *    javac LinearSearch3D/LinearSearch.java
 *    java LinearSearch3D.LinearSearch
 *
 *  DATA STRUCTURE : 3-D array nums[i][j][k]: 3 blocks, each 2 rows of 3 ints.
 *  TIME           : O(n) where n = total cells (3*2*3 = 18). Best case O(1).
 *  SPACE          : O(1) extra.
 *
 *  TRACE
 *    input 12 -> [0][0][0]=11 no, [0][0][1]=12 YES -> "12 found at [0][0][1]"
 *    input 2  -> first 2 is in block 0, row 1, col 1 -> "2 found at [0][1][1]"
 *                (the search stops at the FIRST match, later 2s are ignored)
 *    input 99 -> all 18 cells checked -> "99 not found."
 *
 *  NOTE: linSearch uses 'return' to leave all three loops at once, which is
 *        simpler than the break-plus-flag style used in SearchThreeDimArray.
 * ============================================================================
 */
package LinearSearch3D;                                   // this file lives in folder src/LinearSearch3D
import java.util.Scanner;                                 // keyboard input

public class LinearSearch {                               // class name = file name
	public static void main(String[] args) {              // entry point

		int[][][] nums = {{{11, 12, 13}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}}; // sample data: 3 blocks x 2 rows x 3 cols
		Scanner scanner = new Scanner(System.in);         // Scanner object for System.in

		System.out.println("Type the target number you will search for in sample data: "); // prompt
		int target = scanner.nextInt();                   // read the target
		scanner.close();                                  // done reading, close the Scanner now

		LinearSearch.linSearch(nums, target);             // call the static search method (ClassName.method)


	}


	// Input: a 3-D int array and a target. Output: prints the first [i][j][k]
	// where numbers[i][j][k] == target, or "not found". Returns nothing (void).
	// Time O(n), n = total number of cells.
	public static void linSearch(int[][][] numbers, int target) {
		for (int i = 0; i < numbers.length; i++) {               // i = block (first dimension)
			for (int j = 0; j < numbers[i].length; j++) {        // j = row inside block i
				for (int k = 0; k < numbers[i][j].length; k++) { // k = column inside row j

					if (numbers[i][j][k] == target) {            // compare this cell with the target
						System.out.println(target + " found at [" + i + "][" + j + "][" + k + "]"); // report position
						return;                                  // leave the method = exits ALL three loops

					}
				}
			}
		}

	    System.out.println(target + " not found.");             // only reached if no cell matched
	    }
}
