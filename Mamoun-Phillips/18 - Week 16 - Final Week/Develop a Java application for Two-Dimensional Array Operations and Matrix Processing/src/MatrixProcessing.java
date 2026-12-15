/** Matrix operations for the Week 16 assignment. Each result is a new array. */
public class MatrixProcessing {
    private static void checkMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("A matrix needs at least one row and one column.");
        }
        for (int[] row : matrix) {
            if (row == null || row.length != matrix[0].length) {
                throw new IllegalArgumentException("Each row must have the same number of values.");
            }
        }
    }

    private static void checkSameSize(int[][] a, int[][] b) {
        checkMatrix(a);
        checkMatrix(b);
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("Both matrices must have the same dimensions.");
        }
    }

    // Add the two entries at each row and column.
    public static int[][] addMatrices(int[][] a, int[][] b) {
        checkSameSize(a, b);
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = Math.addExact(a[i][j], b[i][j]);
            }
        }
        return result;
    }

    // Subtract B from A in the same order for every pair of cells.
    public static int[][] subtractMatrices(int[][] a, int[][] b) {
        checkSameSize(a, b);
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = Math.subtractExact(a[i][j], b[i][j]);
            }
        }
        return result;
    }

    // The Hadamard product keeps one product per pair of matching cells.
    public static int[][] multiplyCellByCell(int[][] a, int[][] b) {
        checkSameSize(a, b);
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = Math.multiplyExact(a[i][j], b[i][j]);
            }
        }
        return result;
    }

    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        checkMatrix(a);
        checkMatrix(b);
        if (a[0].length != b.length) {
            throw new IllegalArgumentException("The columns of A must match the rows of B.");
        }
        int[][] result = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                // Pair row i of A with column j of B. Reset the sum for each result cell.
                long sum = 0;
                for (int k = 0; k < a[i].length; k++) {
                    sum = Math.addExact(sum, (long) a[i][k] * b[k][j]);
                }
                result[i][j] = Math.toIntExact(sum);
            }
        }
        return result;
    }

    public static int[][] convolution(int[][] matrix, int[][] filter) {
        checkMatrix(matrix);
        checkMatrix(filter);
        int rows = matrix.length - filter.length + 1;
        int cols = matrix[0].length - filter[0].length + 1;
        if (rows < 1 || cols < 1) {
            throw new IllegalArgumentException("The filter must fit inside the input matrix.");
        }
        int[][] result = new int[rows][cols];
        // Slide one cell at a time, using only windows fully inside the matrix.
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                long sum = 0;
                // Match the filter entries in the orientation shown in the handout.
                for (int m = 0; m < filter.length; m++) {
                    for (int n = 0; n < filter[m].length; n++) {
                        sum = Math.addExact(sum, (long) matrix[i + m][j + n] * filter[m][n]);
                    }
                }
                result[i][j] = Math.toIntExact(sum);
            }
        }
        return result;
    }

    // Use one width for all cells so that negative and multi-digit values line up.
    public static String formatMatrix(int[][] matrix) {
        checkMatrix(matrix);
        int width = 1;
        for (int[] row : matrix) {
            for (int value : row) {
                width = Math.max(width, Integer.toString(value).length());
            }
        }
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < matrix.length; i++) {
            if (i > 0) output.append('\n');
            for (int j = 0; j < matrix[i].length; j++) {
                if (j > 0) output.append("  ");
                String cell = Integer.toString(matrix[i][j]);
                output.append(" ".repeat(width - cell.length())).append(cell);
            }
        }
        return output.toString();
    }

    public static void printMatrix(int[][] matrix) {
        System.out.println(formatMatrix(matrix));
    }
}
