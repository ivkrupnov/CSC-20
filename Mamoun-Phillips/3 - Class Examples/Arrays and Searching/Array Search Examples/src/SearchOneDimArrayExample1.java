/*
 * SearchOneDimArrayExample1 - linear search in a 1-D char array {A..F}.
 * Type one character; it checks each index from left to right and prints where it was found
 * (or "not found"). O(n).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/Array Search Examples"
 *   javac -d out src/*.java
 *   java -cp out SearchOneDimArrayExample1
 */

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
        char target = input.next().charAt(0);                  // keep only the first character typed

        // Search the array
        int index = -1;                                        // -1 = not found yet

        for (int i = 0; i < letters.length; i++) {
            if (letters[i] == target) {                        // chars are primitives, so == is right
                index = i;
                break;                                         // found: stop looking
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
