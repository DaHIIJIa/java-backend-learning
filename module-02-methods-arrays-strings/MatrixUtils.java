public class MatrixUtils {
    public static int sum(int[][] matrix) {
        int sum = 0;
        for (int[] a : matrix) {
            for (int b : a) {
                sum += b;
            }
        }
        return sum;
    }

    public static int max(int[][] matrix) {
        int max = matrix[0][0];
        for (int[] a : matrix) {
            for (int b : a) {
                if (max < b) {
                    max = b;
                }
            }
        }
        return max;
    }

    public static int rowSum(int[][] matrix, int row) {
        int rowSum = 0;
        for (int a : matrix[row]) {
                rowSum += a;
        }
        return rowSum;
    }

    public static int columnSum(int[][] matrix, int col) {
        int columnSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            columnSum += matrix[i][col];
        }
        return columnSum;
    }

    public static int diagonalSum(int[][] matrix) {
        int diagonalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            diagonalSum+= matrix[i][i];
        }
        return diagonalSum;
    }
}
