/*
 * =====================================================================================
 *  Main.java  -  Week 16 Final: Two-Dimensional Array Operations and Matrix Processing
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    The entry point (main) of the program. It can run in three modes:
 *      (no arguments)  -> prints the five handout examples: add, subtract, cell
 *                         product, matrix product, convolution
 *      --menu          -> console menu: pick an operation and type your own matrices
 *      --gui           -> opens the Swing calculator window (MatrixGUI.java)
 *    The actual math lives in MatrixProcessing.java; this file only chooses inputs,
 *    calls the math, and prints the results.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick THIS project folder (the one with src/ and test/).
 *    2. Open src/Main.java and click "Run" above "public static void main".
 *    3. For the menu or GUI: Run and Debug panel (Ctrl/Cmd+Shift+D), choose
 *       "Main --menu" or "Main --gui" from the drop-down, press the green arrow.
 *  HOW TO RUN IN THE TERMINAL (View > Terminal in VS Code, from this folder)
 *    javac -encoding UTF-8 -d out src/*.java
 *    java -cp out Main            (examples)
 *    java -cp out Main --menu     (console menu)
 *    java -cp out Main --gui      (Swing window)
 *
 *  OOP CONCEPTS SHOWN HERE
 *    - enum Operation: a fixed set of objects (ADD, SUBTRACT, ...). Each object STORES
 *      its own data (title, first, second) and has METHODS (calculate, secondLabel).
 *    - Polymorphism-style dispatch: op.calculate(a, b) runs different math depending on
 *      which Operation object "op" is.
 * =====================================================================================
 */
import java.util.Scanner;                                          // Scanner reads text the user types in the console

public class Main {                                                // the class that holds main()
    // The handout uses the same 5 x 5 inputs for addition and subtraction.
    private static final int[][] A = {                             // static final = one shared constant; int[][] = 2-D array
        { 1,  2,  3,  4,  5},                                      // row 0
        { 6,  7,  8,  9, 10},                                      // row 1
        {11, 12, 13, 14, 15},                                      // row 2
        {16, 17, 18, 19, 20},                                      // row 3
        {21, 22, 23, 24, 25}                                       // row 4
    };
    private static final int[][] B = {                             // second 5 x 5 example matrix
        { 5,  4,  3,  2,  1},
        {10,  9,  8,  7,  6},
        {15, 14, 13, 12, 11},
        {20, 19, 18, 17, 16},
        {25, 24, 23, 22, 21}
    };

    // Both the console and the Swing window use these examples and the same math.
    // An enum is a class with a fixed list of objects. Each constant below is created ONCE
    // by calling the constructor Operation(title, first, second).
    enum Operation {
        ADD("Addition", A, B),                                     // object #1: addition with A and B
        SUBTRACT("Subtraction", A, B),                             // object #2: subtraction with A and B
        CELL_PRODUCT("Cell-by-cell multiplication",                // object #3: Hadamard product on two 3 x 3 matrices
                new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][] {{2, 3, 4}, {5, 6, 7}, {8, 9, 10}}),
        MATRIX_PRODUCT("Matrix multiplication",                    // object #4: (3 x 4) * (4 x 5) = 3 x 5
                new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 1, 2, 3}},
                new int[][] {{1, 2, 3, 4, 5}, {2, 3, 4, 5, 6},
                             {3, 4, 5, 6, 7}, {4, 5, 6, 7, 8}}),
        CONVOLUTION("Convolution", A, new int[][] {{0, 0, 0}, {1, 1, 1}, {0, 0, 0}}),   // object #5: filter that sums the middle row
        SHARPEN("Sharpening filter", A, new int[][] {{0, -1, 0}, {-1, 5, -1}, {0, -1, 0}}); // object #6: image-sharpen kernel (menu/GUI only)

        final String title;                                        // FIELD: the name shown to the user
        final int[][] first;                                       // FIELD: example matrix A for this operation
        final int[][] second;                                      // FIELD: example matrix B (or the filter)

        /** Constructor: stores the three values inside the new enum object. */
        Operation(String title, int[][] first, int[][] second) {
            this.title = title;                                    // "this.title" = the field; "title" = the parameter
            this.first = first;                                    // save the first example matrix
            this.second = second;                                  // save the second example matrix / filter
        }

        /** Label for the second input: "Filter" for convolution-type operations, else "Matrix B". O(1). */
        String secondLabel() {
            return this == CONVOLUTION || this == SHARPEN ? "Filter" : "Matrix B"; // ternary: condition ? valueIfTrue : valueIfFalse
        }

        /**
         * Runs the math that matches THIS operation.
         * Inputs: matrix a and matrix b (or filter).  Returns: the result matrix.
         */
        int[][] calculate(int[][] a, int[][] b) {
            switch (this) {                                        // choose a branch based on which enum object this is
                case ADD:            return MatrixProcessing.addMatrices(a, b);        // O(r*c)
                case SUBTRACT:       return MatrixProcessing.subtractMatrices(a, b);   // O(r*c)
                case CELL_PRODUCT:   return MatrixProcessing.multiplyCellByCell(a, b); // O(r*c)
                case MATRIX_PRODUCT: return MatrixProcessing.multiplyMatrices(a, b);   // O(r*n*c)
                case CONVOLUTION:                                                      // falls through to the next case
                case SHARPEN:        return MatrixProcessing.convolution(a, b);        // both use convolution
                default: throw new IllegalStateException("Unknown operation.");       // should never happen
            }
        }

        /** What gets printed when the object is shown as text (e.g. in the menu or GUI drop-down). */
        @Override
        public String toString() {
            return title;                                          // show "Addition" instead of "ADD"
        }
    }

    /** Returns the size as text, e.g. "5 x 5". O(1). */
    static String size(int[][] matrix) {
        return matrix.length + " x " + matrix[0].length;           // rows " x " columns
    }

    /** Prints a heading like "Matrix A (5 x 5)" followed by the matrix. O(r*c). */
    private static void display(String label, int[][] matrix) {
        System.out.println(label + " (" + size(matrix) + ")");     // heading line
        MatrixProcessing.printMatrix(matrix);                      // the grid of numbers
    }

    /** Calculates one operation and prints A, B (or filter) and the result. */
    private static void run(Operation op, int[][] a, int[][] b) {
        int[][] result = op.calculate(a, b);                       // do the math first (so an error happens before printing)
        System.out.println("\n" + (op.ordinal() + 1) + ". " + op.title); // ordinal() = position in the enum (0-based), so +1
        display("Matrix A", a);                                    // print the first input
        display(op.secondLabel(), b);                              // print the second input with the right label
        display("Result", result);                                 // print the answer
    }

    /**
     * Turns typed text into a matrix. Each LINE is a row; numbers are separated by spaces.
     * Example: "1 2\n3 4" -> {{1,2},{3,4}}.  Throws if rows have different lengths or a
     * value is not an integer.  Time: O(total characters).
     */
    // The number of lines and the length of each line determine the dimensions.
    static int[][] parseMatrix(String text) {
        if (text.isBlank()) throw new IllegalArgumentException("Enter at least one row."); // nothing typed
        String[] rows = text.strip().split("\\R");                 // split into lines (\\R matches any line break)
        int[][] matrix = new int[rows.length][];                   // one slot per row; row lengths filled in below
        for (int i = 0; i < rows.length; i++) {                    // for each typed line
            String[] cells = rows[i].strip().split("\\s+");        // split the line on one-or-more spaces
            if (i > 0 && cells.length != matrix[0].length) {       // every row must match row 0's length
                throw new IllegalArgumentException("Row " + (i + 1) + " needs "
                        + matrix[0].length + " values.");
            }
            matrix[i] = new int[cells.length];                     // create this row's int array
            for (int j = 0; j < cells.length; j++) {               // for each piece of text in the row
                try {
                    matrix[i][j] = Integer.parseInt(cells[j]);     // convert "42" -> 42
                } catch (NumberFormatException ex) {               // happens for text like "abc" or "3.5"
                    throw new IllegalArgumentException("Enter an integer in row " + (i + 1)
                            + ", column " + (j + 1) + ".");
                }
            }
        }
        return matrix;                                             // the finished 2-D array
    }

    /**
     * Reads lines from the console until a blank line, then parses them as a matrix.
     * If the user presses Enter right away, the example matrix is used instead.
     */
    private static int[][] readMatrix(Scanner input, String name, int[][] example) {
        System.out.println(name + " (press Enter for the " + size(example) + " example)"); // prompt
        StringBuilder rows = new StringBuilder();                  // collects the typed lines
        while (input.hasNextLine()) {                              // keep reading while there is input
            String line = input.nextLine();                        // read one line
            if (line.isBlank()) break;                             // blank line = end of this matrix
            rows.append(line).append('\n');                        // remember the line
        }
        return rows.length() == 0 ? example : parseMatrix(rows.toString()); // nothing typed -> use the example
    }

    /** Console menu loop: show choices, read a number, run that operation, repeat until 0. */
    private static void menu(Scanner input) {
        Operation[] options = Operation.values();                  // array of all six enum objects, in order
        while (true) {                                             // loop forever until we "return"
            for (int i = 0; i < options.length; i++) {             // print the menu
                System.out.println((i + 1) + ". " + options[i]);   // e.g. "1. Addition" (uses toString())
            }
            System.out.print("Choose an operation, or 0 to exit > ");
            if (!input.hasNextLine()) return;                      // input ended (e.g. Ctrl+D) -> leave
            String choice = input.nextLine().strip();              // read the choice, trim spaces
            if (choice.equals("0")) return;                        // 0 = exit the menu
            if (!choice.matches("[1-6]")) {                        // regex: exactly one digit from 1 to 6
                System.out.println("Choose a number from 0 to 6.");
                continue;                                          // go back to the top of the loop
            }
            Operation op = options[Integer.parseInt(choice) - 1];  // "1" -> index 0 -> ADD, etc.
            System.out.println("Enter one row per line. Separate integers with spaces. End with a blank line.");
            try {
                int[][] a = readMatrix(input, "Matrix A", op.first);           // first input (or example)
                int[][] b = readMatrix(input, op.secondLabel(), op.second);    // second input / filter (or example)
                run(op, a, b);                                                 // calculate and print
            } catch (IllegalArgumentException ex) {                // bad input (wrong size, not a number, ...)
                System.out.println(ex.getMessage());               // show the friendly message
            } catch (ArithmeticException ex) {                     // thrown by addExact/multiplyExact on overflow
                System.out.println("The calculation overflowed. Try smaller integers.");
            }
            System.out.println();                                  // blank line before the menu repeats
        }
    }

    /** Program entry point. args = words typed after "java Main" on the command line. */
    public static void main(String[] args) {
        if (args.length == 0) {                                    // no arguments -> print all handout examples
            for (Operation op : Operation.values()) {              // loop over every Operation object
                if (op != Operation.SHARPEN) run(op, op.first, op.second); // skip SHARPEN (not in the handout)
            }
        } else if (args.length == 1 && args[0].equals("--menu")) { // "--menu" -> interactive console
            menu(new Scanner(System.in));                          // Scanner reading from the keyboard
        } else if (args.length == 1 && args[0].equals("--gui")) {  // "--gui" -> open the Swing window
            MatrixGUI.main(args);                                  // reuse MatrixGUI's own main()
        } else {                                                   // anything else -> show how to use it
            System.err.println("Usage: java Main [--menu | --gui]");
        }
    }
}
