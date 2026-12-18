/*
 * Convolution - slides a small filter over a matrix (no padding, stride 1).
 * Each output cell = sum of (matrix cell * filter cell) for one window.
 * Output size = (rows - filterRows + 1) x (cols - filterCols + 1): 5x5 with a 3x3 filter gives 3x3. No main() here: run Main9.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *   javac -d out src/*.java
 *   java -cp out Main9
 */

//  1. Select a 3 × 3 section of the input matrix.
//  2. Multiply each element by the corresponding filter element.
//  3. Add all nine products.
//  4. Store the sum in the output matrix.
//  5. Move the filter one column at a time, then move down to the next row.
public class Convolution {

    // Returns a new, smaller matrix of window sums.
    public static int[][] apply(int[][] matrix, int[][] filter) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int filterRows = filter.length;
        int filterCols = filter[0].length;

        // Output dimensions (valid convolution, stride = 1)
        int outputRows = rows - filterRows + 1;                // 5 - 3 + 1 = 3
        int outputCols = cols - filterCols + 1;

        int[][] result = new int[outputRows][outputCols];

        // Move the filter vertically
        for (int i = 0; i < outputRows; i++) {                 // top row of the window

            // Move the filter horizontally
            for (int j = 0; j < outputCols; j++) {             // left column of the window

                int sum = 0;

                // Multiply the filter by the selected
                // 3x3 section of the input matrix.
                for (int m = 0; m < filterRows; m++) {

                    for (int n = 0; n < filterCols; n++) {

                        // Corresponding element multiplication
                        sum += matrix[i + m][j + n]            // matrix cell under filter cell (m, n)
                                * filter[m][n];                    // times the filter weight
                    }
                }

                // Store the sum in the output matrix
                result[i][j] = sum;
            }
        }

        return result;
    }
}
