package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import org.example.models.*;

import java.sql.*;
import java.util.Scanner;

public class TriangleFactorialAction extends MenuAction {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute() {
        System.out.println("\n=== ТРЕУГОЛЬНИК И ФАКТОРИАЛЫ ===");

        // Подзадача 1: Треугольник
        System.out.println("Введите стороны треугольника:");
        System.out.print("Сторона a: ");
        double a = scanner.nextDouble();
        System.out.print("Сторона b: ");
        double b = scanner.nextDouble();
        System.out.print("Сторона c: ");
        double c = scanner.nextDouble();

        Triangle triangle = new Triangle(a, b, c);
        double area = triangle.getArea();
        double perimeter = triangle.getPerimeter();

        System.out.printf("Площадь треугольника: %.2f%n", area);
        System.out.printf("Периметр треугольника: %.2f%n", perimeter);

        // Проверка на прямоугольный треугольник
        try {
            RightTriangle rightTriangle = new RightTriangle(a, b, c);
            System.out.println("Треугольник является прямоугольным!");
        } catch (IllegalArgumentException e) {
            System.out.println("Треугольник не является прямоугольным.");
        }

        // Подзадача 2: Факториалы
        System.out.print("\nВведите число для вычисления факториалов: ");
        int n = scanner.nextInt();

        long evenFactorial = FactorialUtil.evenFactorial(n);
        long oddFactorial = FactorialUtil.oddFactorial(n);

        System.out.println("Четный факториал: " + evenFactorial);
        System.out.println("Нечетный факториал: " + oddFactorial);

        // Сохранение в БД
        String data = String.format("Треугольник: a=%.2f, b=%.2f, c=%.2f, площадь=%.2f, периметр=%.2f; Четный факториал(%d)=%d, Нечетный факториал(%d)=%d",
                a, b, c, area, perimeter, n, evenFactorial, n, oddFactorial);

        String sql = "INSERT INTO results (task_type, data) VALUES (?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "triangle_factorial");
            pstmt.setString(2, data);
            pstmt.executeUpdate();
            System.out.println("Результаты сохранены в базу данных.");
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}