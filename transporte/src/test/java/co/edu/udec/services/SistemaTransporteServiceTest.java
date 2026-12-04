package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.model.Estacion;

public class SistemaTransporteServiceTest {

    private SistemaTransporteService servicio;

    @BeforeEach
    void setUp() {
        servicio = new SistemaTransporteService();
    }

    @Test
    void debeInicializarAmbasEstructuras() {
        assertNotNull(servicio.getArbol());
        assertNotNull(servicio.getGrafo());
    }

    @Test
    void debeContenerLasDoceEstacionesEnAmbasEstructuras() {

        assertEquals(12, servicio.getGrafo().obtenerVertices().size());

        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);

            assertInstanceOf(Estacion.class, servicio.getArbol().buscar(id));
            assertTrue(servicio.getGrafo().existeVertice(id));
        }

    }

    @Test
    void debeMantenerLasEstructurasSincronizadas() {
        assertTrue(servicio.estanSincronizadas());
    }

    @Test
    void debeDetectarUnaEstacionQueNoEsteEnElGrafo() {

        servicio.getGrafo().eliminarVertice("E01");

        assertFalse(servicio.estanSincronizadas());

    }

    @Test
    void debeDetectarUnVerticeQueNoEsteEnElArbol() {

        servicio.getGrafo().agregarVertice("E13");

        assertFalse(servicio.estanSincronizadas());
        
    }

}
