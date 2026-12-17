/*
 *  MatrixAddition.java  -  result[i][j] = A[i][j] + B[i][j]
 *  A and B must be the same size.  Time: O(rows * cols) - every cell visited once.
 *  TRACE: A[0][0]=1, B[0][0]=5 -> result[0][0] = 6.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 */
public class MatrixAddition {

    /** Inputs: two same-size matrices.  Returns: a new matrix of their sums. */
    public static int[][] add(int[][] A, int[][] B) {

        int rows = A.length;                                       // number of rows
        int cols = A[0].length;                                    // number of columns (length of row 0)

        int[][] result = new int[rows][cols];                      // new matrix of the same size, all zeros

        for (int i = 0; i < rows; i++) {                           // every row
            for (int j = 0; j < cols; j++) {                       // every column in that row

                // Add corresponding elements
                result[i][j] = A[i][j] + B[i][j];                  // sum of the two cells in the same position
            }
        }

        return result;                                             // A and B are not changed
    }
}
