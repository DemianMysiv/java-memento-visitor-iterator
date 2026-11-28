package org.example.task3;
import java.util.*;

public class CateringIterator implements PassengerIterator {
    private final List<Passenger> traversalList = new ArrayList<>();
    private int cursor = 0;

    public CateringIterator(Map<Integer, List<Passenger>> seatsByRow, List<Passenger> infants) {

        for (List<Passenger> rowPassengers : seatsByRow.values()) {
            traversalList.addAll(rowPassengers);
        }
        traversalList.addAll(infants);
    }

    @Override
    public boolean hasNext() {
        return cursor < traversalList.size();
    }

    @Override
    public Passenger next() {
        if (!hasNext()) throw new NoSuchElementException();
        return traversalList.get(cursor++);
    }
}