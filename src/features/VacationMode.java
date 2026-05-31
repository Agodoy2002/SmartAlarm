package features;

import manager.AlarmManager;
import model.Alarm;

import java.time.LocalDate;

/**
 * Modo vacaciones: suspende todas las alarmas durante un período.
 */
public class VacationMode {

    private boolean active;
    private LocalDate startDate;
    private LocalDate endDate;

    public VacationMode() {
        this.active = false;
    }

    public void activate(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            System.out.println("[VACACIONES] Error: la fecha de inicio no puede ser posterior a la de fin.");
            return;
        }
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = true;
        System.out.println("[VACACIONES] Modo vacaciones activado del "
                + startDate + " al " + endDate);
    }

    public void deactivate() {
        this.active = false;
        System.out.println("[VACACIONES] Modo vacaciones desactivado. Alarmas restauradas.");
    }

    public boolean isActive() {
        if (!active) return false;
        LocalDate today = LocalDate.now();
        return !today.isBefore(startDate) && !today.isAfter(endDate);
    }

    /**
     * Comprueba si una alarma está suspendida por el modo vacaciones.
     */
    public boolean isAlarmSuppressed(Alarm alarm) {
        return isActive() && alarm.isActive();
    }

    public void printStatus() {
        if (!active) {
            System.out.println("[VACACIONES] Modo vacaciones inactivo.");
        } else {
            System.out.println("[VACACIONES] Activo del " + startDate + " al " + endDate
                    + " | ¿Hoy activo? " + isActive());
        }
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}