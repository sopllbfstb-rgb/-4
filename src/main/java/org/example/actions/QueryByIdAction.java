package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import java.sql.*;
import java.util.Scanner;

public class QueryByIdAction extends MenuAction {
    @Override
    public void execute() {
        System.out.println("\n=== ВЫВОД ДАННЫХ ПО ID ===");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите ID записи из таблицы results: ");
        int id = scanner.nextInt();

        String sql = "SELECT id, task_type, data, created_at FROM results WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("\n=== РЕЗУЛЬТАТ ===");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Тип задачи: " + rs.getString("task_type"));
                System.out.println("Данные: " + rs.getString("data"));
                System.out.println("Дата создания: " + rs.getTimestamp("created_at"));
            } else {
                System.out.println("Запись с ID " + id + " не найдена.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}