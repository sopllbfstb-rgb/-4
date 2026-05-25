package org.example.actions;

import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import java.sql.*;

public class ShowTablesAction extends MenuAction {
    @Override
    public void execute() {
        System.out.println("\n=== СПИСОК ТАБЛИЦ В БАЗЕ ДАННЫХ ===");
        try (Connection conn = DatabaseUtil.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(null, "public", "%", new String[]{"TABLE"});

            boolean found = false;
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                System.out.println(" - " + tableName);
                found = true;
            }

            if (!found) {
                System.out.println("Таблицы не найдены.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}