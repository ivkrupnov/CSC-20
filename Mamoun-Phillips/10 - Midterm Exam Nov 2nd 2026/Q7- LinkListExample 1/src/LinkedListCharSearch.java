/*
 * =====================================================================================
 *  LinkedListCharSearch.java  -  search Java's built-in LinkedList<Character>
 *  (same file as Midterm Q7)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Puts A, B, C, D, E into java.util.LinkedList, prints it, asks for a character,
 *    and walks through the list to see if it is there.
 *    Compare with LinkedListSearchNodes, which builds the same list with our OWN Node class.
 *
 *  DATA STRUCTURE: LinkedList<Character> - a doubly linked list from the Java library.
 *    add() to the end is O(1). Searching is O(n) because there is no index jump.
 *    <Character> is needed because generics hold objects, not primitive char
 *    (Java "autoboxes" 'A' into a Character object).
 *  TRACE: target 'D' -> A no, B no, C no, D yes -> found = true, break.
 *
 *  HOW TO RUN IN VS CODE
 *    Open this project folder, open src/LinkedListCharSearch.java, click "Run",
 *    then type a letter in the TERMINAL panel and press Enter.
 *  TERMINAL:  javac -d out src/*.java   then   java -cp out LinkedListCharSearch
 * =====================================================================================
 */

import java.util.LinkedList;                                       // the library linked list
import java.util.Scanner;                                          // keyboard input

public class LinkedListCharSearch {

    public static void main(String[] args) {

        // Create a linked list of characters
        LinkedList<Character> list = new LinkedList<>();           // empty list

        // Insert 5 characters into the linked list
        list.add('A');                                             // [A]
        list.add('B');                                             // [A, B]
        list.add('C');                                             // [A, B, C]
        list.add('D');                                             // [A, B, C, D]
        list.add('E');                                             // [A, B, C, D, E]

        // Display the linked list
        System.out.println("Linked List: " + list);                // LinkedList.toString() prints "[A, B, C, D, E]"

        // Ask the user for a character to search for
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character to search for: ");
        char target = input.next().charAt(0);                      // first character of the typed word

        // Search for the character
        boolean found = false;                                     // assume not found until we see it

        for (char item : list) {                                   // visit each element in order (auto-unboxed to char)
            if (item == target) {                                  // compare characters
                found = true;                                      // remember we found it
                break;                                             // stop the loop early - no need to look further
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

        input.close();                                             // release the Scanner
    }
}
