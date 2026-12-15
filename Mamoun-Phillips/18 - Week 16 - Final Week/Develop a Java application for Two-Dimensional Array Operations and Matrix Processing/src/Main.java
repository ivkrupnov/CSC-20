import java.util.Scanner;

public class Main {
    // The handout uses the same 5 x 5 inputs for addition and subtraction.
    private static final int[][] A = {
        { 1,  2,  3,  4,  5},
        { 6,  7,  8,  9, 10},
        {11, 12, 13, 14, 15},
        {16, 17, 18, 19, 20},
        {21, 22, 23, 24, 25}
    };
    private static final int[][] B = {
        { 5,  4,  3,  2,  1},
        {10,  9,  8,  7,  6},
        {15, 14, 13, 12, 11},
        {20, 19, 18, 17, 16},
        {25, 24, 23, 22, 21}
    };

    // Both the console and the Swing window use these examples and the same math.
    enum Operation {
        ADD("Addition", A, B),
        SUBTRACT("Subtraction", A, B),
        CELL_PRODUCT("Cell-by-cell multiplication",
                new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][] {{2, 3, 4}, {5, 6, 7}, {8, 9, 10}}),
        MATRIX_PRODUCT("Matrix multiplication",
                new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 1, 2, 3}},
                new int[][] {{1, 2, 3, 4, 5}, {2, 3, 4, 5, 6},
                             {3, 4, 5, 6, 7}, {4, 5, 6, 7, 8}}),
        CONVOLUTION("Convolution", A, new int[][] {{0, 0, 0}, {1, 1, 1}, {0, 0, 0}}),
        SHARPEN("Sharpening filter", A, new int[][] {{0, -1, 0}, {-1, 5, -1}, {0, -1, 0}});

        final String title;
        final int[][] first;
        final int[][] second;

        Operation(String title, int[][] first, int[][] second) {
            this.title = title;
            this.first = first;
            this.second = second;
        }

        String secondLabel() {
            return this == CONVOLUTION || this == SHARPEN ? "Filter" : "Matrix B";
        }

        int[][] calculate(int[][] a, int[][] b) {
            switch (this) {
                case ADD:            return MatrixProcessing.addMatrices(a, b);
                case SUBTRACT:       return MatrixProcessing.subtractMatrices(a, b);
                case CELL_PRODUCT:   return MatrixProcessing.multiplyCellByCell(a, b);
                case MATRIX_PRODUCT: return MatrixProcessing.multiplyMatrices(a, b);
                case CONVOLUTION:
                case SHARPEN:        return MatrixProcessing.convolution(a, b);
                default: throw new IllegalStateException("Unknown operation.");
            }
        }

        @Override
        public String toString() {
            return title;
        }
    }

    static String size(int[][] matrix) {
        return matrix.length + " x " + matrix[0].length;
    }

    private static void display(String label, int[][] matrix) {
        System.out.println(label + " (" + size(matrix) + ")");
        MatrixProcessing.printMatrix(matrix);
    }

    private static void run(Operation op, int[][] a, int[][] b) {
        int[][] result = op.calculate(a, b);
        System.out.println("\n" + (op.ordinal() + 1) + ". " + op.title);
        display("Matrix A", a);
        display(op.secondLabel(), b);
        display("Result", result);
    }

    // The number of lines and the length of each line determine the dimensions.
    static int[][] parseMatrix(String text) {
        if (text.isBlank()) throw new IllegalArgumentException("Enter at least one row.");
        String[] rows = text.strip().split("\\R");
        int[][] matrix = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            String[] cells = rows[i].strip().split("\\s+");
            if (i > 0 && cells.length != matrix[0].length) {
                throw new IllegalArgumentException("Row " + (i + 1) + " needs "
                        + matrix[0].length + " values.");
            }
            matrix[i] = new int[cells.length];
            for (int j = 0; j < cells.length; j++) {
                try {
                    matrix[i][j] = Integer.parseInt(cells[j]);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Enter an integer in row " + (i + 1)
                            + ", column " + (j + 1) + ".");
                }
            }
        }
        return matrix;
    }

    private static int[][] readMatrix(Scanner input, String name, int[][] example) {
        System.out.println(name + " (press Enter for the " + size(example) + " example)");
        StringBuilder rows = new StringBuilder();
        while (input.hasNextLine()) {
            String line = input.nextLine();
            if (line.isBlank()) break;
            rows.append(line).append('\n');
        }
        return rows.length() == 0 ? example : parseMatrix(rows.toString());
    }

    private static void menu(Scanner input) {
        Operation[] options = Operation.values();
        while (true) {
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.print("Choose an operation, or 0 to exit > ");
            if (!input.hasNextLine()) return;
            String choice = input.nextLine().strip();
            if (choice.equals("0")) return;
            if (!choice.matches("[1-6]")) {
                System.out.println("Choose a number from 0 to 6.");
                continue;
            }
            Operation op = options[Integer.parseInt(choice) - 1];
            System.out.println("Enter one row per line. Separate integers with spaces. End with a blank line.");
            try {
                int[][] a = readMatrix(input, "Matrix A", op.first);
                int[][] b = readMatrix(input, op.secondLabel(), op.second);
                run(op, a, b);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            } catch (ArithmeticException ex) {
                System.out.println("The calculation overflowed. Try smaller integers.");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            for (Operation op : Operation.values()) {
                if (op != Operation.SHARPEN) run(op, op.first, op.second);
            }
        } else if (args.length == 1 && args[0].equals("--menu")) {
            menu(new Scanner(System.in));
        } else if (args.length == 1 && args[0].equals("--gui")) {
            MatrixGUI.main(args);
        } else {
            System.err.println("Usage: java Main [--menu | --gui]");
        }
    }
}
