package features;

import model.Alarm;

/**
 * Despertar circadiano: aumenta brillo y volumen gradualmente
 * antes de que suene la alarma.
 */
public class CircadianMode {

    private boolean enabled;
    private int wakeWindowMinutes;
    private int currentBrightness;
    private int targetBrightness;
    private static final int BRIGHTNESS_STEP = 10;
    private static final int MIN_WINDOW = 5;
    private static final int MAX_WINDOW = 60;

    public CircadianMode(int wakeWindowMinutes) {
        this.enabled = false;
        this.wakeWindowMinutes = clampWindow(wakeWindowMinutes);
        this.currentBrightness = 0;
        this.targetBrightness = 100;
    }

    public void enable() {
        this.enabled = true;
        System.out.println("[CIRCADIANO] Modo activado. Ventana: "
                + wakeWindowMinutes + " minutos antes de la alarma.");
    }

    public void disable() {
        this.enabled = false;
        System.out.println("[CIRCADIANO] Modo desactivado.");
    }

    /**
     * Inicia la secuencia de despertar gradual para una alarma.
     */
    public void startWakeSequence(Alarm alarm) {
        if (!enabled) {
            System.out.println("[CIRCADIANO] No está activado.");
            return;
        }
        System.out.println("\n[CIRCADIANO] Iniciando secuencia de despertar para: "
                + alarm.getName());
        System.out.println("[CIRCADIANO] Sonidos relajantes activados 🎵");
        currentBrightness = 0;

        // Simula los pasos de brillo y volumen
        while (currentBrightness < targetBrightness) {
            simulateBrightnessIncrease();
            alarm.getSoundProfile().increaseVolumeStep();
        }
        System.out.println("[CIRCADIANO] Secuencia completada. ¡Hora de despertar!");
        alarm.trigger();
    }

    public void simulateBrightnessIncrease() {
        currentBrightness = Math.min(currentBrightness + BRIGHTNESS_STEP, targetBrightness);
        System.out.println("[CIRCADIANO] Brillo: " + currentBrightness + "%");
    }

    private int clampWindow(int minutes) {
        return Math.max(MIN_WINDOW, Math.min(MAX_WINDOW, minutes));
    }

    public int getCurrentBrightness() { return currentBrightness; }
    public boolean isEnabled() { return enabled; }
    public int getWakeWindowMinutes() { return wakeWindowMinutes; }
    public void setWakeWindowMinutes(int minutes) {
        this.wakeWindowMinutes = clampWindow(minutes);
    }
}