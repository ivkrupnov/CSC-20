/*
 * =====================================================================================
 *  Main9.java  -  MatrixProcessingExample1 (professor's version of the matrix assignment)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Creates the example matrices from the handout, prints them, and prints the result of
 *    five operations. Each operation lives in its own class/file:
 *      MatrixAddition.add, MatrixSubtraction.subtract, CellMultiplication.multiply,
 *      MatrixMultiplication.multiply, Convolution.apply
 *
 *  DATA STRUCTURE: int[][] (2-D array). A[i][j] = row i, column j.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *    javac -d out src/*.java
 *    java -cp out Main9
 * =====================================================================================
 */

public class Main9 {

    // Print any two-dimensional matrix
    // Input: any int[][].  Prints each row on its own line.  Time: O(rows * cols).
    public static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {                  // i = row index (matrix.length = number of rows)

            for (int j = 0; j < matrix[i].length; j++) {           // j = column index (matrix[i].length = columns in row i)
                System.out.printf("%5d", matrix[i][j]);            // print the number right-aligned in 5 characters
            }

            System.out.println();                                  // end of the row -> new line
        }
    }

    public static void main(String[] args) {

        // ==================================
        // 1. Matrix Addition and Subtraction
        // ==================================

        int[][] A = {                                              // 5 x 5 matrix: values 1..25
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };

        int[][] B = {                                              // 5 x 5 matrix: each row of A reversed
                {5, 4, 3, 2, 1},
                {10, 9, 8, 7, 6},
                {15, 14, 13, 12, 11},
                {20, 19, 18, 17, 16},
                {25, 24, 23, 22, 21}
        };

        System.out.println("MATRIX A:");
        printMatrix(A);                                            // show A

        System.out.println("\nMATRIX B:");                         // \n = blank line before the heading
        printMatrix(B);                                            // show B

        System.out.println("\n1. MATRIX ADDITION:");
        printMatrix(MatrixAddition.add(A, B));                     // A + B, cell by cell

        System.out.println("\n2. MATRIX SUBTRACTION:");
        printMatrix(MatrixSubtraction.subtract(A, B));             // A - B, cell by cell


        // ==================================
        // 2. Cell-by-Cell Multiplication
        // ==================================

        int[][] C = {                                              // 3 x 3 matrix
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] D = {                                              // 3 x 3 matrix
                {2, 3, 4},
                {5, 6, 7},
                {8, 9, 10}
        };
        System.out.println("MATRIX C:");                       // print both inputs, then the result
        printMatrix(C);

        System.out.println("\nMATRIX D:");                     // \n = start with an empty line
        printMatrix(D);
        System.out.println("\n3. CELL-BY-CELL MULTIPLICATION:");  // header for this operation
        printMatrix(CellMultiplication.multiply(C, D));            // C[i][j] * D[i][j] for each cell


        // ==================================
        // 3. Traditional Matrix Multiplication
        // ==================================

        int[][] E = {                                              // 3 x 4 matrix (3 rows, 4 columns)
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 1, 2, 3}
        };

        int[][] F = {                                              // 4 x 5 matrix (4 rows, 5 columns)
                {1, 2, 3, 4, 5},
                {2, 3, 4, 5, 6},
                {3, 4, 5, 6, 7},
                {4, 5, 6, 7, 8}
        };
        System.out.println("MATRIX E:");                       // print both inputs, then the result
        printMatrix(E);

        System.out.println("\nMATRIX F:");
        printMatrix(F);
        System.out.println("\n4. TRADITIONAL MATRIX MULTIPLICATION:");  // header for this operation
        printMatrix(MatrixMultiplication.multiply(E, F));          // (3x4)*(4x5) = 3x5; inner sizes (4) match


        // ==================================
        // 4. Convolution
        // ==================================

        int[][] filter = {                                         // 3 x 3 filter (kernel): only the middle row counts
                {0, 0, 0},
                {1, 1, 1},
                {0, 0, 0}
        };
        System.out.println("Filter MATRIX :");                 // print the filter and the matrix it slides over
        printMatrix(filter);

        System.out.println("\nMATRIX A:");
        printMatrix(A);

        System.out.println("\n5. CONVOLUTION (5x5 MATRIX WITH 3x3 FILTER):");  // header for this operation
        printMatrix(Convolution.apply(A, filter));                 // slide filter over A -> 3x3 result (first cell 6+7+8=21)
    }
}
