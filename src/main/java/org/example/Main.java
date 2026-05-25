package org.example;

import org.example.actions.*;
import org.example.database.DatabaseUtil;
import org.example.menu.MenuAction;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        DatabaseUtil.createTablesIfNotExists();

        while (true) {
            System.out.println("\n глав меню");
            System.out.println("1. Вывести все таблицы из базы данных");
            System.out.println("2. Создать таблицы в базе данных");
            System.out.println("3. Матрицы (умножение, сложение, вычитание, степень)");
            System.out.println("4. Студенты (ввод, сортировка, вывод, удаление по ID)");
            System.out.println("5. Треугольник и факториалы");
            System.out.println("6. Вывести данные по id из results");
            System.out.println("7. случайный список + ввод строк");
            System.out.println("8. Экспорт результатов в excel");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            int choice = getIntInput();

            MenuAction action = null;

            switch (choice) {
                case 1:
                    action = new ShowTablesAction();
                    break;
                case 2:
                    DatabaseUtil.createTablesIfNotExists();
                    System.out.println("Таблицы созданы.");
                    continue;
                case 3:
                    action = new MatrixAction();
                    break;
                case 4:
                    action = new StudentCollectionAction();
                    break;
                case 5:
                    action = new TriangleFactorialAction();
                    break;
                case 6:
                    action = new QueryByIdAction();
                    break;
                case 7:
                    action = new ListikAction();
                    break;
                case 8:
                    action = new ExportToExcelAction();
                    break;
                case 0:
                    System.out.println("досики");
                    System.exit(0);
                    break;
                default:
                    System.out.println("неправильны выбор.");
                    continue;
            }

            if (action != null) {
                action.execute();
            }
        }
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите число: ");
            scanner.next();
        }
        int result = scanner.nextInt();
        scanner.nextLine();
        return result;
    }
}