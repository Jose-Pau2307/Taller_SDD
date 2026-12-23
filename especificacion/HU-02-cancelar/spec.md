# HU-02 · Cancelar la reserva de un laboratorio

**Como** estudiante **quiero** cancelar mi reserva un laboratorio **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando solicita cancelarla con al menos 1 hora de anticipación respecto al inicio (incluyendo exactamente 1 hora antes), entonces la reserva se cancela, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando solicita cancelarla con menos de 1 hora de anticipación respecto al inicio (o una vez iniciada), entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación.».
- **CA-08 · Reserva de otro estudiante.** Dado que existe una reserva activa a nombre de otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe (o ya fue cancelada), cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe.».

## Fuera de alcance

- Cancelaciones masivas o por lote.
- Reprogramación directa de horario sin cancelar y volver a reservar.
