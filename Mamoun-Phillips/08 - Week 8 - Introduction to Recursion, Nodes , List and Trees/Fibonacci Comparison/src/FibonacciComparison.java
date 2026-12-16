/*
 * ============================================================================
 *  FibonacciComparison.java  -  Recursive vs. iterative Fibonacci (with timing)
 * ============================================================================
 *  WHAT IT DOES
 *    Asks for an index n (0..45), computes Fibonacci(n) two ways, and prints
 *    both results plus how many nanoseconds each method took.
 *    Fibonacci: F(0)=0, F(1)=1, F(n)=F(n-1)+F(n-2)
 *               0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, ...
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick the "Fibonacci Comparison" folder.
 *    2. Open src/FibonacciComparison.java and click "Run" above main().
 *    3. Type a number (try 10, then 40) in the TERMINAL panel, press Enter.
 *       At 40+ the recursive version takes seconds; iterative stays instant.
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Fibonacci Comparison/src"
 *    javac FibonacciComparison.java
 *    java FibonacciComparison
 *
 *  KEY EXAM POINTS
 *    Recursive : TIME O(2^n) - each call makes 2 more calls and recomputes the
 *                same values again and again (F(3) is computed many times).
 *                SPACE O(n) - the call stack is at most n frames deep.
 *    Iterative : TIME O(n)  - one loop from 2 to n.
 *                SPACE O(1) - only 3 variables (previous, current, next).
 *    Why max 45? F(45) = 1,134,903,170 still fits in a long and the recursive
 *    version finishes in a few seconds; higher n would take far too long.
 *    Why 'long'? F(47) overflows int; long holds up to about 9.2 * 10^18.
 *
 *  TRACE fibonacciIterative(5)
 *    start previous=0, current=1
 *    i=2: next=1  prev=1 cur=1
 *    i=3: next=2  prev=1 cur=2
 *    i=4: next=3  prev=2 cur=3
 *    i=5: next=5  prev=3 cur=5  -> return 5
 *
 *  TRACE fibonacciRecursive(4)  (call tree)
 *    f(4) = f(3) + f(2)
 *         = [f(2)+f(1)] + [f(1)+f(0)]
 *         = [(f(1)+f(0)) + 1] + [1 + 0] = [(1+0)+1] + 1 = 3
 *    9 calls total for n=4 -> grows roughly x1.6 for every +1 in n.
 * ============================================================================
 */

import java.util.Scanner;                                 // keyboard input

public class FibonacciComparison {                        // class name = file name

    // Method 1: Recursive Fibonacci
    // Input: n >= 0. Returns F(n). Time O(2^n), stack depth O(n).
    public static long fibonacciRecursive(int n) {
        if (n <= 1) {                                     // BASE CASE: F(0)=0, F(1)=1
            return n;                                     // stops the recursion
        }

        return fibonacciRecursive(n - 1)                  // RECURSIVE CASE: solve smaller problem n-1
                + fibonacciRecursive(n - 2);              // ...and n-2, then add the two answers
    }

    // Method 2: Iterative Fibonacci
    // Input: n >= 0. Returns F(n). Time O(n), space O(1).
    public static long fibonacciIterative(int n) {
        if (n <= 1) {                                     // same base cases as the recursive version
            return n;
        }

        long previous = 0;                                // holds F(i-2), starts as F(0)
        long current = 1;                                 // holds F(i-1), starts as F(1)

        for (int i = 2; i <= n; i++) {                    // build up from F(2) to F(n)
            long next = previous + current;               // F(i) = F(i-2) + F(i-1)

            previous = current;                           // slide the window forward by one
            current = next;                               // current now holds F(i)
        }

        return current;                                   // after the loop current = F(n)
    }

    public static void main(String[] args) {              // entry point
        Scanner input = new Scanner(System.in);           // Scanner object for the keyboard

        System.out.print("Enter Fibonacci index (0-45): "); // prompt
        int n = input.nextInt();                          // read n

        if (n < 0 || n > 45) {                            // EDGE CASE: reject negative or too large n
            System.out.println("Please enter a number from 0 to 45.");
            input.close();                                // clean up before leaving
            return;                                       // end main early
        }

        // Measure recursive execution time
        long startRecursive = System.nanoTime();          // timestamp before (in nanoseconds)

        long resultRecursive = fibonacciRecursive(n);     // run the slow O(2^n) version

        long endRecursive = System.nanoTime();            // timestamp after

        long recursiveTime = endRecursive - startRecursive; // elapsed = after - before

        // Measure iterative execution time
        long startIterative = System.nanoTime();          // timestamp before

        long resultIterative = fibonacciIterative(n);     // run the fast O(n) version

        long endIterative = System.nanoTime();            // timestamp after

        long iterativeTime = endIterative - startIterative; // elapsed time

        // Display results
        System.out.println("\n--- Fibonacci Comparison ---"); // blank line, then header

        System.out.println("Index: " + n);                // which n we computed

        System.out.println(
                "Recursive result: " + resultRecursive    // both results must be equal
        );

        System.out.println(
                "Recursive time: " + recursiveTime + " nanoseconds"
        );

        System.out.println(
                "Iterative result: " + resultIterative
        );

        System.out.println(
                "Iterative time: " + iterativeTime + " nanoseconds" // much smaller for big n
        );

        input.close();                                    // close the Scanner
    }
}
