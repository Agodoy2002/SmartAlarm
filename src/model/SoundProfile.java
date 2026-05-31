package model;

/**
 * Perfil de sonido de una alarma: nombre, volumen y si es gradual.
 */
public class SoundProfile {

    private String soundName;
    private int volume; // 0-100
    private boolean gradualIncrease;
    private int currentVolume;
    private static final int VOLUME_STEP = 5;

    public SoundProfile(String soundName, int volume, boolean gradualIncrease) {
        this.soundName = soundName;
        this.volume = clampVolume(volume);
        this.gradualIncrease = gradualIncrease;
        this.currentVolume = gradualIncrease ? 0 : this.volume;
    }

    public void play() {
        System.out.println("[SONIDO] Reproduciendo: " + soundName + " al " + currentVolume + "%");
    }

    public void stop() {
        System.out.println("[SONIDO] Detenido: " + soundName);
        this.currentVolume = gradualIncrease ? 0 : volume;
    }

    public void increaseVolumeStep() {
        if (gradualIncrease && currentVolume < volume) {
            currentVolume = Math.min(currentVolume + VOLUME_STEP, volume);
            System.out.println("[SONIDO] Volumen subiendo: " + currentVolume + "%");
        }
    }

    private int clampVolume(int v) {
        return Math.max(0, Math.min(100, v));
    }

    // Getters y setters
    public String getSoundName() { return soundName; }
    public void setSoundName(String soundName) { this.soundName = soundName; }
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = clampVolume(volume); }
    public boolean isGradualIncrease() { return gradualIncrease; }
    public void setGradualIncrease(boolean gradualIncrease) { this.gradualIncrease = gradualIncrease; }
    public int getCurrentVolume() { return currentVolume; }
}