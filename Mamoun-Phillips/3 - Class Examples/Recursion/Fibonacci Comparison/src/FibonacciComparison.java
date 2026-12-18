/*
 * FibonacciComparison - Fibonacci(n) computed two ways, with the time each takes.
 * Recursive: F(n) = F(n-1) + F(n-2), O(2^n) because it recomputes the same values.
 * Iterative: a loop keeping the last two values, O(n). Try n = 40 to see the difference.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Recursion/Fibonacci Comparison"
 *   javac -d out src/*.java
 *   java -cp out FibonacciComparison
 */

import java.util.Scanner;

public class FibonacciComparison {

    // Method 1: Recursive Fibonacci
    public static long fibonacciRecursive(int n) {
        if (n <= 1) {                                          // base case: F(0) = 0, F(1) = 1
            return n;
        }

        return fibonacciRecursive(n - 1)                       // two smaller calls, added together
                + fibonacciRecursive(n - 2);
    }

    // Method 2: Iterative Fibonacci
    public static long fibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }

        long previous = 0;                                     // F(i-2)
        long current = 1;                                      // F(i-1)

        for (int i = 2; i <= n; i++) {
            long next = previous + current;                    // F(i) = F(i-2) + F(i-1)

            previous = current;                                // slide forward one step
            current = next;
        }

        return current;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Fibonacci index (0-45): ");
        int n = input.nextInt();

        if (n < 0 || n > 45) {                                 // reject n outside 0..45
            System.out.println("Please enter a number from 0 to 45.");
            input.close();
            return;
        }

        // Measure recursive execution time
        long startRecursive = System.nanoTime();               // time before, in nanoseconds

        long resultRecursive = fibonacciRecursive(n);          // the slow O(2^n) version

        long endRecursive = System.nanoTime();

        long recursiveTime = endRecursive - startRecursive;

        // Measure iterative execution time
        long startIterative = System.nanoTime();

        long resultIterative = fibonacciIterative(n);          // the fast O(n) version

        long endIterative = System.nanoTime();

        long iterativeTime = endIterative - startIterative;

        // Display results
        System.out.println("\n--- Fibonacci Comparison ---");

        System.out.println("Index: " + n);

        System.out.println(
                "Recursive result: " + resultRecursive
        );

        System.out.println(
                "Recursive time: " + recursiveTime + " nanoseconds"
        );

        System.out.println(
                "Iterative result: " + resultIterative
        );

        System.out.println(
                "Iterative time: " + iterativeTime + " nanoseconds"
        );

        input.close();
    }
}
