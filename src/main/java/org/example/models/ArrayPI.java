package org.example.models;

import java.util.Scanner;

public class ArrayPI {
    protected int[][] matrix1;
    protected int[][] matrix2;

    public ArrayPI() {
        matrix1 = new int[7][7];
        matrix2 = new int[7][7];
        inputMatrices();
    }

    public ArrayPI(int[][] matrix1, int[][] matrix2) {
        this.matrix1 = matrix1;
        this.matrix2 = matrix2;
    }

    public void inputMatrices() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первую матрицу 7x7 (49 целых чисел):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Введите вторую матрицу 7x7 (49 целых чисел):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
    }

    public int[][] getMatrix1() {
        return matrix1;
    }

    public int[][] getMatrix2() {
        return matrix2;
    }
}