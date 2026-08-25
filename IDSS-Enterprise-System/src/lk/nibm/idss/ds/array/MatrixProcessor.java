package lk.nibm.idss.ds.array;

public class MatrixProcessor {
    public static int[][] rotateSquareMatrix90(int[][] matrix) {
        int n = matrix.length;
        int[][] rotated = new int[n][n];
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                rotated[n - 1 - y][x] = matrix[x][y];
            }
        }
        return rotated;
    }

    public static int[][] addMatrices(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }
}