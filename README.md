# 🔔 SmartAlarm

Sistema de alarmas inteligente desarrollado en Java, inspirado en los despertadores de smartphone modernos. Implementa lógica de negocio completa sin interfaz gráfica.

---

## 📋 Descripción del proyecto

SmartAlarm permite gestionar alarmas de forma avanzada: crear, eliminar, activar/desactivar, configurar repetición semanal, posponer (snooze), y mucho más. Incluye funcionalidades avanzadas como despertar circadiano, modo vacaciones y clasificación por categorías.

---

## 🎯 Objetivos

- Gestionar múltiples alarmas con configuración completa
- Detectar conflictos entre alarmas simultáneas
- Registrar estadísticas de sueño del usuario
- Simular un despertar progresivo y natural (modo circadiano)
- Suspender todas las alarmas durante períodos de vacaciones
- Clasificar alarmas por categorías (trabajo, deporte, medicina...)

---

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Java 17
- **IDE:** Visual Studio Code
- **Control de versiones:** Git + GitHub
- **Diagramas UML:** Mermaid
- **Documentación:** Markdown

---

## 🚀 Instalación y ejecución

### Requisitos
- Java JDK 17 instalado
- Visual Studio Code con Extension Pack for Java

### Pasos

1. Clona el repositorio:
```bash
git clone https://github.com/Agodoy2002/SmartAlarm.git
cd SmartAlarm
```

2. Compila el proyecto:
```bash
cd src
javac model/AlarmCategory.java model/SoundProfile.java model/SleepRecord.java model/Alarm.java manager/SnoozeManager.java manager/SleepProfile.java manager/AlarmManager.java features/VacationMode.java features/CircadianMode.java main/Main.java
```

3. Ejecuta:
```bash
java main.Main
```

---

## 📁 Estructura del proyecto

```
SmartAlarm/
├── src/
│   ├── model/
│   │   ├── Alarm.java
│   │   ├── AlarmCategory.java
│   │   ├── SoundProfile.java
│   │   └── SleepRecord.java
│   ├── manager/
│   │   ├── AlarmManager.java
│   │   ├── SnoozeManager.java
│   │   └── SleepProfile.java
│   ├── features/
│   │   ├── CircadianMode.java
│   │   └── VacationMode.java
│   └── main/
│       └── Main.java
├── docs/
│   └── casos-de-uso.md
├── tests/
└── README.md
```

---

## 🏗️ Diseño orientado a objetos

### Clases y responsabilidades

| Clase | Responsabilidad |
|-------|----------------|
| `Alarm` | Representa una alarma individual con todos sus atributos |
| `AlarmManager` | Gestiona el ciclo de vida completo de las alarmas |
| `SnoozeManager` | Controla la lógica de posponer alarmas |
| `SleepProfile` | Registra y analiza estadísticas de sueño |
| `SleepRecord` | Almacena un registro individual de despertar |
| `SoundProfile` | Gestiona el sonido y volumen de cada alarma |
| `AlarmCategory` | Enumeración de categorías disponibles |
| `CircadianMode` | Implementa el despertar gradual circadiano |
| `VacationMode` | Suspende todas las alarmas durante vacaciones |

### Relaciones principales

- `AlarmManager` contiene una lista de `Alarm` (composición)
- `AlarmManager` usa `SnoozeManager` para gestionar snoozes
- Cada `Alarm` tiene un `SoundProfile` y una `AlarmCategory`
- `SleepProfile` contiene una lista de `SleepRecord`
- `CircadianMode` interactúa con `Alarm` y su `SoundProfile`
- `VacationMode` evalúa el estado de cada `Alarm`

---

## 📊 Diagrama de clases UML

```mermaid
classDiagram
    class Alarm {
        -String id
        -String name
        -int hour
        -int minute
        -boolean active
        -List~DayOfWeek~ repeatDays
        -AlarmCategory category
        -SoundProfile soundProfile
        +trigger()
        +stop()
        +incrementSnooze()
        +isActiveToday() boolean
        +getNextTriggerTime() LocalDateTime
    }

    class AlarmManager {
        -List~Alarm~ alarms
        -SnoozeManager snoozeManager
        +addAlarm(Alarm) boolean
        +removeAlarm(String) boolean
        +enableAlarm(String) boolean
        +disableAlarm(String) boolean
        +getUpcomingAlarms() List~Alarm~
        +checkConflicts(Alarm) List~String~
        +snoozeAlarm(String) boolean
    }

    class SoundProfile {
        -String soundName
        -int volume
        -boolean gradualIncrease
        -int currentVolume
        +play()
        +stop()
        +increaseVolumeStep()
    }

    class SnoozeManager {
        -int snoozeDurationMinutes
        -int maxSnoozes
        +snooze(Alarm) boolean
        +resetSnooze(Alarm)
        +getRemainingSnoozes(Alarm) int
    }

    class CircadianMode {
        -boolean enabled
        -int wakeWindowMinutes
        -int currentBrightness
        +enable()
        +disable()
        +startWakeSequence(Alarm)
        +simulateBrightnessIncrease()
    }

    class VacationMode {
        -boolean active
        -LocalDate startDate
        -LocalDate endDate
        +activate(LocalDate, LocalDate)
        +deactivate()
        +isActive() boolean
        +isAlarmSuppressed(Alarm) boolean
    }

    class AlarmCategory {
        <<enumeration>>
        WORK
        STUDY
        SPORT
        MEDICINE
        PERSONAL
    }

    class SleepProfile {
        -List~SleepRecord~ records
        +registerWakeUp(Alarm, LocalDateTime)
        +getTotalSnoozeCount() int
        +getAveragePunctuality() double
        +printSummary()
    }

    class SleepRecord {
        -String alarmId
        -LocalDateTime scheduledTime
        -LocalDateTime actualWakeTime
        -int snoozeCount
        +getPunctualityMinutes() long
    }

    AlarmManager "1" --> "*" Alarm
    AlarmManager "1" --> "1" SnoozeManager
    Alarm "1" --> "1" SoundProfile
    Alarm "1" --> "1" AlarmCategory
    SleepProfile "1" --> "*" SleepRecord
    CircadianMode ..> Alarm : uses
    VacationMode ..> Alarm : evaluates
```

---

## 👤 Diagrama de casos de uso

```mermaid
graph TD
    Usuario(["👤 Usuario"])
    UC1["Crear alarma"]
    UC2["Eliminar alarma"]
    UC3["Activar/Desactivar alarma"]
    UC4["Configurar repetición semanal"]
    UC5["Posponer alarma (snooze)"]
    UC6["Detener alarma"]
    UC7["Consultar próximas alarmas"]
    UC8["Activar modo vacaciones"]
    UC9["Usar despertar circadiano"]
    UC10["Ver perfil de sueño"]
    UC11["Asignar categoría"]

    Usuario --> UC1
    Usuario --> UC2
    Usuario --> UC3
    Usuario --> UC4
    Usuario --> UC5
    Usuario --> UC6
    Usuario --> UC7
    Usuario --> UC8
    Usuario --> UC9
    Usuario --> UC10
    Usuario --> UC11
```

---

## 🤖 Reflexión sobre el uso de IA

### Herramientas utilizadas
- **Claude (Anthropic)** — diseño de clases, generación de código base, documentación

### Prompts utilizados (ejemplos reales)
- *"Diseña un sistema de alarmas inteligente en Java sin interfaz gráfica con las clases Alarm, AlarmManager, SnoozeManager..."*
- *"Implementa el modo circadiano que aumente brillo y volumen gradualmente antes de que suene la alarma"*
- *"Genera el README profesional completo con diagramas Mermaid para el proyecto SmartAlarm"*
- *"Implementa VacationMode que suspenda todas las alarmas entre dos fechas"*

### Qué generó la IA
- Estructura inicial de clases (100% IA, revisado manualmente)
- Lógica de `getNextTriggerTime()` (IA + ajuste manual)
- Diagramas UML en Mermaid (IA)
- README completo (IA + personalización)
- Especificación de casos de uso (IA)

### Qué se validó manualmente
- Que los packages fueran correctos en cada archivo
- Que no hubiera imports innecesarios o incorrectos
- Que la lógica de snooze respetara el límite máximo
- Que el modo vacaciones comparara fechas correctamente
- Que los archivos estuvieran en las carpetas correctas

### Ventajas
- Acelera enormemente la creación de la estructura base
- Genera documentación de calidad profesional
- Sugiere buenas prácticas de diseño orientado a objetos

### Limitaciones
- A veces coloca archivos en paquetes incorrectos
- Hay que revisar siempre la lógica de negocio manualmente
- Los imports a veces necesitan corrección manual

---

## 🔧 Reflexión técnica

### Decisiones de diseño
- Se usó `UUID` para IDs únicos de alarmas evitando duplicados
- `AlarmCategory` es un enum para garantizar valores válidos y evitar errores
- `SnoozeManager` está separado de `Alarm` para respetar el principio de responsabilidad única (SRP)
- `SoundProfile` es independiente para permitir reutilización entre alarmas
- `SleepRecord` almacena cada despertar por separado para facilitar estadísticas

### Problemas encontrados
- Los archivos `SnoozeManager` y `SleepProfile` se crearon en la carpeta incorrecta y hubo que moverlos
- El compilador requiere compilar los archivos en orden de dependencias

### Patrones aplicados
- **SRP (Single Responsibility Principle):** cada clase tiene una única responsabilidad
- **Encapsulación:** todos los atributos son privados con getters/setters controlados
- **Composición sobre herencia:** `AlarmManager` contiene alarmas en lugar de extenderlas

### Mejoras futuras
- Persistencia de datos con ficheros JSON
- Sistema de notificaciones real
- Tests unitarios con JUnit 5
- Interfaz de línea de comandos interactiva
- Integración con API meteorológica para sonidos dinámicos

### Deuda técnica
- Los archivos `.class` compilados deberían ir a una carpeta `out/` separada
- Falta sistema de logging profesional
- Los tests están pendientes de implementar

---

## 📝 Autoevaluación

| Criterio | Peso | Valoración |
|----------|------|------------|
| Diseño orientado a objetos | 25% | ✅ Completo |
| Calidad del código | 20% | ✅ Modular y encapsulado |
| Uso correcto de Git/GitHub | 15% | ✅ Ramas y commits descriptivos |
| Diagramas UML | 15% | ✅ Clases y casos de uso en Mermaid |
| Especificación de casos de uso | 10% | ✅ En /docs/casos-de-uso.md |
| Documentación README | 10% | ✅ Completo y profesional |
| Reflexión sobre IA | 5% | ✅ Detallada y crítica |