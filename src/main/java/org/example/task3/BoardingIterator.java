package org.example.task3;

import java.util.*;


public class BoardingIterator implements PassengerIterator {
    private final List<Passenger> traversalList = new ArrayList<>();
    private int cursor = 0;

    public BoardingIterator(Map<Integer, List<Passenger>> seatsByRow) {
        List<Integer> rowsReversed = new ArrayList<>(seatsByRow.keySet());
        rowsReversed.sort(Collections.reverseOrder());

        for (Integer row : rowsReversed) {
            traversalList.addAll(seatsByRow.get(row));
        }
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