package org.example.task1;

public class JetBridge implements AirportElement {
    private final String id;
    private final int cyclesCount;
    private String fireSafetyStatus = "НЕ ПЕРЕВІРЕНО";
    private double lastMaintenanceCost = 0.0;
    private String lastReportTag = "НЕМАЄ";

    public JetBridge(String id, int cyclesCount) {
        this.id = id;
        this.cyclesCount = cyclesCount;
    }

    public String getId() {
        return id;
    }

    public int getCyclesCount() {
        return cyclesCount;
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
        visitor.visitJetBridge(this);
    }

    @Override
    public String getStatusSnapshot() {
        return String.format("JetBridge[%s, циклів=%d, обслуговування=%.2f грн, пожежна=%s, звіт=%s]",
                id, cyclesCount, lastMaintenanceCost, fireSafetyStatus, lastReportTag);
    }
}