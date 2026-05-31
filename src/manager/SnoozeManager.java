package manager;

import model.Alarm;

/**
 * Gestiona la lógica de posponer alarmas (snooze).
 */
public class SnoozeManager {

    private int snoozeDurationMinutes;
    private int maxSnoozes;

    public SnoozeManager(int snoozeDurationMinutes, int maxSnoozes) {
        this.snoozeDurationMinutes = snoozeDurationMinutes;
        this.maxSnoozes = maxSnoozes;
    }

    /**
     * Intenta posponer una alarma.
     * @return true si se pospuso, false si ya se alcanzó el límite.
     */
    public boolean snooze(Alarm alarm) {
        if (alarm.getSnoozeCount() >= maxSnoozes) {
            System.out.println("[SNOOZE] Límite alcanzado para: " + alarm.getName()
                    + " (máximo " + maxSnoozes + " snoozes)");
            return false;
        }
        alarm.incrementSnooze();
        System.out.println("[SNOOZE] Alarma '" + alarm.getName() + "' pospuesta "
                + snoozeDurationMinutes + " minutos. Snooze "
                + alarm.getSnoozeCount() + "/" + maxSnoozes);
        return true;
    }

    public void resetSnooze(Alarm alarm) {
        alarm.setSnoozed(false);
        System.out.println("[SNOOZE] Reset para: " + alarm.getName());
    }

    public int getRemainingSnoozes(Alarm alarm) {
        return maxSnoozes - alarm.getSnoozeCount();
    }

    public int getSnoozeDurationMinutes() { return snoozeDurationMinutes; }
    public void setSnoozeDurationMinutes(int minutes) { this.snoozeDurationMinutes = minutes; }
    public int getMaxSnoozes() { return maxSnoozes; }
    public void setMaxSnoozes(int maxSnoozes) { this.maxSnoozes = maxSnoozes; }
}