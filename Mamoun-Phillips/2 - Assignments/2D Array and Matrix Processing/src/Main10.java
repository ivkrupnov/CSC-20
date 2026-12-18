/*
 * Main10 - Week 16 final: 2-D array operations and matrix processing (start here).
 * No arguments: prints the five handout examples (add, subtract, cell product, matrix product,
 * convolution). --menu: a console menu for typing your own matrices. --gui: the Swing calculator.
 * The math itself is in MatrixProcessing.java.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/2D Array and Matrix Processing"
 *   javac -d out src/*.java
 *   java -cp out Main10
 *   java -cp out Main10 --menu
 *   java -cp out Main10 --gui
 */

import java.util.Scanner;

public class Main10 {
    // The handout uses the same 5 x 5 inputs for addition and subtraction.
    private static final int[][] A = {                         // 5 x 5 example (int[][] = 2-D array)
        { 1,  2,  3,  4,  5},
        { 6,  7,  8,  9, 10},
        {11, 12, 13, 14, 15},
        {16, 17, 18, 19, 20},
        {21, 22, 23, 24, 25}
    };
    private static final int[][] B = {                         // second 5 x 5 example
        { 5,  4,  3,  2,  1},
        {10,  9,  8,  7,  6},
        {15, 14, 13, 12, 11},
        {20, 19, 18, 17, 16},
        {25, 24, 23, 22, 21}
    };

    // Both the console and the Swing window use these examples and the same math.
    // An enum is a class with a fixed set of objects; each constant below calls the constructor once.
    enum Operation {
        ADD("Addition", A, B),
        SUBTRACT("Subtraction", A, B),
        CELL_PRODUCT("Cell-by-cell multiplication",            // multiplies matching cells of two 3 x 3 matrices
                new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][] {{2, 3, 4}, {5, 6, 7}, {8, 9, 10}}),
        MATRIX_PRODUCT("Matrix multiplication",                // (3 x 4) * (4 x 5) = 3 x 5
                new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 1, 2, 3}},
                new int[][] {{1, 2, 3, 4, 5}, {2, 3, 4, 5, 6},
                             {3, 4, 5, 6, 7}, {4, 5, 6, 7, 8}}),
        CONVOLUTION("Convolution", A, new int[][] {{0, 0, 0}, {1, 1, 1}, {0, 0, 0}}),  // filter that adds up the middle row
        SHARPEN("Sharpening filter", A, new int[][] {{0, -1, 0}, {-1, 5, -1}, {0, -1, 0}});  // sharpen filter (menu and GUI only)

        final String title;                                    // each operation object stores a title and two example matrices
        final int[][] first;
        final int[][] second;

        /** Constructor: stores the three values inside the new enum object. */
        Operation(String title, int[][] first, int[][] second) {
            this.title = title;
            this.first = first;
            this.second = second;
        }

        /** Label for the second input: "Filter" for convolution-type operations, else "Matrix B". O(1). */
        String secondLabel() {
            return this == CONVOLUTION || this == SHARPEN ? "Filter" : "Matrix B";  // ternary: condition ? ifTrue : ifFalse
        }

        // Runs the math for this operation and returns the result.
        int[][] calculate(int[][] a, int[][] b) {
            switch (this) {                                    // pick the branch for this enum object
                case ADD:            return MatrixProcessing.addMatrices(a, b);
                case SUBTRACT:       return MatrixProcessing.subtractMatrices(a, b);
                case CELL_PRODUCT:   return MatrixProcessing.multiplyCellByCell(a, b);
                case MATRIX_PRODUCT: return MatrixProcessing.multiplyMatrices(a, b);
                case CONVOLUTION:                              // no break: falls through to SHARPEN
                case SHARPEN:        return MatrixProcessing.convolution(a, b);
                default: throw new IllegalStateException("Unknown operation.");
            }
        }

        /** What gets printed when the object is shown as text (e.g. in the menu or GUI drop-down). */
        @Override
        public String toString() {
            return title;                                      // show "Addition", not "ADD"
        }
    }

    /** Returns the size as text, e.g. "5 x 5". O(1). */
    static String size(int[][] matrix) {
        return matrix.length + " x " + matrix[0].length;
    }

    /** Prints a heading like "Matrix A (5 x 5)" followed by the matrix. O(r*c). */
    private static void display(String label, int[][] matrix) {
        System.out.println(label + " (" + size(matrix) + ")");
        MatrixProcessing.printMatrix(matrix);
    }

    /** Calculates one operation and prints A, B (or filter) and the result. */
    private static void run(Operation op, int[][] a, int[][] b) {
        int[][] result = op.calculate(a, b);                   // calculate first, so errors show before any printing
        System.out.println("\n" + (op.ordinal() + 1) + ". " + op.title);  // ordinal() starts at 0
        display("Matrix A", a);
        display(op.secondLabel(), b);
        display("Result", result);
    }

    // Turns typed text into a matrix: one line per row, numbers separated by spaces.
    // The number of lines and the length of each line determine the dimensions.
    static int[][] parseMatrix(String text) {
        if (text.isBlank()) throw new IllegalArgumentException("Enter at least one row.");
        String[] rows = text.strip().split("\\R");             // split into lines (\\R = any line break)
        int[][] matrix = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            String[] cells = rows[i].strip().split("\\s+");    // split on spaces
            if (i > 0 && cells.length != matrix[0].length) {   // every row must be as long as row 0
                throw new IllegalArgumentException("Row " + (i + 1) + " needs "
                        + matrix[0].length + " values.");
            }
            matrix[i] = new int[cells.length];
            for (int j = 0; j < cells.length; j++) {
                try {
                    matrix[i][j] = Integer.parseInt(cells[j]);  // "42" -> 42
                } catch (NumberFormatException ex) {           // not a whole number, e.g. "abc"
                    throw new IllegalArgumentException("Enter an integer in row " + (i + 1)
                            + ", column " + (j + 1) + ".");
                }
            }
        }
        return matrix;
    }

    // Reads lines until a blank one. Pressing Enter right away uses the example matrix.
    private static int[][] readMatrix(Scanner input, String name, int[][] example) {
        System.out.println(name + " (press Enter for the " + size(example) + " example)");
        StringBuilder rows = new StringBuilder();
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.isBlank()) break;                         // a blank line ends the matrix
            rows.append(line).append('\n');
        }
        return rows.length() == 0 ? example : parseMatrix(rows.toString());  // nothing typed: use the example
    }

    /** Console menu loop: show choices, read a number, run that operation, repeat until 0. */
    private static void menu(Scanner input) {
        Operation[] options = Operation.values();              // all six operations, in order
        while (true) {
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.print("Choose an operation, or 0 to exit > ");
            if (!input.hasNextLine()) return;                  // input ended (Ctrl+D)
            String choice = input.nextLine().strip();
            if (choice.equals("0")) return;                    // 0 = exit
            if (!choice.matches("[1-6]")) {                    // regex: one digit from 1 to 6
                System.out.println("Choose a number from 0 to 6.");
                continue;
            }
            Operation op = options[Integer.parseInt(choice) - 1];  // "1" -> index 0 -> ADD
            System.out.println("Enter one row per line. Separate integers with spaces. End with a blank line.");
            try {
                int[][] a = readMatrix(input, "Matrix A", op.first);  // Enter = use the example
                int[][] b = readMatrix(input, op.secondLabel(), op.second);
                run(op, a, b);
            } catch (IllegalArgumentException ex) {            // wrong size or not a number
                System.out.println(ex.getMessage());
            } catch (ArithmeticException ex) {                 // int overflow (addExact / multiplyExact)
                System.out.println("The calculation overflowed. Try smaller integers.");
            }
            System.out.println();
        }
    }

    /** Program entry point. args = words typed after "java Main10" on the command line. */
    public static void main(String[] args) {
        if (args.length == 0) {                                // no arguments: print the handout examples
            for (Operation op : Operation.values()) {
                if (op != Operation.SHARPEN) run(op, op.first, op.second);  // SHARPEN is not in the handout
            }
        } else if (args.length == 1 && args[0].equals("--menu")) {  // --menu: console menu
            menu(new Scanner(System.in));
        } else if (args.length == 1 && args[0].equals("--gui")) {  // --gui: open the window
            MatrixGUI.main(args);
        } else {                                               // anything else: show usage
            System.err.println("Usage: java Main10 [--menu | --gui]");
        }
    }
}
