/*
 * =====================================================================================
 *  CustomLinkedListSearch.java  -  a hand-built singly linked list + linear search
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Builds the list  A -> B -> C -> D -> E -> null  out of our own Node objects,
 *    prints it, asks the user for a character, and walks the list to see if it is there.
 *
 *  DATA STRUCTURE: SINGLY LINKED LIST
 *    Each Node stores one value (data) and a reference (next) to the following node.
 *    The list object only remembers the FIRST node (head). The last node's next is null.
 *        head
 *         |
 *        [A|*]-->[B|*]-->[C|*]-->[D|*]-->[E|null]
 *    Why a linked list? It grows one node at a time with no fixed size, and it shows how
 *    objects can point to other objects. Downside: no index, so finding something means
 *    walking from the head (linear search).
 *
 *  TIME COMPLEXITY (n = number of nodes)
 *    insert at end ... O(n)  (must walk to the last node; no tail pointer is kept)
 *    find ............ O(n) worst case (target is last or missing), O(1) best (target is head)
 *    display ......... O(n)
 *
 *  TRACE: find('C')
 *    current=A ('A'!='C') -> current=B ('B'!='C') -> current=C ('C'=='C') -> return true
 *  TRACE: find('Z')  -> A, B, C, D, E all fail -> current becomes null -> loop ends -> false
 *  EMPTY LIST: head == null, so the while loop never runs and find returns false.
 *
 *  HOW TO RUN IN VS CODE
 *    Open this project folder, open src/CustomLinkedListSearch.java, click "Run" above main.
 *    Type a letter (e.g. C) in the TERMINAL panel and press Enter.
 *  TERMINAL:  javac -d out src/*.java   then   java -cp out CustomLinkedListSearch
 * =====================================================================================
 */

import java.util.Scanner;                                          // to read the user's character from the keyboard

public class CustomLinkedListSearch {                              // outer class that holds Node, MyLinkedList and main

    // Node represents one element in the linked list
    static class Node {                                            // static nested class: does not need an outer object
        char data;                                                 // the value stored in this node (one character)
        Node next;                                                 // reference to the next node (null if this is the last)

        // Constructor
        Node(char data) {                                          // called by "new Node('A')"
            this.data = data;                                      // store the character in this node's field
            this.next = null;                                      // a brand-new node is not linked to anything yet
        }
    }

    // Custom linked list
    static class MyLinkedList {
        private Node head;                                         // first node of the list; null means the list is empty

        // Insert a new character at the end of the list
        // Input: the character.  Result: list is one node longer.  Time: O(n).
        public void insert(char value) {
            Node newNode = new Node(value);                        // create the node that will be added

            // If the list is empty, new node becomes the head
            if (head == null) {                                    // no nodes yet?
                head = newNode;                                    // the new node is now the first (and only) node
                return;                                            // done - nothing to link
            }

            // Traverse to the last node
            Node current = head;                                   // start at the first node

            while (current.next != null) {                         // while there is a node after this one ...
                current = current.next;                            // ... step forward to it
            }
                                                                   // now current is the LAST node (its next is null)
            // Link the last node to the new node
            current.next = newNode;                                // attach the new node at the end
        }

        // Find a character in the linked list
        // Input: target char.  Returns: true if found, false if not.  Time: O(n) worst case.
        public boolean find(char target) {
            Node current = head;                                   // start at the first node

            while (current != null) {                              // stop when we fall off the end (null)
                if (current.data == target) {                      // does this node hold the target?
                    return true;                                   // yes -> found, stop searching
                }

                current = current.next;                            // no -> move to the next node
            }

            return false;                                          // checked every node, target not there
        }

        // Display all characters in the linked list
        // Prints e.g. "Linked List: A -> B -> C -> D -> E -> null".  Time: O(n).
        public void display() {
            Node current = head;                                   // start at the first node

            System.out.print("Linked List: ");                     // label (print = no newline)

            while (current != null) {                              // visit every node
                System.out.print(current.data + " -> ");           // print its value and an arrow
                current = current.next;                            // move forward
            }

            System.out.println("null");                            // the list ends with null
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);                    // reads from the keyboard

        // Create our custom linked list
        MyLinkedList list = new MyLinkedList();                    // empty list: head == null

        // Insert five characters
        list.insert('A');                                          // A
        list.insert('B');                                          // A -> B
        list.insert('C');                                          // A -> B -> C
        list.insert('D');                                          // A -> B -> C -> D
        list.insert('E');                                          // A -> B -> C -> D -> E

        // Display the list
        list.display();                                            // prints the chain

        // Ask the user what character to find
        System.out.print("Enter a character to search for: ");
        char target = input.next().charAt(0);                      // read a word, keep only its first character

        // Search and display the result
        if (list.find(target)) {                                   // linear search through the nodes
            System.out.println(target + " was found!");
        } else {
            System.out.println(target + " was not found.");
        }

        input.close();                                             // release the Scanner
    }
}
