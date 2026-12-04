package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.model.ElementoJerarquico;
import co.edu.udec.model.Estacion;
import co.edu.udec.model.Zona;
import co.edu.udec.structures.tree.GeneralTree;

public class ArbolTransporteFactoryTest {

    private GeneralTree arbol;

    @BeforeEach
    void setUp() {
        arbol = ArbolTransporteFactory.crearArbol();
    }

    @Test
    void debeCrearDieciseisNodos() {
        assertEquals(16, arbol.recorridoBFS().size());
    }

    @Test
    void debeCrearUnArbolConAlturaDos() {
        assertEquals(2, arbol.obtenerAltura());
    }

    @Test
    void debeCrearLasTresZonas() {
        assertInstanceOf(Zona.class, arbol.buscar("Z01"));
        assertInstanceOf(Zona.class, arbol.buscar("Z02"));
        assertInstanceOf(Zona.class, arbol.buscar("Z03"));
    }

    @Test
    void cadaZonaDebeTenerCuatroEstaciones() {
        assertEquals(4, arbol.obtenerHijos("Z01").size());
        assertEquals(4, arbol.obtenerHijos("Z02").size());
        assertEquals(4, arbol.obtenerHijos("Z03").size());
    }

    @Test
    void debeRegistrarLasDoceEstaciones() {
        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);
            assertInstanceOf(Estacion.class, arbol.buscar(id));
        }
    }

    @Test
    void lasZonasDebenDependerDeLaRaiz() {
        assertEquals("S00", arbol.obtenerPadre("Z01").getId());
        assertEquals("S00", arbol.obtenerPadre("Z02").getId());
        assertEquals("S00", arbol.obtenerPadre("Z03").getId());
    }

    @Test
    void lasEstacionesDebenEstarEnElNivelDos() {
        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);
            assertEquals(2, arbol.obtenerNivel(id));
        }
    }

    @Test
    void lasEstacionesDebenPertenecerASuZona() {
        verificarZona("Z01", List.of("E01", "E02", "E03", "E04"));
        verificarZona("Z02", List.of("E05", "E06", "E07", "E08"));
        verificarZona("Z03", List.of("E09", "E10", "E11", "E12"));
    }

    @Test
    void lasEstacionesDebenEstarActivas() {
        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);
            Estacion estacion = (Estacion) arbol.buscar(id);

            assertTrue(estacion.isActiva());
        }
    }

    // Comprueba que las estaciones indicadas esten registradas bajo la zona correspondiente
     
    private void verificarZona(String idZona, List<String> idsEstaciones) {
        List<ElementoJerarquico> hijos = arbol.obtenerHijos(idZona);

        for (String idEstacion : idsEstaciones) {
            assertTrue(
                hijos.stream().anyMatch(estacion -> estacion.getId().equals(idEstacion)),
                "La estación " + idEstacion + " debe pertenecer a " + idZona
            );
        }
    }

}
