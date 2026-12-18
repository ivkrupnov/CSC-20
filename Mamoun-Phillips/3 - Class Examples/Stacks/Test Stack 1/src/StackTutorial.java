/*
 * StackTutorial - a generic stack (CustomStack<T>) built on an ArrayList, capacity 10.
 * Shows push, peek, pop, overflow and underflow; the same stack holding Strings, Characters
 * and Doubles; a balanced-parentheses checker; and an optional menu to try it yourself.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Stacks/Test Stack 1"
 *   javac -d out src/*.java
 *   java -cp out StackTutorial
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

    /**
     * Custom Stack Implementation for Tutorial
     * Demonstrates all stack operations with a maximum size of 10
     */
    class CustomStack<T> {                                     // generic: T is chosen when used, e.g. CustomStack<Integer>
        private ArrayList<T> items;                            // last index = top of the stack
        private int maxSize;

        /**
         * Constructor - Initialize stack with maximum size of 10
         */
        public CustomStack() {
            this.items = new ArrayList<>();
            this.maxSize = 10;
        }

        /**
         * Constructor with custom max size
         */
        public CustomStack(int maxSize) {                      // overloaded constructor
            this.items = new ArrayList<>();
            this.maxSize = maxSize;
        }

        /**
         * Push operation - Add element to top of stack
         * @param item The item to be added
         * @return true if successful, false if stack is full
         */
        public boolean push(T item) {
            if (isFull()) {
                System.out.println("Stack Overflow! Cannot push " + item + ". Stack is full.");
                return false;
            }

            items.add(item);                                   // end of the list = new top
            System.out.println("Pushed " + item + " to stack. Stack size: " + size());
            return true;
        }

        /**
         * Pop operation - Remove and return top element
         * @return the top element, or null if stack is empty
         // Time: O(1); removing the last element shifts nothing.
         */
        public T pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow! Cannot pop from empty stack.");
                return null;
            }

            T item = items.remove(items.size() - 1);           // remove the last element (the top)
            System.out.println("Popped " + item + " from stack. Stack size: " + size());
            return item;
        }

        /**
         * Peek operation - Return top element without removing it
         * @return the top element, or null if stack is empty
         */
        public T peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty. Nothing to peek.");
                return null;
            }

            T topItem = items.get(items.size() - 1);
            System.out.println("Top element is: " + topItem);
            return topItem;
        }

        /**
         * Check if stack is empty
         * @return true if empty, false otherwise
         */
        public boolean isEmpty() {
            return items.size() == 0;
        }

        /**
         * Check if stack is full
         * @return true if full, false otherwise
         */
        public boolean isFull() {
            return items.size() >= maxSize;
        }

        /**
         * Get current size of stack
         * @return number of elements in stack
         */
        public int size() {
            return items.size();
        }

        /**
         * Get maximum capacity of stack
         * @return maximum size of stack
         */
        public int getMaxSize() {
            return maxSize;
        }

        /**
         * Display current contents of stack
         */
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty: []");
            } else {
                // Create a copy and reverse it to show top-to-bottom order
                ArrayList<T> displayItems = new ArrayList<>(items);  // copy, so the real stack is unchanged
                Collections.reverse(displayItems);             // top comes first
                System.out.println("Stack contents (top to bottom): " + displayItems);
                System.out.println("Stack size: " + size() + "/" + maxSize);
            }
        }

        /**
         * Clear all elements from stack
         */
        public void clear() {
            items.clear();
            System.out.println("Stack cleared!");
        }

        /**
         * Get all items as array (for advanced operations)
         * @return array representation of stack
         */
        @SuppressWarnings("unchecked")
        public T[] toArray() {
            return (T[]) items.toArray();
        }
    }

    /**
     * Main class containing tutorial and demonstration methods
     */
    public class StackTutorial {

        /**
         * Comprehensive tutorial demonstrating all stack operations
         */
        public static void runTutorial() {
            System.out.println("=== JAVA STACK TUTORIAL ===");
            System.out.println("Stack follows LIFO (Last In, First Out) principle\n");

            // Create a new stack
            CustomStack<Integer> stack = new CustomStack<>(10);
            System.out.println("1. Created a new stack with maximum size 10");
            stack.display();
            System.out.println();

            // Test push operation
            System.out.println("2. PUSH Operation - Adding elements to stack:");
            int[] testItems = {10, 20, 30, 40, 50};
            for (int item : testItems) {
                stack.push(item);                              // int is auto-boxed to Integer
            }
            stack.display();                                   // [50, 40, 30, 20, 10], top first
            System.out.println();

            // Test peek operation
            System.out.println("3. PEEK Operation - Looking at top element without removing:");
            stack.peek();
            stack.display(); // Stack remains unchanged
            System.out.println();

            // Test pop operation
            System.out.println("4. POP Operation - Removing elements from stack:");
            for (int i = 0; i < 3; i++) {
                stack.pop();
            }
            stack.display();
            System.out.println();

            // Test stack full condition
            System.out.println("5. Testing STACK OVERFLOW (trying to exceed max size):");
            int[] itemsToFill = {60, 70, 80, 90, 100, 110, 120, 130};
            for (int item : itemsToFill) {
                stack.push(item);                              // now full: 10 items
            }
            stack.display();

            // Try to add one more (should fail)
            stack.push(999);                                   // prints "Stack Overflow!"
            System.out.println();

            // Test stack empty condition
            System.out.println("6. Testing STACK UNDERFLOW (trying to pop from empty stack):");
            stack.clear();
            stack.pop(); // Should show underflow message
            stack.peek(); // Should show empty message
            System.out.println();

            // Test utility methods
            System.out.println("7. Testing utility methods:");
            stack.push(100);
            stack.push(200);
            System.out.println("Is stack empty? " + stack.isEmpty());
            System.out.println("Is stack full? " + stack.isFull());
            System.out.println("Current stack size: " + stack.size());
            stack.display();
        }

        /**
         * Interactive demo allowing user to manually test stack operations
         */
        public static void interactiveDemo() {
            System.out.println("\n=== INTERACTIVE STACK DEMO ===");
            CustomStack<String> stack = new CustomStack<>(10);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\nChoose an operation:");
                System.out.println("1. Push");
                System.out.println("2. Pop");
                System.out.println("3. Peek");
                System.out.println("4. Display");
                System.out.println("5. Check if empty");
                System.out.println("6. Check if full");
                System.out.println("7. Get size");
                System.out.println("8. Clear stack");
                System.out.println("9. Exit");

                try {
                    System.out.print("Enter your choice (1-9): ");
                    int choice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline

                    switch (choice) {
                        case 1:
                            System.out.print("Enter item to push: ");
                            String item = scanner.nextLine();  // whole line, spaces allowed
                            stack.push(item);
                            break;

                        case 2:
                            stack.pop();
                            break;

                        case 3:
                            stack.peek();
                            break;

                        case 4:
                            stack.display();
                            break;

                        case 5:
                            System.out.println("Stack is empty: " + stack.isEmpty());
                            break;

                        case 6:
                            System.out.println("Stack is full: " + stack.isFull());
                            break;

                        case 7:
                            System.out.println("Stack size: " + stack.size() + "/" + stack.getMaxSize());
                            break;

                        case 8:
                            stack.clear();
                            break;

                        case 9:
                            System.out.println("Exiting interactive demo...");
                            return;

                        default:
                            System.out.println("Invalid choice. Please enter 1-9.");
                    }

                } catch (Exception e) {                        // e.g. letters instead of a number
                    System.out.println("Error: Invalid input. Please enter a valid number.");
                    scanner.nextLine(); // Clear invalid input
                }
            }
        }

        /**
         * Demonstration of stack with different data types
         */
        public static void dataTypeDemo() {
            System.out.println("\n=== DATA TYPE DEMONSTRATION ===");

            // String stack
            System.out.println("1. String Stack:");
            CustomStack<String> stringStack = new CustomStack<>(5);
            stringStack.push("Hello");
            stringStack.push("World");
            stringStack.push("Java");
            stringStack.display();

            // Character stack
            System.out.println("\n2. Character Stack:");
            CustomStack<Character> charStack = new CustomStack<>(5);
            charStack.push('A');
            charStack.push('B');
            charStack.push('C');
            charStack.display();

            // Double stack
            System.out.println("\n3. Double Stack:");
            CustomStack<Double> doubleStack = new CustomStack<>(5);
            doubleStack.push(3.14);
            doubleStack.push(2.71);
            doubleStack.push(1.41);
            doubleStack.display();
        }

        /**
         * Practical example: Balanced parentheses checker using stack
         */
        public static void practicalExample() {
            System.out.println("\n=== PRACTICAL EXAMPLE: BALANCED PARENTHESES ===");

            String[] testExpressions = {
                    "(())",
                    "(()",                                     // not balanced: a '(' is left over
                    "())",                                     // not balanced: a ')' with nothing to match
                    "(()())",
                    "((()))"
            };

            for (String expr : testExpressions) {
                boolean isBalanced = checkBalancedParentheses(expr);
                System.out.println("'" + expr + "' is " + (isBalanced ? "balanced" : "not balanced"));
            }
        }

        /**
         * Helper method to check balanced parentheses using stack
         * Each '(' is pushed; each ')' pops its matching '('. Time: O(n) for n characters.
         */
        private static boolean checkBalancedParentheses(String expression) {
            CustomStack<Character> stack = new CustomStack<>(expression.length());  // never needs more room than the length

            for (char c : expression.toCharArray()) {
                if (c == '(') {
                    stack.push(c);
                } else if (c == ')') {
                    if (stack.isEmpty()) {
                        return false; // More closing than opening
                    }
                    stack.pop();                               // match the most recent '('
                }
            }

            return stack.isEmpty(); // Should be empty if balanced
        }

        /**
         * Main method - Entry point of the program
         */
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Run the main tutorial
            runTutorial();

            // Additional demonstrations
            dataTypeDemo();
            practicalExample();

            // Ask if user wants interactive demo
            System.out.print("\nWould you like to try the interactive demo? (y/n): ");
            String response = scanner.nextLine().toLowerCase();

            if (response.equals("y") || response.equals("yes")) {
                interactiveDemo();
            }

            System.out.println("\nTutorial complete! 🎉");
            System.out.println("You've learned all the essential stack operations:");
            System.out.println("- push(): Add elements to stack");
            System.out.println("- pop(): Remove elements from stack");
            System.out.println("- peek(): View top element without removing");
            System.out.println("- isEmpty(): Check if stack is empty");
            System.out.println("- isFull(): Check if stack is full");
            System.out.println("- size(): Get current stack size");
            System.out.println("- display(): Show stack contents");
            System.out.println("- clear(): Remove all elements");

            scanner.close();
        }
    }
