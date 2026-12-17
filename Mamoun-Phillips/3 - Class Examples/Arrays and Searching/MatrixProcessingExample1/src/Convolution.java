/*
 *  Convolution.java  -  slide a small filter over a matrix ("valid" convolution, stride 1)
 *
 *  Output size = (rows - filterRows + 1) x (cols - filterCols + 1)   e.g. 5x5 with 3x3 -> 3x3
 *  Time: O(outputRows * outputCols * filterRows * filterCols)  (four nested loops)
 *
 *  TRACE with A = 1..25 and filter {{0,0,0},{1,1,1},{0,0,0}}:
 *    i=0, j=0: window rows 0..2, cols 0..2 -> only middle row counts -> 6+7+8 = 21
 *    i=0, j=1: window moves one column right -> 7+8+9 = 24
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 */

//  1. Select a 3 × 3 section of the input matrix.
//  2. Multiply each element by the corresponding filter element.
//  3. Add all nine products.
//  4. Store the sum in the output matrix.
//  5. Move the filter one column at a time, then move down to the next row.
public class Convolution {

    /**
     * Inputs: matrix (the big grid) and filter (the small kernel).
     * Returns: a new, smaller matrix of window sums.
     */
    public static int[][] apply(int[][] matrix, int[][] filter) {

        int rows = matrix.length;                                  // number of rows in the input
        int cols = matrix[0].length;                               // number of columns in the input

        int filterRows = filter.length;                            // filter height (3)
        int filterCols = filter[0].length;                         // filter width (3)

        // Output dimensions (valid convolution, stride = 1)
        int outputRows = rows - filterRows + 1;                    // 5 - 3 + 1 = 3 vertical positions
        int outputCols = cols - filterCols + 1;                    // 5 - 3 + 1 = 3 horizontal positions

        int[][] result = new int[outputRows][outputCols];          // one cell per filter position, starts all 0

        // Move the filter vertically
        for (int i = 0; i < outputRows; i++) {                     // i = top row of the window

            // Move the filter horizontally
            for (int j = 0; j < outputCols; j++) {                 // j = left column of the window

                int sum = 0;                                       // total for this window

                // Multiply the filter by the selected
                // 3x3 section of the input matrix.
                for (int m = 0; m < filterRows; m++) {             // m = row inside the filter

                    for (int n = 0; n < filterCols; n++) {         // n = column inside the filter

                        // Corresponding element multiplication
                        sum += matrix[i + m][j + n]                // the matrix cell under filter cell (m, n)
                                * filter[m][n];                    // times the filter weight
                    }
                }

                // Store the sum in the output matrix
                result[i][j] = sum;                                // save the window's total
            }
        }

        return result;                                             // the filtered matrix
    }
}
