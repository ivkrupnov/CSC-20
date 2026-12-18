/*
 * CustomLinkedListSearch - a hand-built singly linked list A -> B -> C -> D -> E -> null.
 * Each Node holds a char and a link (next) to the following node. The program prints the list,
 * reads a character, and walks the links to find it (linear search, O(n)).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Linked Lists/LinkedListSearchNodes"
 *   javac -d out src/*.java
 *   java -cp out CustomLinkedListSearch
 */

import java.util.Scanner;

public class CustomLinkedListSearch {

    // Node represents one element in the linked list
    static class Node {                                        // static nested class: no outer object needed
        char data;
        Node next;                                             // next node, or null at the end

        // Constructor
        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Custom linked list
    static class MyLinkedList {
        private Node head;                                     // first node; null = empty list

        // Insert a new character at the end of the list
        public void insert(char value) {
            Node newNode = new Node(value);

            // If the list is empty, new node becomes the head
            if (head == null) {                                // empty list: the new node becomes the head
                head = newNode;
                return;
            }

            // Traverse to the last node
            Node current = head;

            while (current.next != null) {                     // walk to the last node
                current = current.next;
            }
            // Link the last node to the new node
            current.next = newNode;                            // attach the new node at the end
        }

        // Find a character in the linked list
        public boolean find(char target) {
            Node current = head;

            while (current != null) {                          // until we fall off the end
                if (current.data == target) {
                    return true;
                }

                current = current.next;                        // follow the link to the next node
            }

            return false;
        }

        // Display all characters in the linked list
        public void display() {
            Node current = head;

            System.out.print("Linked List: ");

            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create our custom linked list
        MyLinkedList list = new MyLinkedList();

        // Insert five characters
        list.insert('A');
        list.insert('B');
        list.insert('C');
        list.insert('D');
        list.insert('E');

        // Display the list
        list.display();

        // Ask the user what character to find
        System.out.print("Enter a character to search for: ");
        char target = input.next().charAt(0);                  // keep only the first character typed

        // Search and display the result
        if (list.find(target)) {
            System.out.println(target + " was found!");
        } else {
            System.out.println(target + " was not found.");
        }

        input.close();
    }
}
