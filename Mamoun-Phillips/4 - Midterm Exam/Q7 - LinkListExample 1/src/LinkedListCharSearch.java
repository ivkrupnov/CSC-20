/*
 * Midterm Q7 - search Java's built-in LinkedList<Character> for a character.
 * Adds A..E, prints the list, reads a character and checks each element in order (linear search, O(n)).
 * LinkedListSearchNodes (Class Examples) builds the same list with its own Node class.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q7 - LinkListExample 1"
 *   javac -d out src/*.java
 *   java -cp out LinkedListCharSearch
 */

import java.util.LinkedList;                                   // Java's linked list
import java.util.Scanner;

public class LinkedListCharSearch {

    public static void main(String[] args) {

        // Create a linked list of characters
        LinkedList<Character> list = new LinkedList<>();

        // Insert 5 characters into the linked list
        list.add('A');
        list.add('B');
        list.add('C');
        list.add('D');
        list.add('E');

        // Display the linked list
        System.out.println("Linked List: " + list);            // prints [A, B, C, D, E]

        // Ask the user for a character to search for
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character to search for: ");
        char target = input.next().charAt(0);                  // first character typed

        // Search for the character
        boolean found = false;

        for (char item : list) {                               // each element in order (Character -> char)
            if (item == target) {
                found = true;
                break;                                         // found: stop early
            }
        }

        // Display the result
        if (found) {
            System.out.println(
                    target + " exists in the linked list."
            );
        } else {
            System.out.println(
                    target + " does not exist in the linked list."
            );
        }

        input.close();
    }
}
