import java.util.Scanner;
public class SearchOneDimArrayExample1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create a one-dimensional character array
        char[] letters = {'A', 'B', 'C', 'D', 'E', 'F'};

        // Display the array
        System.out.print("Array: ");
        for (int i = 0; i < letters.length; i++) {
            System.out.print(letters[i] + " ");
        }

        // Get the character to search for
        System.out.print("\nEnter a character to search: ");
        char target = input.next().charAt(0);

        // Search the array
        int index = -1;

        for (int i = 0; i < letters.length; i++) {
            if (letters[i] == target) {
                index = i;
                break;
            }
        }

        // Display the result
        if (index != -1) {
            System.out.println(
                    target + " found at index " + index
            );
        } else {
            System.out.println(target + " was not found.");
        }

        input.close();
    }
}
