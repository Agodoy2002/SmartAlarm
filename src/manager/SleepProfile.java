package manager;

import model.Alarm;
import model.SleepRecord;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Registra y analiza estadísticas de sueño del usuario.
 */
public class SleepProfile {

    private List<SleepRecord> records;

    public SleepProfile() {
        this.records = new ArrayList<>();
    }

    /**
     * Registra un despertar.
     */
    public void registerWakeUp(Alarm alarm, LocalDateTime actualWakeTime) {
        LocalDateTime scheduled = LocalDateTime.now()
                .withHour(alarm.getHour())
                .withMinute(alarm.getMinute())
                .withSecond(0).withNano(0);

        SleepRecord record = new SleepRecord(
                alarm.getId(),
                alarm.getName(),
                scheduled,
                actualWakeTime,
                alarm.getSnoozeCount()
        );
        records.add(record);
        System.out.println("[PERFIL] Despertar registrado para: " + alarm.getName());
    }

    public int getTotalSnoozeCount() {
        return records.stream().mapToInt(SleepRecord::getSnoozeCount).sum();
    }

    public double getAveragePunctuality() {
        if (records.isEmpty()) return 0;
        return records.stream()
                .mapToLong(SleepRecord::getPunctualityMinutes)
                .average()
                .orElse(0);
    }

    public void printSummary() {
        System.out.println("\n===== PERFIL DE SUEÑO =====");
        if (records.isEmpty()) {
            System.out.println("Sin registros aún.");
            return;
        }
        System.out.println("Total despertares registrados: " + records.size());
        System.out.println("Total snoozes acumulados: " + getTotalSnoozeCount());
        System.out.printf("Puntualidad media: %.1f minutos%n", getAveragePunctuality());
        System.out.println("\nDetalle:");
        records.forEach(r -> System.out.println("  " + r));
        System.out.println("===========================\n");
    }

    public List<SleepRecord> getRecords() { return records; }
}