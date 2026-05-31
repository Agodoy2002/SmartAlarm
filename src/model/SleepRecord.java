package model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Registro de una sesión de despertar para estadísticas de sueño.
 */
public class SleepRecord {

    private String alarmId;
    private String alarmName;
    private LocalDateTime scheduledTime;
    private LocalDateTime actualWakeTime;
    private int snoozeCount;

    public SleepRecord(String alarmId, String alarmName,
                       LocalDateTime scheduledTime,
                       LocalDateTime actualWakeTime,
                       int snoozeCount) {
        this.alarmId = alarmId;
        this.alarmName = alarmName;
        this.scheduledTime = scheduledTime;
        this.actualWakeTime = actualWakeTime;
        this.snoozeCount = snoozeCount;
    }

    /**
     * Minutos de diferencia entre hora programada y hora real.
     * Negativo = se levantó antes. Positivo = se levantó tarde.
     */
    public long getPunctualityMinutes() {
        return ChronoUnit.MINUTES.between(scheduledTime, actualWakeTime);
    }

    public String getAlarmId() { return alarmId; }
    public String getAlarmName() { return alarmName; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public LocalDateTime getActualWakeTime() { return actualWakeTime; }
    public int getSnoozeCount() { return snoozeCount; }

    @Override
    public String toString() {
        return "Alarma: " + alarmName + " | Programada: " + scheduledTime
                + " | Real: " + actualWakeTime
                + " | Snoozes: " + snoozeCount
                + " | Diferencia: " + getPunctualityMinutes() + " min";
    }
}