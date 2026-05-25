package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import org.example.models.Listik;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class ListikAction extends MenuAction {
    private final Scanner scanner = new Scanner(System.in);
    private Listik listik;

    @Override
    public void execute() {
        while (true) {
            System.out.println("\n=== МЕНЮ LISTIK (КОЛЛЕКЦИИ) ===");
            System.out.println("1. Сгенерировать случайный список (1000 чисел)");
            System.out.println("2. Ввести список строк (10 элементов)");
            System.out.println("3. Сохранить списки в БД");
            System.out.println("4. Удалить элемент из списка по позиции (ID)");
            System.out.println("5. Показать списки");
            System.out.println("6. Вернуться в главное меню");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    generateRandomList();
                    break;
                case 2:
                    inputStringList();
                    break;
                case 3:
                    saveListsToDB();
                    break;
                case 4:
                    deleteElementById();
                    break;
                case 5:
                    showLists();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private void generateRandomList() {
        if (listik == null) {
            listik = new Listik();
        }
        listik.random();  // Теперь работает (метод public)
        System.out.println("Случайный список сгенерирован!");
    }

    private void inputStringList() {
        if (listik == null) {
            listik = new Listik();
        }
        listik.input();   // Теперь работает (метод public)
        System.out.println("Список строк введён!");
    }

    private void saveListsToDB() {
        if (listik == null || (listik.getRandomList().isEmpty() && listik.getInputList().isEmpty())) {
            System.out.println("Сначала создайте списки (пункты 1 и 2).");
            return;
        }

        createListTableIfNotExists();
        saveRandomListToDB();
        saveInputListToDB();

        System.out.println("Списки сохранены в базу данных!");
    }

    private void createListTableIfNotExists() {
        String createRandomTable = """
            CREATE TABLE IF NOT EXISTS random_list (
                id SERIAL PRIMARY KEY,
                value INT NOT NULL,
                position INT NOT NULL
            )
            """;

        String createStringTable = """
            CREATE TABLE IF NOT EXISTS string_list (
                id SERIAL PRIMARY KEY,
                value VARCHAR(255) NOT NULL,
                position INT NOT NULL
            )
            """;

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createRandomTable);
            stmt.execute(createStringTable);
        } catch (SQLException e) {
            System.err.println("Ошибка создания таблиц: " + e.getMessage());
        }
    }

    private void saveRandomListToDB() {
        String deleteSql = "DELETE FROM random_list";
        String insertSql = "INSERT INTO random_list (value, position) VALUES (?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

            deleteStmt.executeUpdate();

            List<Integer> randomList = listik.getRandomList();
            for (int i = 0; i < randomList.size(); i++) {
                insertStmt.setInt(1, randomList.get(i));
                insertStmt.setInt(2, i + 1);
                insertStmt.addBatch();
            }
            insertStmt.executeBatch();

            System.out.println("Случайный список сохранён (" + randomList.size() + " элементов).");
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения случайного списка: " + e.getMessage());
        }
    }

    private void saveInputListToDB() {
        String deleteSql = "DELETE FROM string_list";
        String insertSql = "INSERT INTO string_list (value, position) VALUES (?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

            deleteStmt.executeUpdate();

            List<String> inputList = listik.getInputList();
            for (int i = 0; i < inputList.size(); i++) {
                insertStmt.setString(1, inputList.get(i));
                insertStmt.setInt(2, i + 1);
                insertStmt.addBatch();
            }
            insertStmt.executeBatch();

            System.out.println("Список строк сохранён (" + inputList.size() + " элементов).");
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения списка строк: " + e.getMessage());
        }
    }

    private void deleteElementById() {
        System.out.println("\nВыберите таблицу:");
        System.out.println("1. Случайный список (random_list)");
        System.out.println("2. Список строк (string_list)");
        System.out.print("Ваш выбор: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введите позицию (ID) элемента для удаления: ");
        int position = scanner.nextInt();

        String tableName = (choice == 1) ? "random_list" : "string_list";
        String sql = "DELETE FROM " + tableName + " WHERE position = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, position);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Элемент с позицией " + position + " удалён из таблицы " + tableName);
            } else {
                System.out.println("Элемент с позицией " + position + " не найден.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка удаления: " + e.getMessage());
        }
    }

    private void showLists() {
        if (listik == null) {
            System.out.println("Списки не созданы. Сначала выполните пункты 1 и 2.");
            return;
        }
        listik.printLists();
    }
}