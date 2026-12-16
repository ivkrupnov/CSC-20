/*
 * ============================================================================
 *  SearchThreeDimArray.java  -  Linear search in a 3-D int array
 * ============================================================================
 *  WHAT IT DOES
 *    Prints a 3-D array as 2 "layers" (each layer is a 2x3 grid), asks for a
 *    number, then searches layer -> row -> column and prints its position.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick the "Array Search Examples" folder.
 *    2. Open src/SearchThreeDimArray.java and click "Run" above main().
 *    3. Type a whole number in the TERMINAL panel and press Enter.
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Array Search Examples/src"
 *    javac SearchThreeDimArray.java
 *    java SearchThreeDimArray
 *
 *  DATA STRUCTURE : 3-D array numbers[layer][row][col]
 *                   numbers.length              = 2 layers
 *                   numbers[layer].length       = 2 rows per layer
 *                   numbers[layer][row].length  = 3 columns per row
 *  TIME           : O(layers * rows * cols) = O(n), n = 12 cells here.
 *  SPACE          : O(1) extra.
 *
 *  TRACE (input 100)
 *    layer 0: 10 20 30 / 40 50 60  -> no match
 *    layer 1: row 0: 70 80 90 no; row 1: col 0 = 100 YES
 *    -> foundLayer=1, foundRow=1, foundCol=0, then three breaks
 *    Output: "100 found at layer 1, row 1, column 0"
 * ============================================================================
 */

import java.util.Scanner;                                 // keyboard input
public class SearchThreeDimArray {                        // class name = file name


        public static void main(String[] args) {          // entry point
            Scanner input = new Scanner(System.in);       // Scanner object for System.in

            // Create a three-dimensional integer array
            int[][][] numbers = {                         // [layer][row][col]
                    {                                     // layer 0
                            {10, 20, 30},                 //   row 0
                            {40, 50, 60}                  //   row 1
                    },
                    {                                     // layer 1
                            {70, 80, 90},                 //   row 0
                            {100, 110, 120}               //   row 1
                    }
            };

            // Display the array
            for (int layer = 0; layer < numbers.length; layer++) {      // each layer
                System.out.println("Layer " + layer + ":");             // layer heading

                for (int row = 0; row < numbers[layer].length; row++) { // each row in this layer
                    for (int col = 0;
                         col < numbers[layer][row].length; col++) {     // each column in this row

                        System.out.print(
                                numbers[layer][row][col] + "\t"         // value + TAB
                        );
                    }
                    System.out.println();                               // new line after each row
                }
            }

            // Get the number to search for
            System.out.print("Enter a number to search: ");             // prompt
            int target = input.nextInt();                               // read the int

            // Initialize the positions to -1
            int foundLayer = -1;                          // -1 = not found yet
            int foundRow = -1;                            // -1 = not found yet
            int foundCol = -1;                            // -1 = not found yet

            // Search all layers, rows, and columns
            for (int layer = 0;
                 layer < numbers.length; layer++) {                     // loop 1: layers

                for (int row = 0;
                     row < numbers[layer].length; row++) {              // loop 2: rows

                    for (int col = 0;
                         col < numbers[layer][row].length; col++) {     // loop 3: columns

                        if (numbers[layer][row][col] == target) {       // match?
                            foundLayer = layer;                         // save layer
                            foundRow = row;                             // save row
                            foundCol = col;                             // save column
                            break;                                      // exit loop 3 (columns)
                        }
                    }

                    if (foundLayer != -1) {               // found in this row?
                        break;                            // exit loop 2 (rows)
                    }
                }

                if (foundLayer != -1) {                   // found in this layer?
                    break;                                // exit loop 1 (layers)
                }
            }

            // Display the result
            if (foundLayer != -1) {                       // found
                System.out.println(
                        target + " found at layer " + foundLayer
                                + ", row " + foundRow
                                + ", column " + foundCol
                );
            } else {                                      // never matched
                System.out.println(target + " was not found.");
            }

            input.close();                                // close the Scanner
        }


}
