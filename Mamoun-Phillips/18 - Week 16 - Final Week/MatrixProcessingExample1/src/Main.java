
public class Main {

    // Print any two-dimensional matrix
    public static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%5d", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        // ==================================
        // 1. Matrix Addition and Subtraction
        // ==================================

        int[][] A = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };

        int[][] B = {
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

        int[][] E = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 1, 2, 3}
        };

        int[][] F = {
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
        printMatrix(MatrixMultiplication.multiply(E, F));


        // ==================================
        // 4. Convolution
        // ==================================

        int[][] filter = {
                {0, 0, 0},
                {1, 1, 1},
                {0, 0, 0}
        };
        System.out.println("Filter MATRIX :");
        printMatrix(filter);

        System.out.println("\nMATRIX A:");
        printMatrix(A);

        System.out.println("\n5. CONVOLUTION (5x5 MATRIX WITH 3x3 FILTER):");
        printMatrix(Convolution.apply(A, filter));
    }
}
