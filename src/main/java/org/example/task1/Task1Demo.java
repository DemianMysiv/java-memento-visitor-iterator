package org.example.task1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Task1Demo {
    public static void run() {
        List<AirportElement> infrastructure = List.of(
                new Runway("RWY-18L", 3500),
                new Terminal("Terminal A", 18000, 12),
                new JetBridge("JB-04", 5400),
                new FuelStorage("TANK-01", 250000)
        );

        log("Стан об'єктів інфраструктури ДО початку операцій:");
        printState(infrastructure);

        System.out.println("\n=== СЦЕНАРІЙ 1: Розрахунок вартості обслуговування всієї інфраструктури ===");
        MaintenanceCostVisitor costVisitor = new MaintenanceCostVisitor();
        for (AirportElement element : infrastructure) {
            element.accept(costVisitor);
        }
        log(String.format("Загальна вартість обслуговування інфраструктури: %.2f грн.", costVisitor.getTotalCost()));
        log("Стан об'єктів ПІСЛЯ розрахунку вартості:");
        printState(infrastructure);

        System.out.println("\n=== СЦЕНАРІЙ 2: Перевірка пожежної безпеки тих самих об'єктів ===");
        FireSafetyVisitor fireVisitor = new FireSafetyVisitor();
        for (AirportElement element : infrastructure) {
            element.accept(fireVisitor);
        }
        log("Стан об'єктів ПІСЛЯ перевірки пожежної безпеки:");
        printState(infrastructure);

        System.out.println("\n=== СЦЕНАРІЙ 3: Нова операція «Звіт для державної авіаслужби» (без змін класів об'єктів) ===");
        AviationAuthorityReportVisitor reportVisitor = new AviationAuthorityReportVisitor();
        for (AirportElement element : infrastructure) {
            element.accept(reportVisitor);
        }
        log("Сформовано рядків звіту для Державіаслужби: " + reportVisitor.getReportLines().size());
        log("Стан об'єктів ПІСЛЯ формування звіту:");
        printState(infrastructure);
    }

    private static void printState(List<AirportElement> infrastructure) {
        for (AirportElement element : infrastructure) {
            log("  -> " + element.getStatusSnapshot());
        }
    }

    private static void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [Task1Demo] %s%n", time, message);
    }
}