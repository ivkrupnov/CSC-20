


// For every result cell:
//- Select a row from matrix A.
//        - Select a column from matrix B.
//        - Multiply corresponding elements.
// Add the products together.

public class MatrixMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        int rowsA = A.length;
        int colsA = A[0].length;

        int colsB = B[0].length;

        // Result dimensions: rows of A x columns of B
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {

            for (int j = 0; j < colsB; j++) {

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

