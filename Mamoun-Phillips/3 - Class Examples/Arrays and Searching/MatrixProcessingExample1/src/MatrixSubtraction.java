/*
 *  MatrixSubtraction.java  -  result[i][j] = A[i][j] - B[i][j]   (order matters: A minus B)
 *  A and B must be the same size.  Time: O(rows * cols).
 *  TRACE: A[0][0]=1, B[0][0]=5 -> result[0][0] = -4.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 */
public class MatrixSubtraction {

    /** Inputs: two same-size matrices.  Returns: a new matrix of A minus B. */
    public static int[][] subtract(int[][] A, int[][] B) {

        int rows = A.length;                                       // number of rows
        int cols = A[0].length;                                    // number of columns

        int[][] result = new int[rows][cols];                      // new matrix, all zeros

        for (int i = 0; i < rows; i++) {                           // every row
            for (int j = 0; j < cols; j++) {                       // every column

                // Subtract corresponding elements
                result[i][j] = A[i][j] - B[i][j];                  // difference of the two cells
            }
        }

        return result;                                             // the difference matrix
    }
}
