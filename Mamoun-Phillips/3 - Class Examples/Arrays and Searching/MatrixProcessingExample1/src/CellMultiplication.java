/*
 * CellMultiplication - cell-by-cell (Hadamard) product: result[i][j] = A[i][j] * B[i][j].
 * NOT normal matrix multiplication; A and B must be the same size. O(rows * cols). No main() here: run Main9.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *   javac -d out src/*.java
 *   java -cp out Main9
 */

public class CellMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        int rows = A.length;
        int cols = A[0].length;

        int[][] result = new int[rows][cols];                  // new matrix, all zeros

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Multiply elements in the same position
                result[i][j] = A[i][j] * B[i][j];
            }
        }

        return result;
    }
}
