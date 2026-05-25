package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import org.example.models.*;

import java.sql.*;

public class MatrixAction extends MenuAction {
    @Override
    public void execute() {
        System.out.println("\n=== РАБОТА С МАТРИЦАМИ 7x7 ===");

        // 1. Вводим матрицы ОДИН раз
        ArrayPI base = new ArrayPI();  // Здесь происходит ввод

        // 2. Получаем введённые матрицы
        int[][] matrix1 = base.getMatrix1();
        int[][] matrix2 = base.getMatrix2();

        // 3. Создаём объекты для операций, ПЕРЕДАВАЯ им матрицы
        MatrixMultiplier multiplier = new MatrixMultiplier(matrix1, matrix2);
        MatrixAdder adder = new MatrixAdder(matrix1, matrix2);
        MatrixSubtractor subtractor = new MatrixSubtractor(matrix1, matrix2);
        MatrixPower powerCalc = new MatrixPower(matrix1, matrix2);

        // 4. Выполняем операции
        int[][] multResult = multiplier.multiply();
        int[][] addResult = adder.add();
        int[][] subResult = subtractor.subtract();
        int[][] powResult = powerCalc.power(2);

        // 5. Сохраняем результаты
        saveMatrixToDB("matrix_multiplication", multResult);
        saveMatrixToDB("matrix_addition", addResult);
        saveMatrixToDB("matrix_subtraction", subResult);
        saveMatrixToDB("matrix_power_2", powResult);

        // 6. Выводим результаты
        printMatrix("Результат умножения:", multResult);
        printMatrix("Результат сложения:", addResult);
        printMatrix("Результат вычитания:", subResult);
        printMatrix("Результат возведения в степень 2:", powResult);

        System.out.println("Результаты сохранены в базу данных.");
    }

    private void saveMatrixToDB(String operation, int[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                sb.append(matrix[i][j]);
                if (j < 6) sb.append(",");
            }
            sb.append(";");
        }

        String sql = "INSERT INTO results (task_type, data) VALUES (?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, operation);
            pstmt.setString(2, sb.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private void printMatrix(String title, int[][] matrix) {
        System.out.println("\n" + title);
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.printf("%6d ", matrix[i][j]);
            }
            System.out.println();
        }
    }
}