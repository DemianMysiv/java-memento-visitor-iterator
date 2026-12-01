package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Демонстрація Завдання 1 (Visitor) ---");
        runSituation1();

        System.out.println("\n--- Демонстрація Завдання 2 (Memento) ---");
        runSituation2();

        System.out.println("\n--- Демонстрація Завдання 3 (Iterator) ---");
        runSituation3();
    }

    public static void runSituation1() {
        org.example.task1.Task1Demo.run();
    }

    public static void runSituation2() {
        org.example.task2.Task2Demo.run();
    }

    public static void runSituation3() {
        // Якщо у task3 є Task3Demo.run() або окремий метод — підключимо після перевірки класів task3
    }
}