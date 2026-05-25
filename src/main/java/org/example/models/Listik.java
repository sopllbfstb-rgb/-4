package org.example.models;

import java.util.*;

public class Listik {
    protected List<Integer> randomList;
    protected List<String> inputList;

    public Listik() {
        randomList = new ArrayList<>();
        inputList = new ArrayList<>();
    }

    // ИЗМЕНЕНО: protected → public
    public void random() {
        randomList.clear();
        Random rand = new Random();
        for (int i = 0; i < 1000; i++) {
            randomList.add(rand.nextInt(10000));
        }
        System.out.println("Сгенерирован список из 1000 случайных чисел.");
    }

    // ИЗМЕНЕНО: protected → public
    public void input() {
        Scanner scanner = new Scanner(System.in);
        inputList.clear();

        System.out.println("Введите 10 строк (значений String):");
        for (int i = 0; i < 10; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            String value = scanner.nextLine();
            inputList.add(value);
        }
        System.out.println("Введено 10 строк.");
    }

    public List<Integer> getRandomList() {
        return randomList;
    }

    public List<String> getInputList() {
        return inputList;
    }

    public void printLists() {
        System.out.println("\n=== СЛУЧАЙНЫЙ СПИСОК (первые 20 из 1000) ===");
        for (int i = 0; i < Math.min(20, randomList.size()); i++) {
            System.out.print(randomList.get(i) + " ");
            if ((i + 1) % 10 == 0) System.out.println();
        }
        System.out.println("\n... и ещё " + (randomList.size() - 20) + " элементов");

        System.out.println("\n=== ВВЕДЁННЫЙ СПИСОК (10 строк) ===");
        for (int i = 0; i < inputList.size(); i++) {
            System.out.println((i + 1) + ". " + inputList.get(i));
        }
    }
}