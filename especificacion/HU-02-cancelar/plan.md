# Plan técnico · HU-02

## Decisiones

- Método en ServicioReservas: public void cancelar(int idReserva, String estudiante, LocalDateTime ahora).
- La cancelación trabaja sobre la lista en memoria de reservas activas (sin base de datos en esta versión).
- Datos inválidos (CA-09, reserva inexistente) lanzan IllegalArgumentException; conflictos con el estado o reglas de cancelación (CA-07, cancelación tardía; CA-08, reserva de otro estudiante) lanzan IllegalStateException.
- Constante MIN_HORAS_ANTICIPACION_CANCELACION = 1 (o reutilizar la regla de anticipación mínima) para no repetir números mágicos.
- Al cancelar con éxito (CA-06), se elimina/retira la reserva de la lista activa para liberar el laboratorio y descontar el límite del estudiante.

## Pruebas

- Archivo `src/test/java/reservas/CancelarTest.java`, al menos una prueba por criterio (CA-06 a CA-09) usando fechas fijas y // Verifica: CA-xx[cite: 28, 30].
