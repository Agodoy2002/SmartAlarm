package model;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Representa una alarma individual con toda su configuración.
 */
public class Alarm {

    private String id;
    private String name;
    private int hour;
    private int minute;
    private boolean active;
    private boolean snoozed;
    private int snoozeCount;
    private List<DayOfWeek> repeatDays;
    private AlarmCategory category;
    private SoundProfile soundProfile;
    private boolean circadianModeEnabled;
    private boolean mathChallengeEnabled;

    public Alarm(String name, int hour, int minute, AlarmCategory category, SoundProfile soundProfile) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.hour = hour;
        this.minute = minute;
        this.active = false;
        this.snoozed = false;
        this.snoozeCount = 0;
        this.repeatDays = new ArrayList<>();
        this.category = category;
        this.soundProfile = soundProfile;
        this.circadianModeEnabled = false;
        this.mathChallengeEnabled = false;
    }

    /**
     * Comprueba si la alarma debe sonar hoy.
     */
    public boolean isActiveToday() {
        if (!active) return false;
        if (repeatDays.isEmpty()) return true;
        DayOfWeek today = LocalDateTime.now().getDayOfWeek();
        return repeatDays.contains(today);
    }

    /**
     * Calcula cuándo sonará la próxima vez.
     */
    public LocalDateTime getNextTriggerTime() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime candidate = now.withHour(hour).withMinute(minute).withSecond(0).withNano(0);

        if (repeatDays.isEmpty()) {
            if (candidate.isBefore(now)) candidate = candidate.plusDays(1);
            return candidate;
        }

        for (int i = 0; i < 7; i++) {
            LocalDateTime check = candidate.plusDays(i);
            if (repeatDays.contains(check.getDayOfWeek())) {
                if (check.isAfter(now)) return check;
            }
        }
        return candidate.plusDays(7);
    }

    public void trigger() {
        System.out.println("[ALARMA] ¡Sonando! → " + name + " (" + category + ") a las " + hour + ":" + String.format("%02d", minute));
        soundProfile.play();
    }

    public void stop() {
        System.out.println("[ALARMA] Detenida: " + name);
        soundProfile.stop();
        snoozed = false;
        snoozeCount = 0;
    }

    public void incrementSnooze() {
        snoozeCount++;
        snoozed = true;
    }

    // Getters y setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }
    public int getMinute() { return minute; }
    public void setMinute(int minute) { this.minute = minute; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public boolean isSnoozed() { return snoozed; }
    public void setSnoozed(boolean snoozed) { this.snoozed = snoozed; }
    public int getSnoozeCount() { return snoozeCount; }
    public List<DayOfWeek> getRepeatDays() { return repeatDays; }
    public void setRepeatDays(List<DayOfWeek> repeatDays) { this.repeatDays = repeatDays; }
    public AlarmCategory getCategory() { return category; }
    public void setCategory(AlarmCategory category) { this.category = category; }
    public SoundProfile getSoundProfile() { return soundProfile; }
    public void setSoundProfile(SoundProfile soundProfile) { this.soundProfile = soundProfile; }
    public boolean isCircadianModeEnabled() { return circadianModeEnabled; }
    public void setCircadianModeEnabled(boolean enabled) { this.circadianModeEnabled = enabled; }
    public boolean isMathChallengeEnabled() { return mathChallengeEnabled; }
    public void setMathChallengeEnabled(boolean enabled) { this.mathChallengeEnabled = enabled; }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " → " + hour + ":" + String.format("%02d", minute)
                + " | " + category + " | Activa: " + active
                + " | Días: " + (repeatDays.isEmpty() ? "cada día" : repeatDays);
    }
}