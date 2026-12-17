/*
 *  MatrixMultiplication.java  -  standard (row-by-column) matrix multiplication
 *
 *  Rule: A is (rowsA x colsA), B is (colsA x colsB)  ->  result is (rowsA x colsB).
 *        The columns of A must equal the rows of B.
 *  result[i][j] = A[i][0]*B[0][j] + A[i][1]*B[1][j] + ... + A[i][colsA-1]*B[colsA-1][j]
 *  Time: O(rowsA * colsB * colsA)  - three nested loops.
 *  TRACE (handout): row 0 of E = {1,2,3,4}, column 0 of F = {1,2,3,4}
 *                   result[0][0] = 1*1 + 2*2 + 3*3 + 4*4 = 30
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 */



// For every result cell:
//- Select a row from matrix A.
//        - Select a column from matrix B.
//        - Multiply corresponding elements.
// Add the products together.

public class MatrixMultiplication {

    /** Inputs: A and B.  Returns: the product A x B as a new matrix. */
    public static int[][] multiply(int[][] A, int[][] B) {

        int rowsA = A.length;                                      // rows in A (= rows in the result)
        int colsA = A[0].length;                                   // columns in A (= rows in B, the "inner" size)

        int colsB = B[0].length;                                   // columns in B (= columns in the result)

        // Result dimensions: rows of A x columns of B
        int[][] result = new int[rowsA][colsB];                    // new matrix, all zeros

        for (int i = 0; i < rowsA; i++) {                          // i = which row of A

            for (int j = 0; j < colsB; j++) {                      // j = which column of B

                // Initialize each result cell
                result[i][j] = 0;                                  // start the dot product at 0

                // Cross multiplication:
                // Multiply each element in row i of A
                // by the corresponding element in column j of B.
                // Add all products to calculate result[i][j].

                for (int k = 0; k < colsA; k++) {                  // k walks along row i of A / down column j of B

                    result[i][j] += A[i][k] * B[k][j];             // add one product to the running total
                }
            }
        }

        return result;                                             // the rowsA x colsB product
    }
}
