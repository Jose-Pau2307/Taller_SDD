package reservas;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class CancelarTest {

    private ServicioReservas servicio;
    private LocalDateTime inicioReserva;

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
        inicioReserva = LocalDateTime.of(2026, 12, 10, 10, 0);
    }

    @Test
    public void cancelarConUnaHoraDeAnticipacionLiberaLaboratorioYLimite() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioReserva, 2);
        servicio.reservar("ana", "LAB-2", LocalDateTime.of(2026, 12, 10, 14, 0), 1);
        LocalDateTime exactamenteUnaHoraAntes = inicioReserva.minusHours(1);

        servicio.cancelar(reserva.getId(), "ana", exactamenteUnaHoraAntes);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicioReserva, inicioReserva.plusHours(2)));
        assertEquals(1, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMasDeUnaHoraDeAnticipacionLiberaLaboratorio() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioReserva, 1);
        LocalDateTime tresHorasAntes = inicioReserva.minusHours(3);

        servicio.cancelar(reserva.getId(), "ana", tresHorasAntes);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicioReserva, inicioReserva.plusHours(1)));
        assertEquals(0, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMenosDeUnaHoraDeAnticipacionSeRechaza() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioReserva, 1);
        LocalDateTime treintaMinutosAntes = inicioReserva.minusMinutes(30);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", treintaMinutosAntes)
        );

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación.", ex.getMessage());
        assertFalse(servicio.estaLibre("LAB-1", inicioReserva, inicioReserva.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarReservaYaIniciadaSeRechaza() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioReserva, 1);
        LocalDateTime horaYaIniciada = inicioReserva.plusMinutes(15);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", horaYaIniciada)
        );

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación.", ex.getMessage());
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioReserva, 1);
        LocalDateTime dosHorasAntes = inicioReserva.minusHours(2);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "luis", dosHorasAntes)
        );

        assertEquals("Solo quien hizo la reserva puede cancelarla", ex.getMessage());
        assertFalse(servicio.estaLibre("LAB-1", inicioReserva, inicioReserva.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        LocalDateTime dosHorasAntes = inicioReserva.minusHours(2);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", dosHorasAntes)
        );

        assertEquals("La reserva no existe.", ex.getMessage());
    }
}
