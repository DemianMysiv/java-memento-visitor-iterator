package org.example.task1;

public class Terminal implements AirportElement {
    private final String name;
    private final int areaSqM;
    private final int gatesCount;
    private String fireSafetyStatus = "НЕ ПЕРЕВІРЕНО";
    private double lastMaintenanceCost = 0.0;
    private String lastReportTag = "НЕМАЄ";

    public Terminal(String name, int areaSqM, int gatesCount) {
        this.name = name;
        this.areaSqM = areaSqM;
        this.gatesCount = gatesCount;
    }

    public String getName() {
        return name;
    }

    public int getAreaSqM() {
        return areaSqM;
    }

    public int getGatesCount() {
        return gatesCount;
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
        visitor.visitTerminal(this);
    }

    @Override
    public String getStatusSnapshot() {
        return String.format("Terminal[%s, площа=%dм², виходів=%d, обслуговування=%.2f грн, пожежна=%s, звіт=%s]",
                name, areaSqM, gatesCount, lastMaintenanceCost, fireSafetyStatus, lastReportTag);
    }
}