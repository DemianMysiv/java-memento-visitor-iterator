package org.example.task3;

public class Passenger {
    private final String fullName;
    private final int row;          // 0, якщо це немовля без окремого місця
    private final String seat;      // null, якщо немовля без місця
    private final boolean infant;
    private final String securityNote; // null, якщо немає особливих позначок

    public Passenger(String fullName, int row, String seat, boolean infant, String securityNote) {
        this.fullName = fullName;
        this.row = row;
        this.seat = seat;
        this.infant = infant;
        this.securityNote = securityNote;
    }

    public String getFullName() { return fullName; }
    public int getRow() { return row; }
    public String getSeat() { return seat; }
    public boolean isInfant() { return infant; }
    public String getSecurityNote() { return securityNote; }
    public boolean hasSecurityNote() { return securityNote != null && !securityNote.isEmpty(); }

    @Override
    public String toString() {
        String seatInfo;
        if (infant) {
            seatInfo = "Без місця (немовля)";
        } else {
            seatInfo = "Ряд " + row + ", Місце " + seat;
        }

        String secInfo;
        if (hasSecurityNote()) {
            secInfo = " [Спецпозначка: " + securityNote + "]";
        } else {
            secInfo = "";
        }

        return fullName + " (" + seatInfo + ")" + secInfo;
    }
}