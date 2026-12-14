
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
                System.out.print(numbers[row][col] + "\t");
            }
            System.out.println();
        }

        // Get the number to search for
        System.out.print("Enter a number to search: ");
        int target = input.nextInt();

        // Search the array
        int foundRow = -1;
        int foundCol = -1;

        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] == target) {
                    foundRow = row;
                    foundCol = col;
                    break;
                }
            }

            if (foundRow != -1) {
                break;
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
