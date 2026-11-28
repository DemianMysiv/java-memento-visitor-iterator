package org.example.task1;

public class FuelStorage implements AirportElement {
    private final String tankId;
    private final int capacityLiters;
    private String fireSafetyStatus = "НЕ ПЕРЕВІРЕНО";
    private double lastMaintenanceCost = 0.0;
    private String lastReportTag = "НЕМАЄ";

    public FuelStorage(String tankId, int capacityLiters) {
        this.tankId = tankId;
        this.capacityLiters = capacityLiters;
    }

    public String getTankId() {
        return tankId;
    }

    public int getCapacityLiters() {
        return capacityLiters;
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
        visitor.visitFuelStorage(this);
    }

    @Override
    public String getStatusSnapshot() {
        return String.format("FuelStorage[%s, об'єм=%dл, обслуговування=%.2f грн, пожежна=%s, звіт=%s]",
                tankId, capacityLiters, lastMaintenanceCost, fireSafetyStatus, lastReportTag);
    }
}