import java.util.Arrays;

public class MatrixProcessingTest {
    private static void check(int[][] expected, int[][] actual) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError("Expected " + Arrays.deepToString(expected)
                    + ", got " + Arrays.deepToString(actual));
        }
    }

    private static void example(Main.Operation op, int[][] expected) {
        int[][] a = op.first;
        int[][] b = op.second;
        String before = Arrays.deepToString(a) + Arrays.deepToString(b);
        int[][] result = op.calculate(a, b);
        check(expected, result);
        result[0][0]++;
        if (!before.equals(Arrays.deepToString(a) + Arrays.deepToString(b))) {
            throw new AssertionError(op + " changed an input or reused an input row.");
        }
    }

    private static void expectError(Class<? extends RuntimeException> type, Runnable task) {
        try {
            task.run();
        } catch (RuntimeException e) {
            if (type.isInstance(e)) return;
            throw e;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }

    public static void main(String[] args) {
        example(Main.Operation.ADD, new int[][] {
            {6, 6, 6, 6, 6}, {16, 16, 16, 16, 16}, {26, 26, 26, 26, 26},
            {36, 36, 36, 36, 36}, {46, 46, 46, 46, 46}
        });
        example(Main.Operation.SUBTRACT, new int[][] {
            {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4},
            {-4, -2, 0, 2, 4}, {-4, -2, 0, 2, 4}
        });
        example(Main.Operation.CELL_PRODUCT, new int[][] {
            {2, 6, 12}, {20, 30, 42}, {56, 72, 90}
        });
        example(Main.Operation.MATRIX_PRODUCT, new int[][] {
            {30, 40, 50, 60, 70}, {70, 96, 122, 148, 174}, {29, 44, 59, 74, 89}
        });
        example(Main.Operation.CONVOLUTION, new int[][] {
            {21, 24, 27}, {36, 39, 42}, {51, 54, 57}
        });
        example(Main.Operation.SHARPEN, new int[][] {
            {7, 8, 9}, {12, 13, 14}, {17, 18, 19}
        });

        // An asymmetric filter detects a reversed window or a flipped filter.
        int[][] a = Main.parseMatrix("1 2 3\n4 5 6");
        int[][] filter = {{1, -1}};
        check(new int[][] {{-1, -1}, {-1, -1}}, MatrixProcessing.convolution(a, filter));
        check(a, Main.parseMatrix(MatrixProcessing.formatMatrix(a)));
        expectError(IllegalArgumentException.class, () -> Main.parseMatrix("1 2\n3"));
        expectError(IllegalArgumentException.class, () -> Main.parseMatrix("1 x"));
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.addMatrices(a, filter));
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.multiplyMatrices(a, a));
        expectError(IllegalArgumentException.class, () -> MatrixProcessing.convolution(filter, a));
        int[][] max = {{Integer.MAX_VALUE}};
        expectError(ArithmeticException.class, () -> MatrixProcessing.addMatrices(max, max));
        System.out.println("All matrix tests passed.");
    }
}
