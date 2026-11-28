package org.example.task3;

import java.util.*;

public class FlightCabin implements PassengerCollection {
    private final Map<Integer, List<Passenger>> seatsByRow = new TreeMap<>();
    private final List<Passenger> infantsWithoutSeats = new ArrayList<>();

    public void addPassenger(Passenger passenger) {
        if (passenger.isInfant()) {
            infantsWithoutSeats.add(passenger);
        } else {
            seatsByRow.computeIfAbsent(passenger.getRow(), k -> new ArrayList<>()).add(passenger);
            seatsByRow.get(passenger.getRow()).sort(Comparator.comparing(Passenger::getSeat));
        }
    }

    public int getTotalPassengersCount() {
        int seated = seatsByRow.values().stream().mapToInt(List::size).sum();
        return seated + infantsWithoutSeats.size();
    }


    @Override
    public PassengerIterator createBoardingIterator() {
        return new BoardingIterator(seatsByRow);
    }

    @Override
    public PassengerIterator createCateringIterator() {
        return new CateringIterator(seatsByRow, infantsWithoutSeats);
    }

    @Override
    public PassengerIterator createSecurityIterator() {
        return new SecurityIterator(seatsByRow, infantsWithoutSeats);
    }
}