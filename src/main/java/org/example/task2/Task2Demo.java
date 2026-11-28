package org.example.task2;

public class Task2Demo {
    public static void run() {
        ScheduleEditor editor = new ScheduleEditor();
        ScheduleHistory history = new ScheduleHistory();

        System.out.println("=== ЕТАП 1: Складання базового розкладу з 4 рейсів ===");
        editor.addFlight("PS-101", "08:00", "A1", "RWY-18L");
        editor.addFlight("PS-202", "09:15", "A3", "RWY-18L");
        editor.addFlight("LH-303", "10:30", "B2", "RWY-18R");
        editor.addFlight("LO-404", "11:45", "B4", "RWY-18R");
        editor.printSchedule("Початковий розклад (ДО збереження)");
        history.saveSnapshot(editor.save("базовий"));

        System.out.println("\n=== ЕТАП 2: Внесення змін -> збереження 'ранковий пік' -> ризиковані зміни ===");
        editor.rescheduleFlight("PS-101", "08:25");
        editor.changeGate("PS-202", "C1");
        editor.changeRunway("LH-303", "RWY-18L");
        editor.printSchedule("Розклад після першої серії змін");
        history.saveSnapshot(editor.save("ранковий пік"));

        System.out.println("\n--- Внесення додаткових ризикованих змін ---");
        editor.rescheduleFlight("LO-404", "14:00");
        editor.changeGate("PS-101", "D5");
        editor.changeRunway("PS-101", "RWY-18R");
        editor.printSchedule("Розклад після ризикованих змін (ДО відновлення)");

        history.printAvailableSnapshots();

        System.out.println("\n=== ЕТАП 3: Відновлення 'базовий', а потім 'ранковий пік' ===");
        editor.restore(history.getSnapshot("базовий"));
        editor.printSchedule("Розклад ПІСЛЯ відновлення варіанта 'базовий'");

        editor.restore(history.getSnapshot("ранковий пік"));
        editor.printSchedule("Розклад ПІСЛЯ відновлення варіанта 'ранковий пік'");
    }
}