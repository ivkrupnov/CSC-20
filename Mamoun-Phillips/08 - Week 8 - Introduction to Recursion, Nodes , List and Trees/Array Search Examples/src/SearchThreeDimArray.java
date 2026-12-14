
import java.util.Scanner;
public class SearchThreeDimArray {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            // Create a three-dimensional integer array
            int[][][] numbers = {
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
            int foundLayer = -1;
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
                            break;
                        }
                    }

                    if (foundLayer != -1) {
                        break;
                    }
                }

                if (foundLayer != -1) {
                    break;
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
