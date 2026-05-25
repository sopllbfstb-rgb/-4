package org.example.models;

import java.util.*;

public final class SortedStudents extends Students {

    // Метод переопределён, но не нужен, так как наследуется от Students
    // Просто вызываем super.inputStudents() в другом месте

    public List<Student> getSortedByLastName() {
        List<Student> sortedList = new ArrayList<>(studentsList);
        sortedList.sort(Comparator.comparing(s -> extractLastName(s.getFullName())));
        return sortedList;
    }

    public void printSortedTable() {
        List<Student> sorted = getSortedByLastName();
        System.out.println("\n=== ОТСОРТИРОВАННЫЙ СПИСОК СТУДЕНТОВ (по фамилии) ===");
        printTable(sorted);
    }

    private String extractLastName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) return "";
        String[] parts = fullName.trim().split(" ");
        return parts[0];
    }
}