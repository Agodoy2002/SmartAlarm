package main;

import features.CircadianMode;
import features.VacationMode;
import manager.AlarmManager;
import manager.SleepProfile;
import model.Alarm;
import model.AlarmCategory;
import model.SoundProfile;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Programa principal que demuestra el funcionamiento del sistema SmartAlarm.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     SMARTALARM - Sistema de Alarmas    ");
        System.out.println("========================================\n");

        // --- Crear gestor principal ---
        AlarmManager manager = new AlarmManager();
        SleepProfile sleepProfile = new SleepProfile();
        CircadianMode circadian = new CircadianMode(20);
        VacationMode vacation = new VacationMode();

        // --- Crear perfiles de sonido ---
        SoundProfile sonidoTrabajo = new SoundProfile("Beep Clásico", 80, false);
        SoundProfile sonidoDeporte = new SoundProfile("Rock Energético", 90, false);
        SoundProfile sonidoRelax   = new SoundProfile("Naturaleza", 60, true);

        // --- Crear alarmas ---
        Alarm alarmatrabajo = new Alarm("Trabajo", 7, 30, AlarmCategory.WORK, sonidoTrabajo);
        alarmatrabajo.setRepeatDays(List.of(
                DayOfWeek.MONDAY, DayOfWeek.TUESDAY,
                DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY));

        Alarm alarmaDeporte = new Alarm("Deporte", 8, 0, AlarmCategory.SPORT, sonidoDeporte);
        alarmaDeporte.setRepeatDays(List.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY));

        Alarm alarmaCircadiana = new Alarm("Despertar Suave", 7, 30, AlarmCategory.PERSONAL, sonidoRelax);
        alarmaCircadiana.setCircadianModeEnabled(true);

        // --- Añadir alarmas ---
        System.out.println("--- Añadiendo alarmas ---");
        manager.addAlarm(alarmatrabajo);
        manager.addAlarm(alarmaDeporte);
        manager.addAlarm(alarmaCircadiana); // conflicto con trabajo

        // --- Activar alarmas ---
        System.out.println("\n--- Activando alarmas ---");
        manager.enableAlarm(alarmatrabajo.getId());
        manager.enableAlarm(alarmaDeporte.getId());
        manager.enableAlarm(alarmaCircadiana.getId());

        // --- Ver próximas alarmas ---
        manager.printUpcomingAlarms();

        // --- Simular que suena una alarma y se pospone ---
        System.out.println("--- Simulando disparo y snooze ---");
        alarmatrabajo.trigger();
        manager.snoozeAlarm(alarmatrabajo.getId());
        manager.snoozeAlarm(alarmatrabajo.getId());
        manager.snoozeAlarm(alarmatrabajo.getId());
        manager.snoozeAlarm(alarmatrabajo.getId()); // debe fallar

        // --- Detener alarma ---
        System.out.println("\n--- Deteniendo alarma ---");
        manager.stopAlarm(alarmatrabajo.getId());

        // --- Registrar despertar en perfil de sueño ---
        System.out.println("\n--- Registrando despertar ---");
        sleepProfile.registerWakeUp(alarmaDeporte, LocalDateTime.now().plusMinutes(10));
        sleepProfile.registerWakeUp(alarmaCircadiana, LocalDateTime.now().plusMinutes(2));
        sleepProfile.printSummary();

        // --- Despertar circadiano ---
        System.out.println("--- Despertar Circadiano ---");
        circadian.enable();
        circadian.startWakeSequence(alarmaCircadiana);

        // --- Modo vacaciones ---
        System.out.println("\n--- Modo Vacaciones ---");
        vacation.activate(LocalDate.now(), LocalDate.now().plusDays(7));
        vacation.printStatus();
        System.out.println("¿Alarma trabajo suprimida? " + vacation.isAlarmSuppressed(alarmaDeporte));

        // --- Alarmas por categoría ---
        System.out.println("\n--- Alarmas por categoría WORK ---");
        manager.getAlarmsByCategory(AlarmCategory.WORK)
               .forEach(System.out::println);

        // --- Desactivar una alarma ---
        System.out.println("\n--- Desactivando alarma de deporte ---");
        manager.disableAlarm(alarmaDeporte.getId());
        manager.printUpcomingAlarms();

        System.out.println("========================================");
        System.out.println("           FIN DE LA DEMO              ");
        System.out.println("========================================");
    }
}