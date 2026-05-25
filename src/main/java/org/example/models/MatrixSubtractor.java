package org.example.models;

public final class MatrixSubtractor extends ArrayPI {

    public MatrixSubtractor() {
        super();
    }

    public MatrixSubtractor(int[][] matrix1, int[][] matrix2) {
        super(matrix1, matrix2);
    }

    public int[][] subtract() {
        int[][] result = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                result[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }
        return result;
    }
}