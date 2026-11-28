package org.example.task1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MaintenanceCostVisitor implements AirportVisitor {
    private double totalCost = 0.0;

    @Override
    public void visitRunway(Runway runway) {
        double cost = runway.getLengthMeters() * 45.0;
        runway.setLastMaintenanceCost(cost);
        totalCost += cost;
        log(String.format("ЗПС %s (%d м): розраховано вартість обслуговування = %.2f грн.",
                runway.getCode(), runway.getLengthMeters(), cost));
    }

    @Override
    public void visitTerminal(Terminal terminal) {
        double cost = terminal.getAreaSqM() * 12.0 + terminal.getGatesCount() * 3500.0;
        terminal.setLastMaintenanceCost(cost);
        totalCost += cost;
        log(String.format("Термінал %s (%d м², %d виходів): розраховано вартість обслуговування = %.2f грн.",
                terminal.getName(), terminal.getAreaSqM(), terminal.getGatesCount(), cost));
    }

    @Override
    public void visitJetBridge(JetBridge jetBridge) {
        double cost = 8000.0 + jetBridge.getCyclesCount() * 2.5;
        jetBridge.setLastMaintenanceCost(cost);
        totalCost += cost;
        log(String.format("Телетрап %s (%d циклів): розраховано вартість обслуговування = %.2f грн.",
                jetBridge.getId(), jetBridge.getCyclesCount(), cost));
    }

    @Override
    public void visitFuelStorage(FuelStorage fuelStorage) {
        double cost = fuelStorage.getCapacityLiters() * 0.35 + 15000.0;
        fuelStorage.setLastMaintenanceCost(cost);
        totalCost += cost;
        log(String.format("Паливне сховище %s (%d л): розраховано вартість обслуговування = %.2f грн.",
                fuelStorage.getTankId(), fuelStorage.getCapacityLiters(), cost));
    }

    public double getTotalCost() {
        return totalCost;
    }

    private void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [MaintenanceCostVisitor] %s%n", time, message);
    }
}