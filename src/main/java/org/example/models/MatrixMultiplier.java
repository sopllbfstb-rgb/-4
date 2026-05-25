package org.example.models;

public final class MatrixMultiplier extends ArrayPI {

    // Конструктор без параметров (создаёт пустые матрицы)
    public MatrixMultiplier() {
        super();
    }

    // Конструктор с передачей матриц
    public MatrixMultiplier(int[][] matrix1, int[][] matrix2) {
        super(matrix1, matrix2);
    }

    public int[][] multiply() {
        int[][] result = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        return result;
    }
}