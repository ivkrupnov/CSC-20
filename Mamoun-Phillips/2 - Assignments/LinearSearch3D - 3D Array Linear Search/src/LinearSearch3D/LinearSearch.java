/*
 * LinearSearch - linear search in a 3-D array (3 blocks x 2 rows x 3 columns).
 * Reads a target number, checks every cell in order, and prints the FIRST [i][j][k] where it is
 * found, or "not found". O(n), n = number of cells.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/LinearSearch3D - 3D Array Linear Search"
 *   javac -d out src/LinearSearch3D/*.java
 *   java -cp out LinearSearch3D.LinearSearch
 */

package LinearSearch3D;
import java.util.Scanner;

public class LinearSearch {
	public static void main(String[] args) {

		int[][][] nums = {{{11, 12, 13}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}};  // 3 blocks x 2 rows x 3 columns
		Scanner scanner = new Scanner(System.in);

		System.out.println("Type the target number you will search for in sample data: ");
		int target = scanner.nextInt();
		scanner.close();

		LinearSearch.linSearch(nums, target);


	}


	// Prints the first [i][j][k] that equals target, or "not found". O(n).
	public static void linSearch(int[][][] numbers, int target) {
		for (int i = 0; i < numbers.length; i++) {                   // i = block
			for (int j = 0; j < numbers[i].length; j++) {               // j = row in the block
				for (int k = 0; k < numbers[i][j].length; k++) {           // k = column in the row

					if (numbers[i][j][k] == target) {
						System.out.println(target + " found at [" + i + "][" + j + "][" + k + "]");
						return;                                                  // return leaves all three loops at once

					}
				}
			}
		}

	    System.out.println(target + " not found.");               // only reached when nothing matched
	    }
}
