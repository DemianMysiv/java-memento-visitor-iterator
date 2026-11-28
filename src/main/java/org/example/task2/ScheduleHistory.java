package org.example.task2;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class ScheduleHistory {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final Map<String, ScheduleMemento> snapshots = new LinkedHashMap<>();

    public void saveSnapshot(ScheduleMemento memento) {
        snapshots.put(memento.getName(), memento);
        log("Збережено варіант '" + memento.getName() + "' (мітка часу: " + memento.getCreatedAt() + ").");
    }

    public ScheduleMemento getSnapshot(String versionName) {
        ScheduleMemento memento = snapshots.get(versionName);
        if (memento == null) {
            throw new IllegalArgumentException("Збережений варіант не знайдено: " + versionName);
        }
        log("Видано збережений варіант '" + versionName + "' для відновлення.");
        return memento;
    }

    public void printAvailableSnapshots() {
        log("Доступні збережені варіанти в історії:");
        for (ScheduleMemento memento : snapshots.values()) {
            log("  * '" + memento.getName() + "' (створено о " + memento.getCreatedAt() + ")");
        }
    }

    private void log(String message) {
        String time = LocalTime.now().format(TIME_FORMATTER);
        System.out.printf("[%s] [ScheduleHistory] %s%n", time, message);
    }
}