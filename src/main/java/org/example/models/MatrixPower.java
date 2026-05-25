package org.example.models;

public final class MatrixPower extends ArrayPI {

    public MatrixPower() {
        super();
    }

    public MatrixPower(int[][] matrix1, int[][] matrix2) {
        super(matrix1, matrix2);
    }

    public int[][] power(int exponent) {
        int[][] result = new int[7][7];
        for (int i = 0; i < 7; i++) {
            result[i][i] = 1;
        }
        int[][] base = copyMatrix(matrix1);
        int exp = exponent;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = multiplyMatrices(result, base);
            }
            base = multiplyMatrices(base, base);
            exp /= 2;
        }
        return result;
    }

    private int[][] multiplyMatrices(int[][] a, int[][] b) {
        int[][] res = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    private int[][] copyMatrix(int[][] original) {
        int[][] copy = new int[7][7];
        for (int i = 0; i < 7; i++) {
            System.arraycopy(original[i], 0, copy[i], 0, 7);
        }
        return copy;
    }
}