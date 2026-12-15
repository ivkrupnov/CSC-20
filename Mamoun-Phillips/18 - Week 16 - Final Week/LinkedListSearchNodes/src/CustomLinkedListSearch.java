
import java.util.Scanner;

public class CustomLinkedListSearch {

    // Node represents one element in the linked list
    static class Node {
        char data;
        Node next;

        // Constructor
        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Custom linked list
    static class MyLinkedList {
        private Node head;

        // Insert a new character at the end of the list
        public void insert(char value) {
            Node newNode = new Node(value);

            // If the list is empty, new node becomes the head
            if (head == null) {
                head = newNode;
                return;
            }

            // Traverse to the last node
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            // Link the last node to the new node
            current.next = newNode;
        }

        // Find a character in the linked list
        public boolean find(char target) {
            Node current = head;

            while (current != null) {
                if (current.data == target) {
                    return true;
                }

                current = current.next;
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
        char target = input.next().charAt(0);

        // Search and display the result
        if (list.find(target)) {
            System.out.println(target + " was found!");
        } else {
            System.out.println(target + " was not found.");
        }

        input.close();
    }
}
