/*
 * Main9 - MatrixProcessingExample1, the professor's version of the matrix assignment.
 * Prints the handout matrices and the result of five operations, each in its own class:
 * MatrixAddition, MatrixSubtraction, CellMultiplication, MatrixMultiplication and Convolution.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/MatrixProcessingExample1"
 *   javac -d out src/*.java
 *   java -cp out Main9
 */

public class Main9 {

    // Print any two-dimensional matrix
    public static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%5d", matrix[i][j]);        // right-aligned in 5 characters
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        // ==================================
        // 1. Matrix Addition and Subtraction
        // ==================================

        int[][] A = {                                          // 5 x 5: values 1..25
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };

        int[][] B = {                                          // each row of A reversed
                {5, 4, 3, 2, 1},
                {10, 9, 8, 7, 6},
                {15, 14, 13, 12, 11},
                {20, 19, 18, 17, 16},
                {25, 24, 23, 22, 21}
        };

        System.out.println("MATRIX A:");
        printMatrix(A);

        System.out.println("\nMATRIX B:");
        printMatrix(B);

        System.out.println("\n1. MATRIX ADDITION:");
        printMatrix(MatrixAddition.add(A, B));

        System.out.println("\n2. MATRIX SUBTRACTION:");
        printMatrix(MatrixSubtraction.subtract(A, B));


        // ==================================
        // 2. Cell-by-Cell Multiplication
        // ==================================

        int[][] C = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] D = {
                {2, 3, 4},
                {5, 6, 7},
                {8, 9, 10}
        };
        System.out.println("MATRIX C:");
        printMatrix(C);

        System.out.println("\nMATRIX D:");
        printMatrix(D);
        System.out.println("\n3. CELL-BY-CELL MULTIPLICATION:");
        printMatrix(CellMultiplication.multiply(C, D));


        // ==================================
        // 3. Traditional Matrix Multiplication
        // ==================================

        int[][] E = {                                          // 3 x 4
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 1, 2, 3}
        };

        int[][] F = {                                          // 4 x 5
                {1, 2, 3, 4, 5},
                {2, 3, 4, 5, 6},
                {3, 4, 5, 6, 7},
                {4, 5, 6, 7, 8}
        };
        System.out.println("MATRIX E:");
        printMatrix(E);

        System.out.println("\nMATRIX F:");
        printMatrix(F);
        System.out.println("\n4. TRADITIONAL MATRIX MULTIPLICATION:");
        printMatrix(MatrixMultiplication.multiply(E, F));      // (3x4) * (4x5) = 3x5


        // ==================================
        // 4. Convolution
        // ==================================

        int[][] filter = {                                     // only the middle row counts
                {0, 0, 0},
                {1, 1, 1},
                {0, 0, 0}
        };
        System.out.println("Filter MATRIX :");
        printMatrix(filter);

        System.out.println("\nMATRIX A:");
        printMatrix(A);

        System.out.println("\n5. CONVOLUTION (5x5 MATRIX WITH 3x3 FILTER):");
        printMatrix(Convolution.apply(A, filter));             // first cell: 6 + 7 + 8 = 21
    }
}
