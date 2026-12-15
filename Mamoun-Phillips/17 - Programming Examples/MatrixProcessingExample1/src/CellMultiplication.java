
public class CellMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        int rows = A.length;
        int cols = A[0].length;

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Multiply elements in the same position
                result[i][j] = A[i][j] * B[i][j];
            }
        }

        return result;
    }
}

