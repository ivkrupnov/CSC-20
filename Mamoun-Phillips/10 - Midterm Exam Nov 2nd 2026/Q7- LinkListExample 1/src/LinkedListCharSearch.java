
import java.util.LinkedList;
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
        System.out.println("Linked List: " + list);

        // Ask the user for a character to search for
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character to search for: ");
        char target = input.next().charAt(0);

        // Search for the character
        boolean found = false;

        for (char item : list) {
            if (item == target) {
                found = true;
                break;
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

