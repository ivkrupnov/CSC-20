
import java.util.Scanner;

public class FibonacciComparison {

    // Method 1: Recursive Fibonacci
    public static long fibonacciRecursive(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacciRecursive(n - 1)
                + fibonacciRecursive(n - 2);
    }

    // Method 2: Iterative Fibonacci
    public static long fibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }

        long previous = 0;
        long current = 1;

        for (int i = 2; i <= n; i++) {
            long next = previous + current;

            previous = current;
            current = next;
        }

        return current;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Fibonacci index (0-45): ");
        int n = input.nextInt();

        if (n < 0 || n > 45) {
            System.out.println("Please enter a number from 0 to 45.");
            input.close();
            return;
        }

        // Measure recursive execution time
        long startRecursive = System.nanoTime();

        long resultRecursive = fibonacciRecursive(n);

        long endRecursive = System.nanoTime();

        long recursiveTime = endRecursive - startRecursive;

        // Measure iterative execution time
        long startIterative = System.nanoTime();

        long resultIterative = fibonacciIterative(n);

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
