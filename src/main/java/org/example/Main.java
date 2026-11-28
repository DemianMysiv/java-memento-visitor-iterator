package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Демонстрація Завдання 1 (Дем'ян — Visitor) ---");
        runSituation1();

        System.out.println("\n--- Демонстрація Завдання 2 (Дем'ян — Memento) ---");
        runSituation2();

        System.out.println("\n--- Демонстрація Завдання 3 (Едуард — Iterator) ---");
        runSituation3();
    }

    public static void runSituation1() {
        org.example.task1.Task1Demo.run();
    }

    public static void runSituation2() {
        org.example.task2.Task2Demo.run();
    }

    public static void runSituation3() {
        // org.example.task3.Task3Demo.run();
    }
}