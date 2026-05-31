package manager;

import model.Alarm;
import model.AlarmCategory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Gestiona el ciclo de vida completo de las alarmas.
 */
public class AlarmManager {

    private static final int MAX_ALARMS = 20;
    private List<Alarm> alarms;
    private SnoozeManager snoozeManager;

    public AlarmManager() {
        this.alarms = new ArrayList<>();
        this.snoozeManager = new SnoozeManager(5, 3);
    }

    public boolean addAlarm(Alarm alarm) {
        if (alarms.size() >= MAX_ALARMS) {
            System.out.println("[MANAGER] Límite de alarmas alcanzado (" + MAX_ALARMS + ")");
            return false;
        }
        List<String> conflicts = checkConflicts(alarm);
        if (!conflicts.isEmpty()) {
            System.out.println("[MANAGER] Aviso de conflicto: " + conflicts);
        }
        alarms.add(alarm);
        System.out.println("[MANAGER] Alarma añadida: " + alarm);
        return true;
    }

    public boolean removeAlarm(String id) {
        Optional<Alarm> found = findById(id);
        if (found.isEmpty()) {
            System.out.println("[MANAGER] No existe alarma con ID: " + id);
            return false;
        }
        alarms.remove(found.get());
        System.out.println("[MANAGER] Alarma eliminada: " + id);
        return true;
    }

    public boolean enableAlarm(String id) {
        return setAlarmActive(id, true);
    }

    public boolean disableAlarm(String id) {
        return setAlarmActive(id, false);
    }

    private boolean setAlarmActive(String id, boolean active) {
        Optional<Alarm> found = findById(id);
        if (found.isEmpty()) {
            System.out.println("[MANAGER] No existe alarma con ID: " + id);
            return false;
        }
        found.get().setActive(active);
        System.out.println("[MANAGER] Alarma " + id + (active ? " activada" : " desactivada"));
        return true;
    }

    /**
     * Devuelve las alarmas activas ordenadas por próximo disparo.
     */
    public List<Alarm> getUpcomingAlarms() {
        List<Alarm> upcoming = new ArrayList<>();
        for (Alarm a : alarms) {
            if (a.isActive()) upcoming.add(a);
        }
        upcoming.sort(Comparator.comparing(Alarm::getNextTriggerTime));
        return upcoming;
    }

    /**
     * Detecta alarmas que suenan en el mismo minuto.
     */
    public List<String> checkConflicts(Alarm newAlarm) {
        List<String> conflicts = new ArrayList<>();
        for (Alarm existing : alarms) {
            if (!existing.isActive()) continue;
            if (existing.getHour() == newAlarm.getHour()
                    && existing.getMinute() == newAlarm.getMinute()) {
                boolean dayOverlap = newAlarm.getRepeatDays().isEmpty()
                        || existing.getRepeatDays().isEmpty()
                        || existing.getRepeatDays().stream()
                            .anyMatch(newAlarm.getRepeatDays()::contains);
                if (dayOverlap) {
                    conflicts.add("Conflicto con: '" + existing.getName() + "'");
                }
            }
        }
        return conflicts;
    }

    public boolean snoozeAlarm(String id) {
        Optional<Alarm> found = findById(id);
        if (found.isEmpty()) return false;
        return snoozeManager.snooze(found.get());
    }

    public void stopAlarm(String id) {
        Optional<Alarm> found = findById(id);
        found.ifPresent(Alarm::stop);
    }

    public List<Alarm> getAlarmsByCategory(AlarmCategory category) {
        List<Alarm> result = new ArrayList<>();
        for (Alarm a : alarms) {
            if (a.getCategory() == category) result.add(a);
        }
        return result;
    }

    public void printUpcomingAlarms() {
        List<Alarm> upcoming = getUpcomingAlarms();
        System.out.println("\n===== PRÓXIMAS ALARMAS =====");
        if (upcoming.isEmpty()) {
            System.out.println("No hay alarmas activas.");
        } else {
            upcoming.forEach(a -> System.out.println("  " + a
                    + " | Próximo: " + a.getNextTriggerTime()));
        }
        System.out.println("============================\n");
    }

    public Optional<Alarm> findById(String id) {
        return alarms.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public List<Alarm> getAllAlarms() { return alarms; }
    public SnoozeManager getSnoozeManager() { return snoozeManager; }
}