package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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

    // Comprueba que una estacion valida que se registre correctamente en el arbol y en el grafo
    @Test
    void debeRegistrarUnaNuevaEstacion() {
        
        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        assertNotNull(servicio.getArbol().buscar("E13"));
        assertTrue(servicio.getGrafo().existeVertice("E13"));
        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que no se permita registrar una estacion cuyo identificador ya existe
    @Test
    void noDebeRegistrarUnaEstacionDuplicada() {

        Estacion duplicada = new Estacion(
            "E01", 
            "Estacion duplicada", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(duplicada, "Z01"));

    }

    // Comprueba que no se permita registrar una estacion en una zona que no existe
    @Test
    void noDebeRegistrarEnUnaZonaInexistente() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, "Z99"));

        assertNull(servicio.getArbol().buscar("E13"));
        assertFalse(servicio.getGrafo().existeVertice("E13"));

    }

    // Comprueba que no se permite utilizar como zona un identificador que corresponde a una estacion
    @Test
    void noDebeRegistrarUnaEstacionDentroDeOtraEstacion() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, "E01"));

    }

    // Comprueba que no se acepten estaciones nulas
    @Test
    void noDebeRegistrarUnaEstacionNula() {
        assertFalse(servicio.registrarEstacion(null, "Z01"));
    }

    // Comprueba que no se acepte un identificador de zona nulo o vacio
    @Test
    void noDebeRegistrarConUnIdentificadorDeZonaInvalido() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, null));
        assertFalse(servicio.registrarEstacion(nueva, ""));
        assertFalse(servicio.registrarEstacion(nueva, "   "));

    }

}
