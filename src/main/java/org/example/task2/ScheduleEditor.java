package org.example.task2;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ScheduleEditor {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final Map<String, FlightEntry> flights = new LinkedHashMap<>();

    public void addFlight(String flightNumber, String departureTime, String gate, String runway) {
        FlightEntry entry = new FlightEntry(flightNumber, departureTime, gate, runway);
        flights.put(flightNumber, entry);
        log("Додано рейс: " + entry);
    }

    public void rescheduleFlight(String flightNumber, String newTime) {
        FlightEntry before = requireFlight(flightNumber);
        FlightEntry after = before.withDepartureTime(newTime);
        flights.put(flightNumber, after);
        log("Перенесення рейсу " + flightNumber + " | ДО: [" + before + "] -> ПІСЛЯ: [" + after + "]");
    }

    public void changeGate(String flightNumber, String newGate) {
        FlightEntry before = requireFlight(flightNumber);
        FlightEntry after = before.withGate(newGate);
        flights.put(flightNumber, after);
        log("Зміна виходу для " + flightNumber + " | ДО: [" + before + "] -> ПІСЛЯ: [" + after + "]");
    }

    public void changeRunway(String flightNumber, String newRunway) {
        FlightEntry before = requireFlight(flightNumber);
        FlightEntry after = before.withRunway(newRunway);
        flights.put(flightNumber, after);
        log("Зміна смуги для " + flightNumber + " | ДО: [" + before + "] -> ПІСЛЯ: [" + after + "]");
    }

    public ScheduleMemento save(String versionName) {
        String createdAt = LocalTime.now().format(TIME_FORMATTER);
        ScheduleSnapshot snapshot = new ScheduleSnapshot(versionName, createdAt, flights);
        log("Створено знімок розкладу '" + versionName + "' (кількість рейсів: " + flights.size() + ").");
        return snapshot;
    }

    public void restore(ScheduleMemento memento) {
        if (!(memento instanceof ScheduleSnapshot snapshot)) {
            throw new IllegalArgumentException("Несумісний тип знімка розкладу.");
        }
        log("Початок відновлення розкладу до варіанта '" + snapshot.getName() + "' (створено о " + snapshot.getCreatedAt() + ").");
        flights.clear();
        flights.putAll(snapshot.getSavedFlights());
        log("Розклад успішно відновлено до варіанта '" + snapshot.getName() + "'.");
    }

    public void printSchedule(String header) {
        log("--- " + header + " ---");
        for (FlightEntry entry : flights.values()) {
            log("  -> " + entry);
        }
    }

    private FlightEntry requireFlight(String flightNumber) {
        FlightEntry entry = flights.get(flightNumber);
        if (entry == null) {
            throw new IllegalArgumentException("Рейс не знайдено у чернетці: " + flightNumber);
        }
        return entry;
    }

    private void log(String message) {
        String time = LocalTime.now().format(TIME_FORMATTER);
        System.out.printf("[%s] [ScheduleEditor] %s%n", time, message);
    }

    private static final class ScheduleSnapshot implements ScheduleMemento {
        private final String name;
        private final String createdAt;
        private final Map<String, FlightEntry> savedFlights;

        private ScheduleSnapshot(String name, String createdAt, Map<String, FlightEntry> currentFlights) {
            this.name = name;
            this.createdAt = createdAt;
            this.savedFlights = Collections.unmodifiableMap(new LinkedHashMap<>(currentFlights));
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getCreatedAt() {
            return createdAt;
        }

        private Map<String, FlightEntry> getSavedFlights() {
            return savedFlights;
        }
    }
}