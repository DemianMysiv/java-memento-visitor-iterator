package org.example.task3;

import java.util.*;

// 3. Служба безпеки: тільки пасажири з особливими позначками
public class SecurityIterator implements PassengerIterator {
    private final List<Passenger> flaggedPassengers = new ArrayList<>();
    private int cursor = 0;

    public SecurityIterator(Map<Integer, List<Passenger>> seatsByRow, List<Passenger> infants) {
        for (List<Passenger> rowPassengers : seatsByRow.values()) {
            for (Passenger p : rowPassengers) {
                if (p.hasSecurityNote()) {
                    flaggedPassengers.add(p);
                }
            }
        }
        for (Passenger infant : infants) {
            if (infant.hasSecurityNote()) {
                flaggedPassengers.add(infant);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return cursor < flaggedPassengers.size();
    }

    @Override
    public Passenger next() {
        if (!hasNext()) throw new NoSuchElementException();
        return flaggedPassengers.get(cursor++);
    }
}