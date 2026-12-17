/*
 *  CellMultiplication.java  -  cell-by-cell (Hadamard) product: result[i][j] = A[i][j] * B[i][j]
 *  This is NOT normal matrix multiplication. A and B must be the same size.
 *  Time: O(rows * cols).
 *  TRACE: C[0][0]=1, D[0][0]=2 -> 2;  C[0][1]=2, D[0][1]=3 -> 6.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 */
public class CellMultiplication {

    /** Inputs: two same-size matrices.  Returns: a new matrix of matching-cell products. */
    public static int[][] multiply(int[][] A, int[][] B) {

        int rows = A.length;                                       // number of rows
        int cols = A[0].length;                                    // number of columns

        int[][] result = new int[rows][cols];                      // new matrix, all zeros

        for (int i = 0; i < rows; i++) {                           // every row
            for (int j = 0; j < cols; j++) {                       // every column

                // Multiply elements in the same position
                result[i][j] = A[i][j] * B[i][j];                  // product of the two cells
            }
        }

        return result;                                             // the product matrix
    }
}
