package org.example.task3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static void log(String source, String message) {
        String time = LocalTime.now().format(TIME_FMT);
        System.out.printf("[%s] [%s] %s%n", time, source, message);
    }

    public static void main(String[] args) {
        runCabinTraversalDemo();
    }

    public static void runCabinTraversalDemo() {
        log("System", "Ініціалізація рейсу PS-104 (Чернівці - Київ).");
        FlightCabin cabin = new FlightCabin();


        log("FlightCabin", "Стан салону ДО реєстрації пасажирів: всього пасажирів = " + cabin.getTotalPassengersCount());


        cabin.addPassenger(new Passenger("Ковальчук Олена", 1, "A", false, null));
        cabin.addPassenger(new Passenger("Бондаренко Тарас", 12, "C", false, "Дипломатичний багаж"));
        cabin.addPassenger(new Passenger("Мельник Ірина", 5, "B", false, null));
        cabin.addPassenger(new Passenger("Шевченко Максим", 12, "A", false, null));
        cabin.addPassenger(new Passenger("Ткачук Софія", 1, "B", false, "Потребує супроводу"));
        cabin.addPassenger(new Passenger("Мельник Артем", 0, null, true, null));


        log("FlightCabin", "Стан салону ПІСЛЯ реєстрації: всього пасажирів = " + cabin.getTotalPassengersCount()
                + " (внутрішня структура прихована від сервісів).");
        System.out.println("-------------------------------------------------------------------");


        log("BoardingService", "Початок обходу для посадки (від хвоста літака):");
        PassengerIterator boardingIt = cabin.createBoardingIterator();
        while (boardingIt.hasNext()) {
            log("BoardingIterator", "Виклик на посадку -> " + boardingIt.next());
        }
        System.out.println("-------------------------------------------------------------------");

     
        log("CateringService", "Початок обходу для роздачі харчування (спереду + немовлята):");
        PassengerIterator cateringIt = cabin.createCateringIterator();
        while (cateringIt.hasNext()) {
            log("CateringIterator", "Обслуговування -> " + cateringIt.next());
        }
        System.out.println("-------------------------------------------------------------------");


        log("System", "Запуск ДВОХ ОДНОЧАСНИХ обходів (Кейтеринг та Служба безпеки):");
        PassengerIterator parallelCatering = cabin.createCateringIterator();
        PassengerIterator parallelSecurity = cabin.createSecurityIterator();

        int step = 1;
        while (parallelCatering.hasNext() || parallelSecurity.hasNext()) {
            log("System", "--- Крок " + step++ + " ---");
            if (parallelCatering.hasNext()) {
                log("Parallel-Catering", "Позиція кейтерингу: " + parallelCatering.next());
            }
            if (parallelSecurity.hasNext()) {
                log("Parallel-Security", "Позиція безпеки: " + parallelSecurity.next());
            }
        }

        log("System", "Усі обходи завершено. Стан колекції FlightCabin залишився незмінним ("
                + cabin.getTotalPassengersCount() + " пасажирів).");
    }
}