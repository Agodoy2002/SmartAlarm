# Especificación de Casos de Uso — SmartAlarm

---

## CU-01: Crear Alarma

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Crear alarma |
| **Objetivo** | Permitir al usuario crear una nueva alarma con hora, nombre, días, categoría y sonido |
| **Actor principal** | Usuario |
| **Precondiciones** | El sistema está en funcionamiento |
| **Postcondiciones** | La alarma queda almacenada e inactiva por defecto |

**Flujo principal:**
1. El usuario proporciona hora y minuto
2. El usuario asigna un nombre o etiqueta
3. El usuario selecciona días de repetición
4. El usuario elige categoría (WORK, STUDY, SPORT, MEDICINE, PERSONAL)
5. El usuario configura perfil de sonido y volumen
6. El sistema valida que no exista conflicto con otra alarma
7. El sistema almacena la alarma con estado inactivo

**Flujos alternativos:**
- **4a.** Si no se especifica categoría → se asigna PERSONAL por defecto
- **6a.** Si existe conflicto → el sistema avisa pero permite continuar
- **7a.** Si se supera el límite de 20 alarmas → el sistema rechaza la creación

**Postcondiciones:**
- La alarma existe en el sistema con un ID único generado automáticamente
- La alarma está desactivada hasta que el usuario la active explícitamente

**Reglas de negocio:**
- Hora válida: 0–23, Minuto válido: 0–59
- El nombre no puede estar vacío
- Máximo 20 alarmas simultáneas en el sistema

---

## CU-02: Eliminar Alarma

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Eliminar alarma |
| **Objetivo** | Borrar permanentemente una alarma existente del sistema |
| **Actor principal** | Usuario |
| **Precondiciones** | Existe al menos una alarma creada en el sistema |
| **Postcondiciones** | La alarma es eliminada definitivamente del sistema |

**Flujo principal:**
1. El usuario indica el ID de la alarma a eliminar
2. El sistema localiza la alarma por su ID
3. El sistema elimina la alarma de la lista
4. El sistema confirma la eliminación

**Flujos alternativos:**
- **2a.** Si no existe ninguna alarma con ese ID → el sistema muestra un mensaje de error descriptivo y no realiza ninguna acción

**Reglas de negocio:**
- No se puede recuperar una alarma eliminada
- El ID debe corresponder a una alarma existente

---

## CU-03: Activar / Desactivar Alarma

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Activar/Desactivar alarma |
| **Objetivo** | Cambiar el estado activo de una alarma sin eliminarla |
| **Actor principal** | Usuario |
| **Precondiciones** | La alarma existe en el sistema |
| **Postcondiciones** | El estado activo de la alarma cambia al estado opuesto o al solicitado |

**Flujo principal:**
1. El usuario indica el ID de la alarma y la acción deseada (activar o desactivar)
2. El sistema localiza la alarma
3. El sistema actualiza el estado de la alarma
4. El sistema confirma el cambio

**Flujos alternativos:**
- **2a.** Si no existe la alarma → el sistema muestra error
- **3a.** Si el modo vacaciones está activo → la alarma cambia de estado internamente pero no sonará durante el período de vacaciones

**Reglas de negocio:**
- Una alarma desactivada no suena aunque llegue su hora
- El cambio de estado es inmediato

---

## CU-04: Posponer Alarma (Snooze)

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Posponer alarma |
| **Objetivo** | Retrasar la alarma activa un número de minutos configurado |
| **Actor principal** | Usuario |
| **Precondiciones** | La alarma está sonando actualmente |
| **Postcondiciones** | La alarma vuelve a sonar después del tiempo de snooze configurado |

**Flujo principal:**
1. La alarma está activa y sonando
2. El usuario solicita posponer (snooze)
3. El sistema verifica que no se ha superado el límite máximo de snoozes
4. El sistema reprograma la alarma N minutos después (por defecto 5 minutos)
5. El sistema registra el snooze en el contador de la alarma
6. El snooze queda registrado en el perfil de sueño del usuario

**Flujos alternativos:**
- **3a.** Si se ha alcanzado el límite máximo de snoozes (por defecto 3) → el sistema informa al usuario y no permite más snoozes. La alarma debe detenerse o seguir sonando según configuración.

**Reglas de negocio:**
- Duración de snooze: configurable, por defecto 5 minutos
- Máximo de snoozes por alarma: configurable, por defecto 3
- Cada snooze queda registrado para las estadísticas de sueño

---

## CU-05: Detener Alarma

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Detener alarma |
| **Objetivo** | Parar completamente una alarma que está sonando |
| **Actor principal** | Usuario |
| **Precondiciones** | La alarma está sonando o pospuesta |
| **Postcondiciones** | La alarma deja de sonar y su contador de snooze se resetea |

**Flujo principal:**
1. La alarma está sonando
2. El usuario solicita detener la alarma
3. El sistema detiene el sonido
4. El sistema resetea el contador de snooze a 0
5. El sistema marca la alarma como no pospuesta

**Reglas de negocio:**
- Detener una alarma no la elimina ni la desactiva
- La alarma volverá a sonar en su próxima programación

---

## CU-06: Consultar Próximas Alarmas

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Consultar próximas alarmas |
| **Objetivo** | Mostrar las alarmas activas ordenadas cronológicamente por su próximo disparo |
| **Actor principal** | Usuario |
| **Precondiciones** | El sistema está en funcionamiento |
| **Postcondiciones** | Se muestra la lista de alarmas activas ordenada |

**Flujo principal:**
1. El usuario solicita ver las próximas alarmas
2. El sistema filtra únicamente las alarmas activas
3. El sistema calcula el próximo tiempo de disparo de cada una
4. El sistema ordena las alarmas cronológicamente
5. El sistema muestra la lista ordenada con hora y días de repetición

**Flujos alternativos:**
- **2a.** Si no hay alarmas activas → el sistema informa que no hay alarmas activas
- **2b.** Si el modo vacaciones está activo → se indica que las alarmas están suspendidas temporalmente

**Reglas de negocio:**
- Solo se muestran alarmas con estado activo = true
- Las alarmas suspendidas por modo vacaciones se muestran como suspendidas

---

## CU-07: Activar Modo Vacaciones

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Activar modo vacaciones |
| **Objetivo** | Suspender temporalmente todas las alarmas durante un período definido |
| **Actor principal** | Usuario |
| **Precondiciones** | El sistema está en funcionamiento |
| **Postcondiciones** | Todas las alarmas quedan suspendidas durante el período indicado |

**Flujo principal:**
1. El usuario activa el modo vacaciones indicando fecha de inicio y fecha de fin
2. El sistema valida que la fecha de inicio no sea posterior a la de fin
3. El sistema activa el modo vacaciones con las fechas indicadas
4. Durante el período ninguna alarma suena, independientemente de su estado
5. Al finalizar el período el sistema desactiva automáticamente el modo vacaciones

**Flujos alternativos:**
- **2a.** Si la fecha de inicio es posterior a la de fin → el sistema muestra error y no activa el modo vacaciones

**Reglas de negocio:**
- Las alarmas no se eliminan ni se desactivan, solo se suspenden
- El modo vacaciones tiene prioridad sobre cualquier alarma activa
- Se puede desactivar manualmente antes de la fecha de fin

---

## CU-08: Usar Despertar Circadiano

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Activar despertar circadiano |
| **Objetivo** | Iniciar una secuencia de despertar gradual antes de la hora programada |
| **Actor principal** | Usuario |
| **Precondiciones** | El modo circadiano está habilitado en el sistema |
| **Postcondiciones** | El sistema simula incremento gradual de brillo y volumen hasta la hora de la alarma |

**Flujo principal:**
1. El usuario habilita el modo circadiano
2. El usuario configura la ventana de despertar (minutos antes de la alarma)
3. Cuando llega el momento, el sistema inicia la secuencia gradual
4. El brillo aumenta progresivamente de 0% a 100%
5. El volumen del sonido aumenta progresivamente
6. Al llegar a la hora exacta la alarma suena al volumen completo

**Flujos alternativos:**
- **2a.** Si la ventana es menor de 5 minutos → el sistema ajusta al mínimo de 5 minutos
- **2b.** Si la ventana es mayor de 60 minutos → el sistema ajusta al máximo de 60 minutos

**Reglas de negocio:**
- Ventana mínima: 5 minutos
- Ventana máxima: 60 minutos
- El brillo va de 0% a 100% de forma escalonada
- El volumen va del volumen inicial al volumen objetivo de forma escalonada

---

## CU-09: Consultar Perfil de Sueño

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Consultar perfil de sueño |
| **Objetivo** | Ver estadísticas de despertares, snoozes y puntualidad del usuario |
| **Actor principal** | Usuario |
| **Precondiciones** | Existe al menos un registro de despertar en el sistema |
| **Postcondiciones** | Se muestra el resumen estadístico del perfil de sueño |

**Flujo principal:**
1. El usuario solicita ver su perfil de sueño
2. El sistema recupera todos los registros de despertar
3. El sistema calcula el total de snoozes acumulados
4. El sistema calcula la puntualidad media en minutos
5. El sistema muestra el resumen completo con el detalle de cada registro

**Flujos alternativos:**
- **2a.** Si no hay registros → el sistema informa que no hay datos disponibles aún

**Reglas de negocio:**
- La puntualidad se mide en minutos: negativo significa levantarse antes, positivo significa levantarse tarde
- Cada snooze realizado queda registrado automáticamente

---

## CU-10: Asignar Categoría a Alarma

| Campo | Descripción |
|-------|-------------|
| **Nombre** | Asignar categoría a alarma |
| **Objetivo** | Clasificar una alarma dentro de una categoría predefinida |
| **Actor principal** | Usuario |
| **Precondiciones** | La alarma existe en el sistema |
| **Postcondiciones** | La alarma queda clasificada en la categoría seleccionada |

**Flujo principal:**
1. El usuario selecciona una alarma existente
2. El usuario elige una categoría: WORK, STUDY, SPORT, MEDICINE o PERSONAL
3. El sistema asigna la categoría a la alarma
4. El usuario puede filtrar alarmas por categoría

**Reglas de negocio:**
- Solo se permiten las categorías definidas en el enum AlarmCategory
- Si no se especifica categoría al crear la alarma, se asigna PERSONAL por defecto
- Una alarma solo puede pertenecer a una categoría a la vez