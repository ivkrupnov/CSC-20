/*
 * MatrixMultiplication - standard matrix multiplication (row times column).
 * (rowsA x colsA) * (colsA x colsB) = rowsA x colsB: the columns of A must equal the rows of B.
 * result[i][j] = row i of A times column j of B, added up. O(rowsA * colsB * colsA). No main() here: run Main9.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *   javac -d out src/*.java
 *   java -cp out Main9
 */

// For every result cell:
//- Select a row from matrix A.
//        - Select a column from matrix B.
//        - Multiply corresponding elements.
// Add the products together.

public class MatrixMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        int rowsA = A.length;
        int colsA = A[0].length;                               // must equal the rows of B

        int colsB = B[0].length;

        // Result dimensions: rows of A x columns of B
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {                      // row of A

            for (int j = 0; j < colsB; j++) {                  // column of B

                // Initialize each result cell
                result[i][j] = 0;

                // Cross multiplication:
                // Multiply each element in row i of A
                // by the corresponding element in column j of B.
                // Add all products to calculate result[i][j].

                for (int k = 0; k < colsA; k++) {

                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }
}
