package org.example.models;

import java.util.*;

public class Students {
    protected List<Student> studentsList;

    public Students() {
        studentsList = new ArrayList<>();
    }

    // ИЗМЕНЕНО: protected → public
    public void inputStudents() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество студентов (минимум 7): ");
        int count = scanner.nextInt();
        scanner.nextLine();

        if (count < 7) {
            System.out.println("Количество студентов должно быть не менее 7. Установлено 7.");
            count = 7;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Студент " + (i + 1) + " ---");
            Student student = new Student();

            System.out.print("ID студента: ");
            student.setId(scanner.nextInt());
            scanner.nextLine();

            System.out.print("Направление подготовки: ");
            student.setDirection(scanner.nextLine());

            System.out.print("ФИО студента: ");
            student.setFullName(scanner.nextLine());

            System.out.print("Группа студента: ");
            student.setGroup(scanner.nextLine());

            studentsList.add(student);
        }
    }

    public List<Student> getStudentsList() {
        return studentsList;
    }

    public void printTable(List<Student> students) {
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("%-15s %-40s %-35s %-15s%n",
                "ID студента", "ФИО", "Направление подготовки", "Группа");
        System.out.println("-".repeat(120));

        for (Student s : students) {
            System.out.printf("%-15d %-40s %-35s %-15s%n",
                    s.getId(),
                    truncate(s.getFullName(), 38),
                    truncate(s.getDirection(), 33),
                    s.getGroup());
        }
        System.out.println("=".repeat(120));
    }

    private String truncate(String str, int length) {
        if (str == null) return "";
        if (str.length() <= length) return str;
        return str.substring(0, length - 3) + "...";
    }
}