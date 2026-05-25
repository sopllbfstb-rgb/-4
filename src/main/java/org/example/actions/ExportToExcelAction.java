package org.example.actions;

import org.example.excel.ExcelExporter;
import org.example.menu.MenuAction;
import java.util.Scanner;

public class ExportToExcelAction extends MenuAction {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute() {
        System.out.println("\n=== ЭКСПОРТ В EXCEL ===");
        System.out.println("1. Экспортировать все таблицы");
        System.out.println("2. Экспортировать таблицу students");
        System.out.println("3. Экспортировать таблицу results");
        System.out.println("4. Экспортировать таблицу matrices");
        System.out.println("5. Экспортировать таблицу random_list");
        System.out.println("6. Экспортировать таблицу string_list");
        System.out.println("0. Вернуться в главное меню");
        System.out.print("Ваш выбор: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                ExcelExporter.exportAllTablesToExcel();
                break;
            case 2:
                ExcelExporter.exportStudentsToExcel();
                break;
            case 3:
                ExcelExporter.exportResultsToExcel();
                break;
            case 4:
                ExcelExporter.exportMatricesToExcel();
                break;
            case 5:
                ExcelExporter.exportTableToExcel("random_list", "Случайный список");
                break;
            case 6:
                ExcelExporter.exportTableToExcel("string_list", "Список строк");
                break;
            case 0:
                return;
            default:
                System.out.println("Неверный выбор.");
        }
    }
}