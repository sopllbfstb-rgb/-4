package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import org.example.models.*;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class StudentCollectionAction extends MenuAction {
    private final Scanner scanner = new Scanner(System.in);
    private SortedStudents sortedStudents;

    @Override
    public void execute() {
        while (true) {
            System.out.println("\n=== МЕНЮ СТУДЕНТЫ (КОЛЛЕКЦИИ) ===");
            System.out.println("1. Ввести студентов (минимум 7) и сохранить в БД");
            System.out.println("2. Вывести студента по ID");
            System.out.println("3. Удалить студента по ID");
            System.out.println("4. Показать отсортированный по фамилии список");
            System.out.println("5. Вернуться в главное меню");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    inputAndSaveStudents();
                    break;
                case 2:
                    selectStudentById();
                    break;
                case 3:
                    deleteStudentById();
                    break;
                case 4:
                    showSortedList();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private void inputAndSaveStudents() {
        // Создаём объект и вызываем метод inputStudents() (теперь public)
        sortedStudents = new SortedStudents();
        sortedStudents.inputStudents();  // Теперь работает!

        List<Student> students = sortedStudents.getStudentsList();

        System.out.println("\n=== ИСХОДНЫЙ СПИСОК СТУДЕНТОВ ===");
        sortedStudents.printTable(students);

        System.out.println("\n=== ОТСОРТИРОВАННЫЙ СПИСОК (по фамилии) ===");
        sortedStudents.printSortedTable();

        // Сохранение в БД
        String sql = "INSERT INTO students (student_id, direction, full_name, group_name) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Student s : students) {
                pstmt.setInt(1, s.getId());
                pstmt.setString(2, s.getDirection());
                pstmt.setString(3, s.getFullName());
                pstmt.setString(4, s.getGroup());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            System.out.println("Студенты сохранены в базу данных.");
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private void selectStudentById() {
        System.out.print("Введите ID студента: ");
        int id = scanner.nextInt();

        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("\n=== ДАННЫЕ СТУДЕНТА ===");
                System.out.println("ID студента: " + rs.getInt("student_id"));
                System.out.println("Направление: " + rs.getString("direction"));
                System.out.println("ФИО: " + rs.getString("full_name"));
                System.out.println("Группа: " + rs.getString("group_name"));
            } else {
                System.out.println("Студент с ID " + id + " не найден.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private void deleteStudentById() {
        System.out.print("Введите ID студента для удаления: ");
        int id = scanner.nextInt();

        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Студент с ID " + id + " успешно удалён.");
            } else {
                System.out.println("Студент с ID " + id + " не найден.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка удаления: " + e.getMessage());
        }
    }

    private void showSortedList() {
        if (sortedStudents == null || sortedStudents.getStudentsList().isEmpty()) {
            System.out.println("Сначала введите список студентов (пункт 1).");
            return;
        }
        sortedStudents.printSortedTable();
    }
}