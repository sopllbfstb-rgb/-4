package org.example.database;

import java.sql.*;

public class DatabaseUtil {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "gavno005";

    static {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("постра загружен");
        } catch (ClassNotFoundException e) {
            System.err.println("пострес нет");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Подключение к постргарс установлено!");
            return conn;
        } catch (SQLException e) {
            System.err.println("Ошибка подключения : " + e.getMessage());
            throw e;
        }
    }

    public static void createTablesIfNotExists() {
        String createMatricesTable = """
            CREATE TABLE IF NOT EXISTS matrices (
                id SERIAL PRIMARY KEY,
                name VARCHAR(50) NOT NULL,
                data TEXT NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;

        String createStudentsTable = """
            CREATE TABLE IF NOT EXISTS students (
                id SERIAL PRIMARY KEY,
                student_id INT NOT NULL,
                direction VARCHAR(100) NOT NULL,
                full_name VARCHAR(100) NOT NULL,
                group_name VARCHAR(50) NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;

        String createResultsTable = """
            CREATE TABLE IF NOT EXISTS results (
                id SERIAL PRIMARY KEY,
                task_type VARCHAR(50) NOT NULL,
                data TEXT NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createMatricesTable);
            stmt.execute(createStudentsTable);
            stmt.execute(createResultsTable);
            System.out.println("Таблицы проверены исозданы.");
        } catch (SQLException e) {
            System.err.println("Ошибка создания таблиц: " + e.getMessage());
            e.printStackTrace();
        }
    }
}