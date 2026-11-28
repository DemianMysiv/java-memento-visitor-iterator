package org.example.task2;

public final class FlightEntry {
    private final String flightNumber;
    private final String departureTime;
    private final String gate;
    private final String runway;

    public FlightEntry(String flightNumber, String departureTime, String gate, String runway) {
        this.flightNumber = flightNumber;
        this.departureTime = departureTime;
        this.gate = gate;
        this.runway = runway;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getGate() {
        return gate;
    }

    public String getRunway() {
        return runway;
    }

    public FlightEntry withDepartureTime(String newTime) {
        return new FlightEntry(flightNumber, newTime, gate, runway);
    }

    public FlightEntry withGate(String newGate) {
        return new FlightEntry(flightNumber, departureTime, newGate, runway);
    }

    public FlightEntry withRunway(String newRunway) {
        return new FlightEntry(flightNumber, departureTime, gate, newRunway);
    }

    @Override
    public String toString() {
        return String.format("%s | виліт: %s | вихід: %s | смуга: %s",
                flightNumber, departureTime, gate, runway);
    }
}