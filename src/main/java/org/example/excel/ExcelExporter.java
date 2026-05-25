package org.example.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.database.DatabaseUtil;

import java.io.FileOutputStream;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExcelExporter {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");

    public static String exportResultsToExcel() {
        return exportTableToExcel("results", "Результаты");
    }

    public static String exportStudentsToExcel() {
        return exportTableToExcel("students", "Студенты");
    }

    public static String exportMatricesToExcel() {
        return exportTableToExcel("matrices", "Матрицы");
    }

    public static String exportTableToExcel(String tableName, String sheetName) {
        String fileName = tableName + "_" + dateFormat.format(new Date()) + ".xlsx";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);
             Workbook workbook = new XSSFWorkbook()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Sheet sheet = workbook.createSheet(sheetName);
            CellStyle headerStyle = createHeaderStyle(workbook);

            // Заголовки
            Row headerRow = sheet.createRow(0);
            for (int i = 1; i <= columnCount; i++) {
                Cell cell = headerRow.createCell(i - 1);
                cell.setCellValue(metaData.getColumnName(i));
                cell.setCellStyle(headerStyle);
            }

            // Данные
            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                for (int i = 1; i <= columnCount; i++) {
                    Cell cell = row.createCell(i - 1);
                    Object value = rs.getObject(i);
                    setCellValue(cell, value);
                }
            }

            // Автоподбор ширины
            for (int i = 0; i < columnCount; i++) {
                sheet.autoSizeColumn(i);
                int width = sheet.getColumnWidth(i);
                if (width > 15000) {
                    sheet.setColumnWidth(i, 15000);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(fileName)) {
                workbook.write(fos);
            }

            System.out.println("Таблица '" + tableName + "' экспортирована в файл: " + fileName);
            return fileName;

        } catch (Exception e) {
            System.err.println("Ошибка экспорта: " + e.getMessage());
            return null;
        }
    }

    public static String exportAllTablesToExcel() {
        String fileName = "database_export_" + dateFormat.format(new Date()) + ".xlsx";

        try (Connection conn = DatabaseUtil.getConnection();
             Workbook workbook = new XSSFWorkbook()) {

            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(null, "public", "%", new String[]{"TABLE"});

            boolean hasTables = false;
            while (tables.next()) {
                hasTables = true;
                String tableName = tables.getString("TABLE_NAME");
                exportTableToSheet(conn, workbook, tableName);
            }

            if (!hasTables) {
                System.out.println("Таблицы не найдены.");
                return null;
            }

            try (FileOutputStream fos = new FileOutputStream(fileName)) {
                workbook.write(fos);
            }

            System.out.println("Все таблицы экспортированы в файл: " + fileName);
            return fileName;

        } catch (Exception e) {
            System.err.println("Ошибка экспорта: " + e.getMessage());
            return null;
        }
    }

    private static void exportTableToSheet(Connection conn, Workbook workbook, String tableName) {
        String sql = "SELECT * FROM " + tableName;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            String sheetName = tableName.length() > 31 ? tableName.substring(0, 31) : tableName;
            Sheet sheet = workbook.createSheet(sheetName);

            ResultSetMetaData rsMetaData = rs.getMetaData();
            int columnCount = rsMetaData.getColumnCount();

            CellStyle headerStyle = createHeaderStyle(workbook);

            Row headerRow = sheet.createRow(0);
            for (int i = 1; i <= columnCount; i++) {
                Cell cell = headerRow.createCell(i - 1);
                cell.setCellValue(rsMetaData.getColumnName(i));
                cell.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                for (int i = 1; i <= columnCount; i++) {
                    Cell cell = row.createCell(i - 1);
                    Object value = rs.getObject(i);
                    setCellValue(cell, value);
                }
            }

            for (int i = 0; i < columnCount; i++) {
                sheet.autoSizeColumn(i);
                int width = sheet.getColumnWidth(i);
                if (width > 15000) {
                    sheet.setColumnWidth(i, 15000);
                }
            }

            System.out.println("  - Лист '" + sheetName + "' создан (" + (rowNum - 1) + " строк)");

        } catch (SQLException e) {
            System.err.println("Ошибка экспорта таблицы " + tableName + ": " + e.getMessage());
        }
    }

    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);

        style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        return style;
    }

    private static void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof Integer) {
            cell.setCellValue((Integer) value);
        } else if (value instanceof Long) {
            cell.setCellValue((Long) value);
        } else if (value instanceof Double) {
            cell.setCellValue((Double) value);
        } else if (value instanceof Float) {
            cell.setCellValue((Float) value);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else if (value instanceof Date) {
            cell.setCellValue((Date) value);
        } else if (value instanceof Timestamp) {
            cell.setCellValue(((Timestamp) value).toString());
        } else {
            cell.setCellValue(value.toString());
        }
    }
}