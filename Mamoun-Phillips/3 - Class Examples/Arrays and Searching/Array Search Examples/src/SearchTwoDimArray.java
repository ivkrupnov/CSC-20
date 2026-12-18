/*
 * SearchTwoDimArray - linear search in a 3x3 int matrix, row by row.
 * Prints the matrix, reads a number, and prints "found at row R, column C" or "not found". O(rows x cols).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/Array Search Examples"
 *   javac -d out src/*.java
 *   java -cp out SearchTwoDimArray
 */

import java.util.Scanner;
public class SearchTwoDimArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create a two-dimensional integer array
        int[][] numbers = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        // Display the array
        System.out.println("Array:");

        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                System.out.print(numbers[row][col] + "\t");    // tab keeps the columns lined up
            }
            System.out.println();
        }

        // Get the number to search for
        System.out.print("Enter a number to search: ");
        int target = input.nextInt();

        // Search the array
        int foundRow = -1;                                     // -1 = not found yet
        int foundCol = -1;

        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] == target) {
                    foundRow = row;
                    foundCol = col;
                    break;                                     // break leaves only the inner loop
                }
            }

            if (foundRow != -1) {
                break;                                         // ...so leave the outer loop too
            }
        }

        // Display the result
        if (foundRow != -1) {
            System.out.println(
                    target + " found at row " + foundRow
                            + ", column " + foundCol
            );
        } else {
            System.out.println(target + " was not found.");
        }

        input.close();
    }
}
