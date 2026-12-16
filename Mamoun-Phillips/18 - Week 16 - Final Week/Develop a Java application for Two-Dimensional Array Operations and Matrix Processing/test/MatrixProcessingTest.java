/*
 * =====================================================================================
 *  MatrixProcessingTest.java  -  simple tests for the Week 16 matrix project
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    Runs every handout example and compares it with the expected answer, checks that
 *    no method changes its inputs, and checks that bad input throws the right error.
 *    If everything is correct it prints "All matrix tests passed."
 *    It does not use JUnit - it is a plain main() that throws AssertionError on failure.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/18 - Week 16 - Final Week/Develop a Java application for Two-Dimensional Array Operations and Matrix Processing"
 *    javac -d out src/*.java test/*.java
 *    java -cp out MatrixProcessingTest
 * =====================================================================================
 */
import java.util.Arrays;                                           // Arrays.deepEquals / deepToString work on 2-D arrays

public class MatrixProcessingTest {

    /** Fails the test if the two matrices are not exactly equal (same size and same values). */
    private static void check(int[][] expected, int[][] actual) {
        if (!Arrays.deepEquals(expected, actual)) {                // deepEquals compares every row and every cell
            throw new AssertionError("Expected " + Arrays.deepToString(expected)
                    + ", got " + Arrays.deepToString(actual));      // show both matrices in the error
        }
    }

    /** Runs one Operation on its example inputs, checks the answer, and checks inputs were not changed. */
    private static void example(Main10.Operation op, int[][] expected) {
        int[][] a = op.first;                                      // the example's first matrix
        int[][] b = op.second;                                     // the example's second matrix / filter
        String before = Arrays.deepToString(a) + Arrays.deepToString(b); // snapshot of the inputs as text
        int[][] result = op.calculate(a, b);                       // run the operation
        check(expected, result);                                   // is the answer right?
        result[0][0]++;                                            // change the result; if it shared rows with a or b, they would change too
        if (!before.equals(Arrays.deepToString(a) + Arrays.deepToString(b))) { // compare inputs to the snapshot
            throw new AssertionError(op + " changed an input or reused an input row.");
        }
    }

    /** Passes only if running "task" throws an exception of the given type. */
    private static void expectError(Class<? extends RuntimeException> type, Runnable task) {
        try {
            task.run();                                            // run the code that should fail
        } catch (RuntimeException e) {
            if (type.isInstance(e)) return;                        // the right kind of error -> test passes
            throw e;                                               // a different error -> let it surface
        }
        throw new AssertionError("Expected " + type.getSimpleName()); // no error at all -> test fails
    }

    public static void main(String[] args) {
        example(Main10.Operation.ADD, new int[][] {                  // A + B: every row adds up to a constant
            {6, 6, 6, 6, 6}, {16, 16, 16, 16, 16}, {26, 26, 26, 26, 26},
            {36, 36, 36, 36, 36}, {46, 46, 46, 46, 46}
        });
        example(Main10.Operation.SUBTRACT, new int[][] {             // A - B
            {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4},
            {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4}
        });
        example(Main10.Operation.CELL_PRODUCT, new int[][] {         // cell-by-cell: 1*2=2, 2*3=6, 3*4=12 ...
            {2, 6, 12}, {20, 30, 42}, {56, 72, 90}
        });
        example(Main10.Operation.MATRIX_PRODUCT, new int[][] {       // (3x4)*(4x5): first cell 1*1+2*2+3*3+4*4 = 30
            {30, 40, 50, 60, 70}, {70, 96, 122, 148, 174}, {29, 44, 59, 74, 89}
        });
        example(Main10.Operation.CONVOLUTION, new int[][] {          // middle-row filter: 6+7+8 = 21 ...
            {21, 24, 27}, {36, 39, 42}, {51, 54, 57}
        });
        example(Main10.Operation.SHARPEN, new int[][] {              // sharpen: 5*7 - 2 - 6 - 8 - 12 = 7 ...
            {7, 8, 9}, {12, 13, 14}, {17, 18, 19}
        });

        // An asymmetric filter detects a reversed window or a flipped filter.
        int[][] a = Main10.parseMatrix("1 2 3\n4 5 6");              // 2 x 3 matrix from text
        int[][] filter = {{1, -1}};                                // 1 x 2 filter: left minus right
        check(new int[][] {{-1, -1}, {-1, -1}}, MatrixProcessing.convolution(a, filter)); // 1-2, 2-3, 4-5, 5-6
        check(a, Main10.parseMatrix(MatrixProcessing.formatMatrix(a))); // format then parse gives back the same matrix
        expectError(IllegalArgumentException.class, () -> Main10.parseMatrix("1 2\n3"));             // uneven rows
        expectError(IllegalArgumentException.class, () -> Main10.parseMatrix("1 x"));                // "x" is not a number
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.addMatrices(a, filter)); // different sizes
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.multiplyMatrices(a, a)); // 2x3 * 2x3 not allowed
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.convolution(filter, a)); // filter bigger than matrix
        int[][] max = {{Integer.MAX_VALUE}};                       // largest possible int
        expectError(ArithmeticException.class, () -> MatrixProcessing.addMatrices(max, max));       // MAX + MAX overflows
        System.out.println("All matrix tests passed.");            // only reached if every check passed
    }
}
