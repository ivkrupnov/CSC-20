/*
 * =====================================================================================
 *  StackTutorial.java  -  a STACK built on an ArrayList, plus demos
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    1) runTutorial(): push, peek, pop, overflow (too many pushes), underflow (pop on empty)
 *    2) dataTypeDemo(): the same generic stack holding String, Character and Double
 *    3) practicalExample(): checks if parentheses like "(()())" are balanced
 *    4) optional interactive menu (type y)
 *
 *  DATA STRUCTURE: STACK = LIFO (Last In, First Out) - like a pile of plates.
 *    CustomStack<T> stores items in an ArrayList. The END of the list is the TOP.
 *      push -> items.add(x)                  O(1) amortized
 *      pop  -> items.remove(size - 1)        O(1)
 *      peek -> items.get(size - 1)           O(1)
 *      display (copy + reverse)              O(n)
 *    <T> is a GENERIC type parameter: the same class works for Integer, String, Character...
 *    maxSize limits the stack so we can demonstrate "Stack Overflow".
 *
 *  TRACE (runTutorial): push 10,20,30,40,50 -> top is 50. pop x3 removes 50, 40, 30 -> [20, 10].
 *  BALANCED PARENTHESES "(()": push '(' , push '(' , ')' pops one -> stack not empty -> NOT balanced.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Stacks/Test Stack 1"
 *    javac -d out src/*.java
 *    java -cp out StackTutorial
 * =====================================================================================
 */

import java.util.ArrayList;                                        // resizable array used to hold the stack items
import java.util.Collections;                                      // Collections.reverse(...)
import java.util.Scanner;                                          // keyboard input

    /**
     * Custom Stack Implementation for Tutorial
     * Demonstrates all stack operations with a maximum size of 10
     */
    class CustomStack<T> {                                         // generic class: T is filled in when used, e.g. CustomStack<Integer>
        private ArrayList<T> items;                                // the stored elements; last index = TOP of the stack
        private int maxSize;                                       // capacity limit

        /**
         * Constructor - Initialize stack with maximum size of 10
         */
        public CustomStack() {
            this.items = new ArrayList<>();                        // start empty
            this.maxSize = 10;                                     // default capacity
        }

        /**
         * Constructor with custom max size
         */
        public CustomStack(int maxSize) {                          // OVERLOADED constructor (different parameters)
            this.items = new ArrayList<>();
            this.maxSize = maxSize;                                // capacity chosen by the caller
        }

        /**
         * Push operation - Add element to top of stack
         * @param item The item to be added
         * @return true if successful, false if stack is full
         * Time: O(1) amortized.
         */
        public boolean push(T item) {
            if (isFull()) {                                        // edge case: no room left
                System.out.println("Stack Overflow! Cannot push " + item + ". Stack is full.");
                return false;                                      // push refused
            }

            items.add(item);                                       // add to the END of the list = new top
            System.out.println("Pushed " + item + " to stack. Stack size: " + size());
            return true;
        }

        /**
         * Pop operation - Remove and return top element
         * @return the top element, or null if stack is empty
         * Time: O(1) (removing the last element of an ArrayList shifts nothing).
         */
        public T pop() {
            if (isEmpty()) {                                       // edge case: nothing to remove
                System.out.println("Stack Underflow! Cannot pop from empty stack.");
                return null;
            }

            T item = items.remove(items.size() - 1);               // remove the LAST element (the top) and keep it
            System.out.println("Popped " + item + " from stack. Stack size: " + size());
            return item;                                           // give the removed item back
        }

        /**
         * Peek operation - Return top element without removing it
         * @return the top element, or null if stack is empty
         * Time: O(1).
         */
        public T peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty. Nothing to peek.");
                return null;
            }

            T topItem = items.get(items.size() - 1);               // read the last element, do NOT remove it
            System.out.println("Top element is: " + topItem);
            return topItem;
        }

        /**
         * Check if stack is empty
         * @return true if empty, false otherwise
         */
        public boolean isEmpty() {
            return items.size() == 0;                              // no items
        }

        /**
         * Check if stack is full
         * @return true if full, false otherwise
         */
        public boolean isFull() {
            return items.size() >= maxSize;                        // reached the capacity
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
         * Time: O(n) - copies and reverses the list.
         */
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty: []");
            } else {
                // Create a copy and reverse it to show top-to-bottom order
                ArrayList<T> displayItems = new ArrayList<>(items); // copy so the real stack is not changed
                Collections.reverse(displayItems);                 // last (top) element now comes first
                System.out.println("Stack contents (top to bottom): " + displayItems);
                System.out.println("Stack size: " + size() + "/" + maxSize);
            }
        }

        /**
         * Clear all elements from stack
         */
        public void clear() {
            items.clear();                                         // remove everything
            System.out.println("Stack cleared!");
        }

        /**
         * Get all items as array (for advanced operations)
         * @return array representation of stack
         */
        @SuppressWarnings("unchecked")                             // hide the warning about the (T[]) cast
        public T[] toArray() {
            return (T[]) items.toArray();                          // copy into a plain array (bottom to top)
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
            CustomStack<Integer> stack = new CustomStack<>(10);    // capacity 10, holds Integer objects
            System.out.println("1. Created a new stack with maximum size 10");
            stack.display();                                       // "Stack is empty: []"
            System.out.println();

            // Test push operation
            System.out.println("2. PUSH Operation - Adding elements to stack:");
            int[] testItems = {10, 20, 30, 40, 50};
            for (int item : testItems) {
                stack.push(item);                                  // int is auto-boxed to Integer
            }
            stack.display();                                       // [50, 40, 30, 20, 10] top to bottom
            System.out.println();

            // Test peek operation
            System.out.println("3. PEEK Operation - Looking at top element without removing:");
            stack.peek();                                          // shows 50
            stack.display(); // Stack remains unchanged
            System.out.println();

            // Test pop operation
            System.out.println("4. POP Operation - Removing elements from stack:");
            for (int i = 0; i < 3; i++) {
                stack.pop();                                       // removes 50, then 40, then 30
            }
            stack.display();                                       // [20, 10]
            System.out.println();

            // Test stack full condition
            System.out.println("5. Testing STACK OVERFLOW (trying to exceed max size):");
            int[] itemsToFill = {60, 70, 80, 90, 100, 110, 120, 130};
            for (int item : itemsToFill) {
                stack.push(item);                                  // 2 + 8 = 10 items -> now full
            }
            stack.display();

            // Try to add one more (should fail)
            stack.push(999);                                       // prints "Stack Overflow!"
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
            System.out.println("Is stack empty? " + stack.isEmpty()); // false
            System.out.println("Is stack full? " + stack.isFull());   // false
            System.out.println("Current stack size: " + stack.size()); // 2
            stack.display();
        }

        /**
         * Interactive demo allowing user to manually test stack operations
         */
        public static void interactiveDemo() {
            System.out.println("\n=== INTERACTIVE STACK DEMO ===");
            CustomStack<String> stack = new CustomStack<>(10);     // stack of Strings
            Scanner scanner = new Scanner(System.in);          // reads what the user types

            while (true) {                                         // repeat until the user picks 9 (return)
                System.out.println("\nChoose an operation:");  // print the menu every time around the loop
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
                    int choice = scanner.nextInt();                // read the menu number
                    scanner.nextLine(); // Consume newline

                    switch (choice) {                          // run the operation for the chosen number
                        case 1:                                // 1 = push the typed text
                            System.out.print("Enter item to push: ");
                            String item = scanner.nextLine();      // whole line, can contain spaces
                            stack.push(item);                  // add it on top (prints overflow if full)
                            break;

                        case 2:                                // 2 = pop: remove the top item
                            stack.pop();
                            break;

                        case 3:                                // 3 = peek: show the top item, keep it
                            stack.peek();
                            break;

                        case 4:                                // 4 = print the whole stack
                            stack.display();
                            break;

                        case 5:                                // 5 = empty?
                            System.out.println("Stack is empty: " + stack.isEmpty());
                            break;

                        case 6:                                // 6 = full?
                            System.out.println("Stack is full: " + stack.isFull());
                            break;

                        case 7:                                // 7 = how many items / capacity
                            System.out.println("Stack size: " + stack.size() + "/" + stack.getMaxSize());
                            break;

                        case 8:                                // 8 = remove everything
                            stack.clear();
                            break;

                        case 9:                                // 9 = quit the menu
                            System.out.println("Exiting interactive demo...");
                            return;                                // leave the method (and the loop)

                        default:
                            System.out.println("Invalid choice. Please enter 1-9.");
                    }

                } catch (Exception e) {                            // e.g. user typed letters instead of a number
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
            CustomStack<String> stringStack = new CustomStack<>(5); // T = String
            stringStack.push("Hello");
            stringStack.push("World");
            stringStack.push("Java");
            stringStack.display();                                 // [Java, World, Hello]

            // Character stack
            System.out.println("\n2. Character Stack:");
            CustomStack<Character> charStack = new CustomStack<>(5); // T = Character
            charStack.push('A');
            charStack.push('B');
            charStack.push('C');
            charStack.display();                                   // [C, B, A]

            // Double stack
            System.out.println("\n3. Double Stack:");
            CustomStack<Double> doubleStack = new CustomStack<>(5); // T = Double
            doubleStack.push(3.14);
            doubleStack.push(2.71);
            doubleStack.push(1.41);
            doubleStack.display();                                 // [1.41, 2.71, 3.14]
        }

        /**
         * Practical example: Balanced parentheses checker using stack
         */
        public static void practicalExample() {
            System.out.println("\n=== PRACTICAL EXAMPLE: BALANCED PARENTHESES ===");

            String[] testExpressions = {
                    "(())",                                        // balanced
                    "(()",                                         // NOT balanced (one '(' left over)
                    "())",                                         // NOT balanced (')' with nothing to match)
                    "(()())",                                      // balanced
                    "((()))"                                       // balanced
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
            CustomStack<Character> stack = new CustomStack<>(expression.length()); // can never need more room than the length

            for (char c : expression.toCharArray()) {              // look at each character
                if (c == '(') {
                    stack.push(c);                                 // remember an unmatched opening
                } else if (c == ')') {
                    if (stack.isEmpty()) {
                        return false; // More closing than opening
                    }
                    stack.pop();                                   // match it with the most recent '('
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
            String response = scanner.nextLine().toLowerCase();    // "Y" -> "y"

            if (response.equals("y") || response.equals("yes")) {  // only run the menu if the user said yes
                interactiveDemo();
            }

            System.out.println("\nTutorial complete! 🎉");      // summary printed at the very end
            System.out.println("You've learned all the essential stack operations:");
            System.out.println("- push(): Add elements to stack");
            System.out.println("- pop(): Remove elements from stack");
            System.out.println("- peek(): View top element without removing");
            System.out.println("- isEmpty(): Check if stack is empty");
            System.out.println("- isFull(): Check if stack is full");
            System.out.println("- size(): Get current stack size");
            System.out.println("- display(): Show stack contents");
            System.out.println("- clear(): Remove all elements");

            scanner.close();                                   // done reading input
        }
    }
