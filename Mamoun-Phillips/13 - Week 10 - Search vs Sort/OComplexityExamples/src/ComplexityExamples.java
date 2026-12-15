import java.util.Scanner;

/**
 * ComplexityExamples.java
 *
 * A teaching program demonstrating common time and auxiliary-space complexities.
 *
 * Notes:
 * 1. Big-O describes how work grows as input sizes grow; it is not an exact runtime.
 * 2. The program limits printed output so large inputs do not flood the console.
 * 3. Auxiliary space excludes the input variables and the small, fixed output sample.
 */
public class ComplexityExamples {
    private static final int MAX_PRINT = 12;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            printHeader();

            System.out.println("\nChoose an example to run:");
            System.out.println(" 1. Single loop                 O(n)");
            System.out.println(" 2. Nested loops, same size     O(n^2)");
            System.out.println(" 3. Nested loops, n by m        O(n*m)");
            System.out.println(" 4. Three nested loops          O(n^3)");
            System.out.println(" 5. Step by m                   O(n/m) iterations");
            System.out.println(" 6. Doubling j                  O(n log n)");
            System.out.println(" 7. Squaring j                  O(n log log n)");
            System.out.println(" 8. Multiply j by n             O(n)");
            System.out.println(" 9. Compare the main patterns   Run all examples");
            System.out.print("\nEnter your choice (1-9): ");

            int choice = readPositiveInt(input, 1, 9);

            switch (choice) {
                case 1 -> singleLoop(input);
                case 2 -> quadratic(input);
                case 3 -> rectangular(input);
                case 4 -> cubic(input);
                case 5 -> stepByM(input);
                case 6 -> nLogN(input);
                case 7 -> nLogLogN(input);
                case 8 -> multiplyByN(input);
                case 9 -> runAll(input);
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("       JAVA TIME & SPACE COMPLEXITY LAB");
        System.out.println("====================================================");
        System.out.println("Each example shows its loop pattern, sample work,");
        System.out.println("time complexity, and auxiliary space complexity.");
    }

    private static int readPositiveInt(Scanner input, int min, int max) {
        while (true) {
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.printf("Please enter an integer from %d to %d: ", min, max);
        }
    }

    private static int readPositiveInt(Scanner input, String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= min) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.printf("Please enter an integer >= %d.%n", min);
        }
    }

    private static void section(String title) {
        System.out.println("\n----------------------------------------------------");
        System.out.println(title);
        System.out.println("----------------------------------------------------");
    }

    private static void report(String loopPattern, String time, String timeReason,
                               String space, String spaceReason) {
        System.out.println("\nLoop pattern:");
        System.out.println(loopPattern);
        System.out.println("\nCOMPLEXITY ANALYSIS");
        System.out.println("  Time:              " + time);
        System.out.println("  Why:               " + timeReason);
        System.out.println("  Auxiliary space:   " + space);
        System.out.println("  Why:               " + spaceReason);
    }

    private static void printSample(String value) {
        System.out.println(value);
    }

    private static void singleLoop(Scanner input) {
        section("EXAMPLE 1 — SINGLE LOOP: O(n)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            operations++;
            if (i < MAX_PRINT) {
                printSample("  i = " + i);
            }
        }
        if (n > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Loop iterations: " + operations);
        report("for (int i = 0; i < n; i++)",
                "O(n)", "The loop runs n times.",
                "O(1)", "Only a fixed number of variables are used.");
    }

    private static void quadratic(Scanner input) {
        section("EXAMPLE 2 — TWO NESTED LOOPS: O(n^2)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for j = 0..n-1",
                "O(n^2)", "The inner loop runs n times for each of n outer iterations: n * n.",
                "O(1)", "The counters and operation count use a fixed number of variables.");
    }

    private static void rectangular(Scanner input) {
        section("EXAMPLE 3 — NESTED LOOPS: O(n*m)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int m = readPositiveInt(input, "Enter m (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for j = 0..m-1",
                "O(n*m)", "The outer loop runs n times and the inner loop m times per outer iteration.",
                "O(1)", "The loops use only a fixed number of counters.");
    }

    private static void cubic(Scanner input) {
        section("EXAMPLE 4 — THREE NESTED LOOPS: O(n^3)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    operations++;
                    if (operations <= MAX_PRINT) {
                        printSample("  i = " + i + ", j = " + j + ", k = " + k);
                    }
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total innermost-loop iterations: " + operations);
        report("for i = 0..n-1\n    for j = 0..n-1\n        for k = 0..n-1",
                "O(n^3)", "There are three nested loops, each running n times: n * n * n.",
                "O(1)", "Only three loop counters and a fixed number of variables are used.");
    }

    private static void stepByM(Scanner input) {
        section("EXAMPLE 5 — LOOP ADVANCING BY m: O(n/m) ITERATIONS");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int m = readPositiveInt(input, "Enter step m (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i += m) {
            operations++;
            if (operations <= MAX_PRINT) {
                printSample("  i = " + i);
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total iterations: " + operations);
        report("for (int i = 0; i < n; i += m)",
                "O(n/m) iterations (often written O(n/m) when m is a parameter)",
                "The counter increases by m, so it visits about n/m values. If m is treated as a fixed constant, this simplifies to O(n).",
                "O(1)", "Only the counter and a fixed number of variables are used.");
    }

    private static void nLogN(Scanner input) {
        section("EXAMPLE 6 — INNER LOOP DOUBLES j: O(n log n)");
        int n = readPositiveInt(input, "Enter n (>= 2): ", 2);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n; j *= 2) {
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for (j = 1; j < n; j *= 2)",
                "O(n log n)", "The outer loop runs n times; j doubles, so the inner loop runs about log2(n) times.",
                "O(1)", "Only loop counters and a fixed number of variables are stored.");
    }

    private static void nLogLogN(Scanner input) {
        section("EXAMPLE 7 — INNER LOOP SQUARES j: O(n log log n)");
        int n = readPositiveInt(input, "Enter n (>= 3): ", 3);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (long j = 2; j < n; ) {
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
                // Avoid overflow while preserving the mathematical stopping behavior.
                if (j > n / j) break;
                j = j * j;
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for (j = 2; j < n; j = j * j)",
                "O(n log log n)", "j grows as 2, 4, 16, 256, ...; the number of squarings is O(log log n).",
                "O(1)", "The algorithm stores only the counters and a fixed number of variables.");
    }

    private static void multiplyByN(Scanner input) {
        section("EXAMPLE 8 — INNER LOOP MULTIPLIES j BY n: O(n)");
        int n = readPositiveInt(input, "Enter n (>= 2): ", 2);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {
            for (long j = 1; j < n; ) {
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
                // The first update makes j == n, so the next condition is false.
                j *= n;
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for (j = 1; j < n; j = j * n)",
                "O(n)", "For n >= 2, the inner loop runs once: j changes from 1 to n. The outer loop runs n times.",
                "O(1)", "Only a fixed number of variables are used.");
    }

    private static void runAll(Scanner input) {
        section("RUN ALL EXAMPLES");
        int n = readPositiveInt(input, "Enter n (>= 3): ", 3);
        int m = readPositiveInt(input, "Enter m (>= 1): ", 1);

        System.out.println("\nSummary using n = " + n + " and m = " + m);
        System.out.println("Each row shows the approximate number of loop-body executions.");
        System.out.printf("%-28s %-22s %s%n", "Pattern", "Big-O time", "Approx. executions");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-28s %-22s %d%n", "Single loop", "O(n)", n);
        System.out.printf("%-28s %-22s %d%n", "Two n-sized loops", "O(n^2)", (long) n * n);
        System.out.printf("%-28s %-22s %d%n", "n by m loops", "O(n*m)", (long) n * m);
        System.out.printf("%-28s %-22s %d%n", "Three n-sized loops", "O(n^3)", (long) n * n * n);
        System.out.printf("%-28s %-22s %d%n", "Step by m", "O(n/m) iterations", ((long) n + m - 1) / m);
        System.out.printf("%-28s %-22s %d%n", "j doubles", "O(n log n)", (long) n * ceilLog2(n));
        System.out.printf("%-28s %-22s %d%n", "j squares", "O(n log log n)", (long) n * squareLoopCount(n));
        System.out.printf("%-28s %-22s %d%n", "j multiplies by n", "O(n)", n);

        System.out.println("\nAuxiliary space for all these iterative examples: O(1).");
        System.out.println("This is because each uses a fixed number of counters, not an input-sized array.");
        System.out.println("\nNote: summary counts for logarithmic loops are approximate upper-bound-style counts.");
    }

    private static int ceilLog2(int n) {
        int count = 0;
        long value = 1;
        while (value < n) {
            value *= 2;
            count++;
        }
        return Math.max(1, count);
    }

    private static int squareLoopCount(int n) {
        int count = 0;
        long j = 2;
        while (j < n) {
            count++;
            if (j > n / j) break;
            j *= j;
        }
        return Math.max(1, count);
    }
}

