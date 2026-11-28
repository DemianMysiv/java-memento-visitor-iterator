package org.example.task1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AviationAuthorityReportVisitor implements AirportVisitor {
    private final List<String> reportLines = new ArrayList<>();

    @Override
    public void visitRunway(Runway runway) {
        runway.setLastReportTag("SAA-2026-OK");
        String entry = String.format("ЗПС %s | довжина: %d м | пожежна: %s",
                runway.getCode(), runway.getLengthMeters(), runway.getFireSafetyStatus());
        reportLines.add(entry);
        log("Додано до звіту Державіаслужби: " + entry);
    }

    @Override
    public void visitTerminal(Terminal terminal) {
        terminal.setLastReportTag("SAA-2026-OK");
        String entry = String.format("Термінал %s | площа: %d м² | виходів: %d | пожежна: %s",
                terminal.getName(), terminal.getAreaSqM(), terminal.getGatesCount(), terminal.getFireSafetyStatus());
        reportLines.add(entry);
        log("Додано до звіту Державіаслужби: " + entry);
    }

    @Override
    public void visitJetBridge(JetBridge jetBridge) {
        jetBridge.setLastReportTag("SAA-2026-OK");
        String entry = String.format("Телетрап %s | циклів: %d | пожежна: %s",
                jetBridge.getId(), jetBridge.getCyclesCount(), jetBridge.getFireSafetyStatus());
        reportLines.add(entry);
        log("Додано до звіту Державіаслужби: " + entry);
    }

    @Override
    public void visitFuelStorage(FuelStorage fuelStorage) {
        fuelStorage.setLastReportTag("SAA-2026-OK");
        String entry = String.format("Паливне сховище %s | об'єм: %d л | пожежна: %s",
                fuelStorage.getTankId(), fuelStorage.getCapacityLiters(), fuelStorage.getFireSafetyStatus());
        reportLines.add(entry);
        log("Додано до звіту Державіаслужби: " + entry);
    }

    public List<String> getReportLines() {
        return List.copyOf(reportLines);
    }

    private void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [AviationAuthorityReportVisitor] %s%n", time, message);
    }
}