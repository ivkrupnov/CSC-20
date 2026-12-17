/*
 * =====================================================================================
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Big-O Complexity/OComplexityExamples"
 *    javac -d out src/*.java
 *    java -cp out ComplexityExamples
 *
 *  BIG-O CHEAT SHEET (what each example demonstrates)
 *    1  for i < n                         -> n steps            O(n)
 *    2  for i < n { for j < n }           -> n * n steps        O(n^2)
 *    3  for i < n { for j < m }           -> n * m steps        O(n*m)
 *    4  three nested n-loops              -> n^3 steps          O(n^3)
 *    5  for (i = 0; i < n; i += m)        -> n/m steps          O(n/m)
 *    6  inner j doubles (j *= 2)          -> n * log2 n         O(n log n)
 *    7  inner j squares (j = j * j)       -> n * log log n      O(n log log n)
 *    8  inner j *= n                      -> inner runs once    O(n)
 *    All examples use O(1) extra (auxiliary) space - only a few counters.
 * =====================================================================================
 */
import java.util.Scanner;                                          // keyboard input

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
    private static final int MAX_PRINT = 12;                       // print at most 12 sample lines per example

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {             // try-with-resources: Scanner is closed automatically
            printHeader();                                         // title banner

            System.out.println("\nChoose an example to run:");     // the menu
            System.out.println(" 1. Single loop                 O(n)");  // each line: menu number, loop pattern, its Big-O
            System.out.println(" 2. Nested loops, same size     O(n^2)");
            System.out.println(" 3. Nested loops, n by m        O(n*m)");
            System.out.println(" 4. Three nested loops          O(n^3)");
            System.out.println(" 5. Step by m                   O(n/m) iterations");
            System.out.println(" 6. Doubling j                  O(n log n)");
            System.out.println(" 7. Squaring j                  O(n log log n)");
            System.out.println(" 8. Multiply j by n             O(n)");
            System.out.println(" 9. Compare the main patterns   Run all examples");
            System.out.print("\nEnter your choice (1-9): ");

            int choice = readPositiveInt(input, 1, 9);             // keep asking until the user types 1..9

            switch (choice) {                                      // arrow-style switch (Java 14+): no "break" needed
                case 1 -> singleLoop(input);                   // each case calls the method for that pattern
                case 2 -> quadratic(input);                    // O(n^2)
                case 3 -> rectangular(input);                  // O(n*m)
                case 4 -> cubic(input);                        // O(n^3)
                case 5 -> stepByM(input);                      // O(n/m)
                case 6 -> nLogN(input);                        // O(n log n)
                case 7 -> nLogLogN(input);                     // O(n log log n)
                case 8 -> multiplyByN(input);                  // O(n)
                case 9 -> runAll(input);                       // runs the main patterns one after another
                default -> System.out.println("Invalid choice.");  // cannot happen (input was validated)
            }
        }
    }

    /** Prints the title banner. */
    private static void printHeader() {
        System.out.println("====================================================");  // banner lines
        System.out.println("       JAVA TIME & SPACE COMPLEXITY LAB");
        System.out.println("====================================================");
        System.out.println("Each example shows its loop pattern, sample work,");
        System.out.println("time complexity, and auxiliary space complexity.");
    }

    /** Reads an int between min and max (inclusive); re-asks on bad input. Used for the menu. */
    private static int readPositiveInt(Scanner input, int min, int max) {
        while (true) {                                             // loop until a valid value is returned
            if (input.hasNextInt()) {                              // is the next token a number?
                int value = input.nextInt();                       // read it
                if (value >= min && value <= max) {                // in range?
                    return value;                                  // yes -> done
                }
            } else {
                input.next();                                      // throw away the non-number token (e.g. "abc")
            }
            System.out.printf("Please enter an integer from %d to %d: ", min, max);
        }
    }

    /** OVERLOADED version (same name, different parameters): prompt + minimum only. */
    private static int readPositiveInt(Scanner input, String prompt, int min) {
        while (true) {                                         // loop until a valid value is returned
            System.out.print(prompt);                              // e.g. "Enter n (>= 1): "
            if (input.hasNextInt()) {                          // is the next token a number?
                int value = input.nextInt();                   // read it
                if (value >= min) {                            // big enough?
                    return value;                              // yes -> done
                }
            } else {
                input.next();                                      // discard bad token
            }
            System.out.printf("Please enter an integer >= %d.%n", min); // %n = newline
        }
    }

    /** Prints a section heading between two lines. */
    private static void section(String title) {
        System.out.println("\n----------------------------------------------------");  // line, title, line
        System.out.println(title);
        System.out.println("----------------------------------------------------");
    }

    /** Prints the loop pattern and its time/space complexity with reasons. */
    private static void report(String loopPattern, String time, String timeReason,
                               String space, String spaceReason) {
        System.out.println("\nLoop pattern:");                 // print the loop code first
        System.out.println(loopPattern);
        System.out.println("\nCOMPLEXITY ANALYSIS");           // then the time and space analysis
        System.out.println("  Time:              " + time);
        System.out.println("  Why:               " + timeReason);
        System.out.println("  Auxiliary space:   " + space);
        System.out.println("  Why:               " + spaceReason);
    }

    /** Prints one sample line (kept as a method so every example prints the same way). */
    private static void printSample(String value) {
        System.out.println(value);
    }

    /** EXAMPLE 1: one loop that runs n times -> O(n). */
    private static void singleLoop(Scanner input) {
        section("EXAMPLE 1 — SINGLE LOOP: O(n)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int operations = 0;                                        // counts loop-body executions

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // i = 0, 1, ..., n-1  -> n iterations
            operations++;                                          // one unit of work
            if (i < MAX_PRINT) {                                   // only print the first 12
                printSample("  i = " + i);
            }
        }
        if (n > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Loop iterations: " + operations);      // equals n
        report("for (int i = 0; i < n; i++)",
                "O(n)", "The loop runs n times.",
                "O(1)", "Only a fixed number of variables are used.");
    }

    /** EXAMPLE 2: two nested loops of size n -> n * n -> O(n^2). */
    private static void quadratic(Scanner input) {
        section("EXAMPLE 2 — TWO NESTED LOOPS: O(n^2)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        long operations = 0;                                       // long: n*n can be bigger than an int

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // outer: n times
            for (int j = 0; j < n; j++) {                          // inner: n times for EACH i
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations); // equals n*n
        report("for i = 0..n-1\n    for j = 0..n-1",
                "O(n^2)", "The inner loop runs n times for each of n outer iterations: n * n.",
                "O(1)", "The counters and operation count use a fixed number of variables.");
    }

    /** EXAMPLE 3: outer n, inner m -> n * m -> O(n*m). */
    private static void rectangular(Scanner input) {
        section("EXAMPLE 3 — NESTED LOOPS: O(n*m)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int m = readPositiveInt(input, "Enter m (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // n times
            for (int j = 0; j < m; j++) {                          // m times per outer step
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations); // equals n*m
        report("for i = 0..n-1\n    for j = 0..m-1",
                "O(n*m)", "The outer loop runs n times and the inner loop m times per outer iteration.",
                "O(1)", "The loops use only a fixed number of counters.");
    }

    /** EXAMPLE 4: three nested loops of size n -> n^3 -> O(n^3). */
    private static void cubic(Scanner input) {
        section("EXAMPLE 4 — THREE NESTED LOOPS: O(n^3)");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // n
            for (int j = 0; j < n; j++) {                          // * n
                for (int k = 0; k < n; k++) {                      // * n
                    operations++;
                    if (operations <= MAX_PRINT) {
                        printSample("  i = " + i + ", j = " + j + ", k = " + k);
                    }
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total innermost-loop iterations: " + operations); // equals n*n*n
        report("for i = 0..n-1\n    for j = 0..n-1\n        for k = 0..n-1",
                "O(n^3)", "There are three nested loops, each running n times: n * n * n.",
                "O(1)", "Only three loop counters and a fixed number of variables are used.");
    }

    /** EXAMPLE 5: counter jumps by m each time -> about n/m iterations. */
    private static void stepByM(Scanner input) {
        section("EXAMPLE 5 — LOOP ADVANCING BY m: O(n/m) ITERATIONS");
        int n = readPositiveInt(input, "Enter n (>= 1): ", 1);
        int m = readPositiveInt(input, "Enter step m (>= 1): ", 1);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i += m) {                           // i = 0, m, 2m, 3m, ... while < n
            operations++;
            if (operations <= MAX_PRINT) {
                printSample("  i = " + i);
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total iterations: " + operations);     // = ceil(n / m)
        report("for (int i = 0; i < n; i += m)",
                "O(n/m) iterations (often written O(n/m) when m is a parameter)",
                "The counter increases by m, so it visits about n/m values. If m is treated as a fixed constant, this simplifies to O(n).",
                "O(1)", "Only the counter and a fixed number of variables are used.");
    }

    /** EXAMPLE 6: inner j doubles (1, 2, 4, 8, ...) -> log2(n) steps per outer step -> O(n log n). */
    private static void nLogN(Scanner input) {
        section("EXAMPLE 6 — INNER LOOP DOUBLES j: O(n log n)");
        int n = readPositiveInt(input, "Enter n (>= 2): ", 2);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // n times
            for (int j = 1; j < n; j *= 2) {                       // j = 1, 2, 4, 8 ... < n  -> about log2(n) times
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations); // about n * log2(n)
        report("for i = 0..n-1\n    for (j = 1; j < n; j *= 2)",
                "O(n log n)", "The outer loop runs n times; j doubles, so the inner loop runs about log2(n) times.",
                "O(1)", "Only loop counters and a fixed number of variables are stored.");
    }

    /** EXAMPLE 7: inner j squares (2, 4, 16, 256, ...) -> log log n steps -> O(n log log n). */
    private static void nLogLogN(Scanner input) {
        section("EXAMPLE 7 — INNER LOOP SQUARES j: O(n log log n)");
        int n = readPositiveInt(input, "Enter n (>= 3): ", 3);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // n times
            for (long j = 2; j < n; ) {                            // no update in the header; j is squared at the bottom
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
                // Avoid overflow while preserving the mathematical stopping behavior.
                if (j > n / j) break;                              // same as j*j > n, but cannot overflow
                j = j * j;                                         // 2 -> 4 -> 16 -> 256 ...
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations);
        report("for i = 0..n-1\n    for (j = 2; j < n; j = j * j)",
                "O(n log log n)", "j grows as 2, 4, 16, 256, ...; the number of squarings is O(log log n).",
                "O(1)", "The algorithm stores only the counters and a fixed number of variables.");
    }

    /** EXAMPLE 8: inner j jumps straight from 1 to n -> inner body runs once -> O(n) overall. */
    private static void multiplyByN(Scanner input) {
        section("EXAMPLE 8 — INNER LOOP MULTIPLIES j BY n: O(n)");
        int n = readPositiveInt(input, "Enter n (>= 2): ", 2);
        long operations = 0;

        System.out.println("\nRunning loop (showing at most " + MAX_PRINT + " lines):");
        for (int i = 0; i < n; i++) {                              // n times
            for (long j = 1; j < n; ) {                            // starts at 1
                operations++;
                if (operations <= MAX_PRINT) {
                    printSample("  i = " + i + ", j = " + j);
                }
                // The first update makes j == n, so the next condition is false.
                j *= n;                                            // 1 * n = n -> loop ends after one pass
            }
        }
        if (operations > MAX_PRINT) System.out.println("  ... output truncated ...");

        System.out.println("Total inner-loop iterations: " + operations); // equals n
        report("for i = 0..n-1\n    for (j = 1; j < n; j = j * n)",
                "O(n)", "For n >= 2, the inner loop runs once: j changes from 1 to n. The outer loop runs n times.",
                "O(1)", "Only a fixed number of variables are used.");
    }

    /** OPTION 9: prints a table comparing the approximate work of every pattern for the same n and m. */
    private static void runAll(Scanner input) {
        section("RUN ALL EXAMPLES");
        int n = readPositiveInt(input, "Enter n (>= 3): ", 3);
        int m = readPositiveInt(input, "Enter m (>= 1): ", 1);

        System.out.println("\nSummary using n = " + n + " and m = " + m);
        System.out.println("Each row shows the approximate number of loop-body executions.");
        System.out.printf("%-28s %-22s %s%n", "Pattern", "Big-O time", "Approx. executions"); // %-28s = left-aligned, 28 wide
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-28s %-22s %d%n", "Single loop", "O(n)", n);
        System.out.printf("%-28s %-22s %d%n", "Two n-sized loops", "O(n^2)", (long) n * n);         // cast to long first to avoid overflow
        System.out.printf("%-28s %-22s %d%n", "n by m loops", "O(n*m)", (long) n * m);
        System.out.printf("%-28s %-22s %d%n", "Three n-sized loops", "O(n^3)", (long) n * n * n);
        System.out.printf("%-28s %-22s %d%n", "Step by m", "O(n/m) iterations", ((long) n + m - 1) / m); // ceiling of n/m
        System.out.printf("%-28s %-22s %d%n", "j doubles", "O(n log n)", (long) n * ceilLog2(n));
        System.out.printf("%-28s %-22s %d%n", "j squares", "O(n log log n)", (long) n * squareLoopCount(n));
        System.out.printf("%-28s %-22s %d%n", "j multiplies by n", "O(n)", n);

        System.out.println("\nAuxiliary space for all these iterative examples: O(1).");
        System.out.println("This is because each uses a fixed number of counters, not an input-sized array.");
        System.out.println("\nNote: summary counts for logarithmic loops are approximate upper-bound-style counts.");
    }

    /** Returns how many doublings from 1 are needed to reach n (= ceiling of log2 n), at least 1. */
    private static int ceilLog2(int n) {
        int count = 0;
        long value = 1;
        while (value < n) {                                        // 1, 2, 4, 8, ...
            value *= 2;
            count++;
        }
        return Math.max(1, count);
    }

    /** Returns how many times "j = j * j" runs starting from 2 before reaching n, at least 1. */
    private static int squareLoopCount(int n) {
        int count = 0;
        long j = 2;
        while (j < n) {                                            // 2, 4, 16, 256, ...
            count++;
            if (j > n / j) break;                                  // next square would pass n
            j *= j;
        }
        return Math.max(1, count);
    }
}
