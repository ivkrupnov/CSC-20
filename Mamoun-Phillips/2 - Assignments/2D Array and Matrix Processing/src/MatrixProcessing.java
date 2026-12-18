/*
 * MatrixProcessing - all the matrix math for the Week 16 assignment, as static methods.
 * add, subtract, cell-by-cell multiply, matrix multiply and convolution each return a NEW matrix.
 * Math.addExact / multiplyExact throw an error on int overflow instead of giving a wrong answer.
 * No main() here: run Main10.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/2D Array and Matrix Processing"
 *   javac -d out src/*.java
 *   java -cp out Main10
 *   java -cp out Main10 --menu
 *   java -cp out Main10 --gui
 */

/** Matrix operations for the Week 16 assignment. Each result is a new array. */
public class MatrixProcessing {

    // Throws if the matrix is null, empty, or has rows of different lengths.
    private static void checkMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("A matrix needs at least one row and one column.");
        }
        for (int[] row : matrix) {                             // each row in turn
            if (row == null || row.length != matrix[0].length) {
                throw new IllegalArgumentException("Each row must have the same number of values.");
            }
        }
    }

    // Throws unless both matrices are valid and the same size.
    private static void checkSameSize(int[][] a, int[][] b) {
        checkMatrix(a);
        checkMatrix(b);
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("Both matrices must have the same dimensions.");
        }
    }

    // Addition: result[i][j] = a[i][j] + b[i][j]. O(r*c).
    // Add the two entries at each row and column.
    public static int[][] addMatrices(int[][] a, int[][] b) {
        checkSameSize(a, b);
        int[][] result = new int[a.length][a[0].length];       // new matrix of zeros, same size
        for (int i = 0; i < a.length; i++) {                   // each row
            for (int j = 0; j < a[i].length; j++) {            // each column
                result[i][j] = Math.addExact(a[i][j], b[i][j]);  // addExact throws on overflow
            }
        }
        return result;
    }

    // Subtraction: result[i][j] = a[i][j] - b[i][j] (A minus B). O(r*c).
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

    // Cell-by-cell (Hadamard) product: multiplies matching cells. NOT matrix multiplication. O(r*c).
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

    // Matrix multiplication: (r x n) * (n x c) = r x c; columns of A must equal rows of B.
    // result[i][j] = row i of A times column j of B, added up (a dot product). O(r*n*c).
    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        checkMatrix(a);
        checkMatrix(b);
        if (a[0].length != b.length) {                         // columns of A must equal rows of B
            throw new IllegalArgumentException("The columns of A must match the rows of B.");
        }
        int[][] result = new int[a.length][b[0].length];       // rows of A x columns of B
        for (int i = 0; i < a.length; i++) {                   // row of A
            for (int j = 0; j < b[0].length; j++) {            // column of B
                // Pair row i of A with column j of B. Reset the sum for each result cell.
                long sum = 0;                                  // long, so the total doesn't overflow early
                for (int k = 0; k < a[i].length; k++) {
                    sum = Math.addExact(sum, (long) a[i][k] * b[k][j]);
                }
                result[i][j] = Math.toIntExact(sum);           // back to int (throws if too big)
            }
        }
        return result;
    }

    // Convolution (no padding, stride 1): slide the filter over the matrix; each output cell is the
    // sum of filter cell * matrix cell under it. A 5x5 matrix with a 3x3 filter gives 3x3.
    public static int[][] convolution(int[][] matrix, int[][] filter) {
        checkMatrix(matrix);
        checkMatrix(filter);
        int rows = matrix.length - filter.length + 1;          // how many positions the filter fits down
        int cols = matrix[0].length - filter[0].length + 1;    // ...and across
        if (rows < 1 || cols < 1) {                            // filter bigger than the matrix
            throw new IllegalArgumentException("The filter must fit inside the input matrix.");
        }
        int[][] result = new int[rows][cols];
        // Slide one cell at a time, using only windows fully inside the matrix.
        for (int i = 0; i < rows; i++) {                       // top row of the window
            for (int j = 0; j < cols; j++) {                   // left column of the window
                long sum = 0;
                // Match the filter entries in the orientation shown in the handout.
                for (int m = 0; m < filter.length; m++) {
                    for (int n = 0; n < filter[m].length; n++) {
                        sum = Math.addExact(sum, (long) matrix[i + m][j + n] * filter[m][n]);  // matrix cell under filter cell (m, n)
                    }
                }
                result[i][j] = Math.toIntExact(sum);
            }
        }
        return result;
    }

    // Returns the matrix as lined-up text: every number padded to the width of the widest one.
    // Use one width for all cells so that negative and multi-digit values line up.
    public static String formatMatrix(int[][] matrix) {
        checkMatrix(matrix);
        int width = 1;
        for (int[] row : matrix) {                             // pass 1: find the widest number
            for (int value : row) {
                width = Math.max(width, Integer.toString(value).length());
            }
        }
        StringBuilder output = new StringBuilder();            // builds a long string efficiently
        for (int i = 0; i < matrix.length; i++) {              // pass 2: write each row
            if (i > 0) output.append('\n');
            for (int j = 0; j < matrix[i].length; j++) {
                if (j > 0) output.append("  ");
                String cell = Integer.toString(matrix[i][j]);
                output.append(" ".repeat(width - cell.length())).append(cell);  // pad on the left so the columns line up
            }
        }
        return output.toString();
    }

    /** Prints the matrix to the console using formatMatrix. Time: O(r * c). */
    public static void printMatrix(int[][] matrix) {
        System.out.println(formatMatrix(matrix));
    }
}
