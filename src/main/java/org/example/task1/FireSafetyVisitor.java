package org.example.task1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FireSafetyVisitor implements AirportVisitor {
    @Override
    public void visitRunway(Runway runway) {
        runway.setFireSafetyStatus("ПРОЙДЕНО (пінне гасіння справне)");
        log("ЗПС " + runway.getCode() + ": перевірку пожежної безпеки пройдено.");
    }

    @Override
    public void visitTerminal(Terminal terminal) {
        terminal.setFireSafetyStatus("ПРОЙДЕНО (сигналізація та евакуаційні виходи в нормі)");
        log("Термінал " + terminal.getName() + ": перевірку пожежної безпеки пройдено.");
    }

    @Override
    public void visitJetBridge(JetBridge jetBridge) {
        String status = jetBridge.getCyclesCount() > 5000
                ? "ПОТРЕБУЄ УВАГИ (замінити вогнегасники)"
                : "ПРОЙДЕНО";
        jetBridge.setFireSafetyStatus(status);
        log("Телетрап " + jetBridge.getId() + ": результат пожежної перевірки — " + status + ".");
    }

    @Override
    public void visitFuelStorage(FuelStorage fuelStorage) {
        fuelStorage.setFireSafetyStatus("ПРОЙДЕНО (підвищений клас захисту, датчики активні)");
        log("Паливне сховище " + fuelStorage.getTankId() + ": перевірку пожежної безпеки пройдено.");
    }

    private void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [FireSafetyVisitor] %s%n", time, message);
    }
}