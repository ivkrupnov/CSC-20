/*
 * SearchThreeDimArray - linear search in a 3-D array: 2 layers, each a 2x3 grid.
 * Searches layer -> row -> column and prints the position, or "not found".
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/Array Search Examples"
 *   javac -d out src/*.java
 *   java -cp out SearchThreeDimArray
 */

import java.util.Scanner;
public class SearchThreeDimArray {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            // Create a three-dimensional integer array
            int[][][] numbers = {                              // [layer][row][col]
                    {
                            {10, 20, 30},
                            {40, 50, 60}
                    },
                    {
                            {70, 80, 90},
                            {100, 110, 120}
                    }
            };

            // Display the array
            for (int layer = 0; layer < numbers.length; layer++) {
                System.out.println("Layer " + layer + ":");

                for (int row = 0; row < numbers[layer].length; row++) {
                    for (int col = 0;
                         col < numbers[layer][row].length; col++) {

                        System.out.print(
                                numbers[layer][row][col] + "\t"
                        );
                    }
                    System.out.println();
                }
            }

            // Get the number to search for
            System.out.print("Enter a number to search: ");
            int target = input.nextInt();

            // Initialize the positions to -1
            int foundLayer = -1;                               // -1 = not found yet
            int foundRow = -1;
            int foundCol = -1;

            // Search all layers, rows, and columns
            for (int layer = 0;
                 layer < numbers.length; layer++) {

                for (int row = 0;
                     row < numbers[layer].length; row++) {

                    for (int col = 0;
                         col < numbers[layer][row].length; col++) {

                        if (numbers[layer][row][col] == target) {
                            foundLayer = layer;
                            foundRow = row;
                            foundCol = col;
                            break;                             // leave the column loop
                        }
                    }

                    if (foundLayer != -1) {
                        break;                                 // leave the row loop
                    }
                }

                if (foundLayer != -1) {
                    break;                                     // leave the layer loop
                }
            }

            // Display the result
            if (foundLayer != -1) {
                System.out.println(
                        target + " found at layer " + foundLayer
                                + ", row " + foundRow
                                + ", column " + foundCol
                );
            } else {
                System.out.println(target + " was not found.");
            }

            input.close();
        }


}
