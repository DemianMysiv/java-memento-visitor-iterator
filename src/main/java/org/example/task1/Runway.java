package org.example.task1;

public class Runway implements AirportElement {
    private final String code;
    private final int lengthMeters;
    private String fireSafetyStatus = "НЕ ПЕРЕВІРЕНО";
    private double lastMaintenanceCost = 0.0;
    private String lastReportTag = "НЕМАЄ";

    public Runway(String code, int lengthMeters) {
        this.code = code;
        this.lengthMeters = lengthMeters;
    }

    public String getCode() {
        return code;
    }

    public int getLengthMeters() {
        return lengthMeters;
    }

    public String getFireSafetyStatus() {
        return fireSafetyStatus;
    }

    public void setFireSafetyStatus(String fireSafetyStatus) {
        this.fireSafetyStatus = fireSafetyStatus;
    }

    public double getLastMaintenanceCost() {
        return lastMaintenanceCost;
    }

    public void setLastMaintenanceCost(double lastMaintenanceCost) {
        this.lastMaintenanceCost = lastMaintenanceCost;
    }

    public String getLastReportTag() {
        return lastReportTag;
    }

    public void setLastReportTag(String lastReportTag) {
        this.lastReportTag = lastReportTag;
    }

    @Override
    public void accept(AirportVisitor visitor) {
        visitor.visitRunway(this);
    }

    @Override
    public String getStatusSnapshot() {
        return String.format("Runway[%s, довжина=%dм, обслуговування=%.2f грн, пожежна=%s, звіт=%s]",
                code, lengthMeters, lastMaintenanceCost, fireSafetyStatus, lastReportTag);
    }
}