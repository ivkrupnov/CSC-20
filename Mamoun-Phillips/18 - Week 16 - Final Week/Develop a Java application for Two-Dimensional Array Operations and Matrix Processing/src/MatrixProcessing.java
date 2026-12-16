/*
 * =====================================================================================
 *  MatrixProcessing.java  -  Week 16 Final: Two-Dimensional Array Operations
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    Holds all of the matrix math for the assignment: add, subtract, cell-by-cell
 *    multiply (Hadamard product), standard matrix multiply, and convolution. It also
 *    turns a matrix into neatly lined-up text for printing.
 *    Every method is "static", so you call it on the class itself, e.g.
 *    MatrixProcessing.addMatrices(a, b). No object has to be created first.
 *    Every method returns a NEW array; the input arrays are never changed.
 *
 *  DATA STRUCTURE
 *    A matrix is an int[][] = an "array of arrays". matrix[i] is row i (an int[]),
 *    and matrix[i][j] is the value in row i, column j.
 *      matrix.length     -> number of rows
 *      matrix[0].length  -> number of columns
 *    A 2-D array fits because a matrix is a grid: we can jump straight to any cell
 *    by its (row, column) index in O(1) time.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/18 - Week 16 - Final Week/Develop a Java application for Two-Dimensional Array Operations and Matrix Processing"
 *    javac -d out src/*.java
 *    java -cp out Main10
 *    java -cp out Main10 --menu
 *    java -cp out Main10 --gui
 *
 *  TIME COMPLEXITY SUMMARY (r = rows, c = columns)
 *    add / subtract / cell-by-cell multiply ....... O(r * c)   (visit each cell once)
 *    matrix multiply (r x n) * (n x c) ............ O(r * n * c)  (three nested loops)
 *    convolution (filter fh x fw) ................. O(outRows * outCols * fh * fw)
 *    formatMatrix ................................. O(r * c)
 * =====================================================================================
 */

/** Matrix operations for the Week 16 assignment. Each result is a new array. */
public class MatrixProcessing {                                   // class that groups all matrix helper methods

    /**
     * Makes sure a matrix is usable: not null, at least 1 row and 1 column, and
     * every row the same length (a "rectangular" matrix).
     * Input: the matrix to check.  Result: nothing if OK, otherwise throws an exception.
     * Time: O(r) - it looks at each row once.
     */
    private static void checkMatrix(int[][] matrix) {            // private = only used inside this class
        // Reject: no array at all, zero rows, a missing first row, or a first row with zero columns.
        if (matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("A matrix needs at least one row and one column."); // stop with an error message
        }
        for (int[] row : matrix) {                                 // enhanced for-loop: "row" takes each int[] row in turn
            if (row == null || row.length != matrix[0].length) {   // a missing row, or a row whose length differs from row 0
                throw new IllegalArgumentException("Each row must have the same number of values."); // jagged arrays are not allowed
            }
        }
    }

    /**
     * Checks both matrices individually, then checks that they have the SAME size.
     * Needed by add, subtract and cell-by-cell multiply, which pair up matching cells.
     * Time: O(rA + rB).
     */
    private static void checkSameSize(int[][] a, int[][] b) {
        checkMatrix(a);                                            // validate matrix A on its own
        checkMatrix(b);                                            // validate matrix B on its own
        if (a.length != b.length || a[0].length != b[0].length) {  // compare row counts and column counts
            throw new IllegalArgumentException("Both matrices must have the same dimensions."); // sizes differ -> cannot pair cells
        }
    }

    /**
     * ADDITION: result[i][j] = a[i][j] + b[i][j] for every cell.
     * Inputs: two matrices of the same size.  Returns: a new matrix of that size.
     * Time: O(r * c) - the nested loops touch each cell exactly once.
     * Trace: a = {{1,2}}, b = {{5,4}}  ->  i=0,j=0: 1+5=6;  i=0,j=1: 2+4=6  ->  {{6,6}}
     */
    // Add the two entries at each row and column.
    public static int[][] addMatrices(int[][] a, int[][] b) {
        checkSameSize(a, b);                                       // both must be the same shape
        int[][] result = new int[a.length][a[0].length];           // new empty matrix (all zeros) with the same rows/cols
        for (int i = 0; i < a.length; i++) {                       // outer loop: i walks through every ROW
            for (int j = 0; j < a[i].length; j++) {                // inner loop: j walks through every COLUMN of row i
                result[i][j] = Math.addExact(a[i][j], b[i][j]);    // add matching cells; addExact throws if the int overflows
            }
        }
        return result;                                             // hand back the new matrix (a and b are unchanged)
    }

    /**
     * SUBTRACTION: result[i][j] = a[i][j] - b[i][j]  (order matters: A minus B).
     * Inputs: two matrices of the same size.  Returns: a new matrix.
     * Time: O(r * c).
     */
    // Subtract B from A in the same order for every pair of cells.
    public static int[][] subtractMatrices(int[][] a, int[][] b) {
        checkSameSize(a, b);                                       // both must be the same shape
        int[][] result = new int[a.length][a[0].length];           // allocate the result grid
        for (int i = 0; i < a.length; i++) {                       // each row
            for (int j = 0; j < a[i].length; j++) {                // each column in that row
                result[i][j] = Math.subtractExact(a[i][j], b[i][j]); // A cell minus B cell; throws on overflow
            }
        }
        return result;                                             // return the difference matrix
    }

    /**
     * CELL-BY-CELL (Hadamard) MULTIPLICATION: result[i][j] = a[i][j] * b[i][j].
     * This is NOT normal matrix multiplication - it just multiplies matching cells.
     * Inputs: two matrices of the same size.  Returns: a new matrix.
     * Time: O(r * c).
     */
    // The Hadamard product keeps one product per pair of matching cells.
    public static int[][] multiplyCellByCell(int[][] a, int[][] b) {
        checkSameSize(a, b);                                       // both must be the same shape
        int[][] result = new int[a.length][a[0].length];           // allocate the result grid
        for (int i = 0; i < a.length; i++) {                       // each row
            for (int j = 0; j < a[i].length; j++) {                // each column
                result[i][j] = Math.multiplyExact(a[i][j], b[i][j]); // multiply the two matching cells; throws on overflow
            }
        }
        return result;                                             // return the product matrix
    }

    /**
     * STANDARD MATRIX MULTIPLICATION: (r x n) times (n x c) gives (r x c).
     * Each result cell = dot product of ROW i of A with COLUMN j of B:
     *     result[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j] + ... + a[i][n-1]*b[n-1][j]
     * Rule: the number of COLUMNS in A must equal the number of ROWS in B.
     * Time: O(r * n * c) because of the three nested loops (i, j, k).
     * Trace (2x2): a={{1,2},{3,4}}, b={{5,6},{7,8}}
     *     result[0][0] = 1*5 + 2*7 = 19 ;  result[0][1] = 1*6 + 2*8 = 22
     *     result[1][0] = 3*5 + 4*7 = 43 ;  result[1][1] = 3*6 + 4*8 = 50
     */
    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        checkMatrix(a);                                            // validate A
        checkMatrix(b);                                            // validate B
        if (a[0].length != b.length) {                             // inner dimensions must match (cols of A == rows of B)
            throw new IllegalArgumentException("The columns of A must match the rows of B.");
        }
        int[][] result = new int[a.length][b[0].length];           // result has A's row count and B's column count
        for (int i = 0; i < a.length; i++) {                       // i = which row of A (and of the result)
            for (int j = 0; j < b[0].length; j++) {                // j = which column of B (and of the result)
                // Pair row i of A with column j of B. Reset the sum for each result cell.
                long sum = 0;                                      // long (64-bit) so the running total does not overflow early
                for (int k = 0; k < a[i].length; k++) {            // k walks across row i of A and down column j of B
                    sum = Math.addExact(sum, (long) a[i][k] * b[k][j]); // add one product to the running dot product
                }
                result[i][j] = Math.toIntExact(sum);               // store as int; throws if the total does not fit in an int
            }
        }
        return result;                                             // return the r x c product
    }

    /**
     * CONVOLUTION ("valid" mode, no padding, stride 1).
     * Slide the small filter over the big matrix one cell at a time. At each position,
     * multiply each filter cell by the matrix cell under it and add them all up.
     * Output size = (matrixRows - filterRows + 1) x (matrixCols - filterCols + 1).
     *   e.g. 5x5 matrix with a 3x3 filter -> 3x3 output.
     * Time: O(outRows * outCols * filterRows * filterCols) - four nested loops.
     * Trace: filter {{0,0,0},{1,1,1},{0,0,0}} on the 1..25 matrix, window at (0,0):
     *     only the middle filter row is 1, so result[0][0] = 6 + 7 + 8 = 21.
     */
    public static int[][] convolution(int[][] matrix, int[][] filter) {
        checkMatrix(matrix);                                       // validate the input matrix
        checkMatrix(filter);                                       // validate the filter (kernel)
        int rows = matrix.length - filter.length + 1;              // how many vertical positions the filter can sit in
        int cols = matrix[0].length - filter[0].length + 1;        // how many horizontal positions the filter can sit in
        if (rows < 1 || cols < 1) {                                // the filter is bigger than the matrix
            throw new IllegalArgumentException("The filter must fit inside the input matrix.");
        }
        int[][] result = new int[rows][cols];                      // one output cell per filter position
        // Slide one cell at a time, using only windows fully inside the matrix.
        for (int i = 0; i < rows; i++) {                           // i = top row of the current window
            for (int j = 0; j < cols; j++) {                       // j = left column of the current window
                long sum = 0;                                      // running total for this window
                // Match the filter entries in the orientation shown in the handout.
                for (int m = 0; m < filter.length; m++) {          // m = row inside the filter
                    for (int n = 0; n < filter[m].length; n++) {   // n = column inside the filter
                        sum = Math.addExact(sum, (long) matrix[i + m][j + n] * filter[m][n]); // matrix cell under filter cell (m,n)
                    }
                }
                result[i][j] = Math.toIntExact(sum);               // save the window total (throws if too big for int)
            }
        }
        return result;                                             // return the filtered (smaller) matrix
    }

    /**
     * Builds a String that shows the matrix as a lined-up grid, e.g.
     *      1   2   3
     *     10  11  12
     * Every cell is padded to the width of the longest number so columns line up.
     * Input: the matrix.  Returns: the text (rows separated by '\n').
     * Time: O(r * c) - two passes over the cells.
     */
    // Use one width for all cells so that negative and multi-digit values line up.
    public static String formatMatrix(int[][] matrix) {
        checkMatrix(matrix);                                       // validate before reading cells
        int width = 1;                                             // widest number seen so far (in characters)
        for (int[] row : matrix) {                                 // pass 1: every row ...
            for (int value : row) {                                // ... and every value in that row
                width = Math.max(width, Integer.toString(value).length()); // keep the larger width ("-12" is 3 chars)
            }
        }
        StringBuilder output = new StringBuilder();                // StringBuilder: efficient way to build a long string piece by piece
        for (int i = 0; i < matrix.length; i++) {                  // pass 2: each row
            if (i > 0) output.append('\n');                        // new line before every row except the first
            for (int j = 0; j < matrix[i].length; j++) {           // each column
                if (j > 0) output.append("  ");                    // two spaces between columns
                String cell = Integer.toString(matrix[i][j]);      // the number as text
                output.append(" ".repeat(width - cell.length())).append(cell); // left-pad with spaces, then the number
            }
        }
        return output.toString();                                  // convert the builder into a normal String
    }

    /** Prints the matrix to the console using formatMatrix. Time: O(r * c). */
    public static void printMatrix(int[][] matrix) {
        System.out.println(formatMatrix(matrix));                  // format, then print with a newline at the end
    }
}
