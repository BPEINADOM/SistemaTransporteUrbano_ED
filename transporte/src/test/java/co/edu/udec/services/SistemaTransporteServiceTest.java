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

    // Comprueba que se pueda conectar correctamente dos estaciones existentes
    @Test
    void debeRegistrarUnaConexionEntreEstaciones() {

        assertTrue(servicio.registrarConexion("E01", "E05", 4.5));

        assertTrue(servicio.getGrafo().existeConexion("E01", "E05"));
        assertTrue(servicio.getGrafo().existeConexion("E05", "E01"));

        assertEquals(4.5, servicio.getGrafo().obtenerDistancia("E01", "E05"), 0.0001);

        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que no se permita conectar una estacion consigo misma
    @Test
    void noDebeRegistrarUnaConexionConsigoMisma() {
        assertFalse(servicio.registrarConexion("E01", "E01", 2.0));
    }

    // Comprueba que no se permita conectar estaciones que no existen
    @Test
    void noDebeRegistrarUnaConexionConEstacionesInexistentes() {
        assertFalse(servicio.registrarConexion("E01", "E99", 2.0));
        assertFalse(servicio.registrarConexion("E99", "E01", 2.0));
    }

    // Comprueba que no se permita registrar una conexion duplicada
    @Test
    void noDebeRegistrarUnaConexionDuplicada() {
        assertFalse(servicio.registrarConexion("E01", "E02", 3.0));
    }

    // Comprueba que las distancias invalidas sean rechazadas
    @Test
    void noDebeRegistrarDistanciasInvalidas() {
        assertFalse(servicio.registrarConexion("E01", "E02", 0));
        assertFalse(servicio.registrarConexion("E01", "E02", -2.5));
        assertFalse(servicio.registrarConexion("E01", "E02", Double.NaN));
        assertFalse(servicio.registrarConexion("E01", "E02", Double.POSITIVE_INFINITY));
    }

    // Comprueba que no se acepten identificadores nulos o vacios
    @Test
    void noDebeRegistrarUnaConexionConIdentificadoresInvalidos() {
        assertFalse(servicio.registrarConexion(null, "E02", 2.0));
        assertFalse(servicio.registrarConexion("E01", null, 2.0));
        assertFalse(servicio.registrarConexion("", "E02", 2.0));
        assertFalse(servicio.registrarConexion("E01", "   ", 2.0));
    }

    // Comprueba que una estacion se elimine correctamente del arbol y del grafo
    @Test
    void debeEliminarUnaEstacionDeAmbasEstructuras() {

        assertTrue(servicio.eliminarEstacion("E01"));

        assertNull(servicio.getArbol().buscar("E01"));
        assertFalse(servicio.getGrafo().existeVertice("E01"));
        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que al eliminar una estacion tambien desaparezcan todas sus conexiones
    @Test
    void debeEliminarLasConexionesDeLaEstacion() {

        assertTrue(servicio.eliminarEstacion("E02"));

        assertFalse(servicio.getGrafo().existeConexion("E01", "E02"));
        assertFalse(servicio.getGrafo().existeConexion("E02", "E03"));
        assertFalse(servicio.getGrafo().existeConexion("E02", "E05"));

    }

    // Comprueba que las demas estaciones permanezcan registradas despues de eliminar una
    @Test
    void debeConservarLasDemasEstaciones() {

        assertTrue(servicio.eliminarEstacion("E01"));

        assertEquals(11, servicio.getGrafo().obtenerVertices().size());

        for (int i = 2; i <= 12; i++) {
            
            String id = String.format("E%02d", i);

            assertNotNull(servicio.getArbol().buscar(id));
            assertTrue(servicio.getGrafo().existeVertice(id));

        }

    }

    // Comprueba que no se permita eliminar una estacion que no existe
    @Test
    void noDebeEliminarUnaEstacionInexistente() {
        assertFalse(servicio.eliminarEstacion("E99"));
    }

    // Comprueba que no se permita eliminar una zona del arbol mediante este metodo
    @Test
    void noDebeEliminarUnaZona() {

        assertFalse(servicio.eliminarEstacion("Z01"));

        assertNotNull(servicio.getArbol().buscar("Z01"));

    }

    // Comprobar que no se acepten identificadores nulos o vacios
    @Test
    void noDebeEliminarConUnIdentificadorInvalido() {
        assertFalse(servicio.eliminarEstacion(null));
        assertFalse(servicio.eliminarEstacion(""));
        assertFalse(servicio.eliminarEstacion("   "));
    }

}
