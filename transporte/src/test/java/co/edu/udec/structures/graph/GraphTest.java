package co.edu.udec.structures.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GraphTest {

    private Graph grafo;

    @BeforeEach
    void setUp() {

        grafo = new Graph();

        // Registra las estaciones
        grafo.agregarVertice("E01");
        grafo.agregarVertice("E02");
        grafo.agregarVertice("E03");
        grafo.agregarVertice("E04");
        grafo.agregarVertice("E05");

        // Registra las conexiones y sus distancias
        grafo.agregarConexion("E01", "E02", 2.0);
        grafo.agregarConexion("E01", "E03", 1.0);
        grafo.agregarConexion("E03", "E02", 0.5);
        grafo.agregarConexion("E02", "E04", 2.0);

        // E05 permanece aislada para probar casos sin camino

    }

    // Comprueba que Dijkstra encuentre el camino de menor distancia
    @Test
    void debeEncontrarElCaminoMasCorto() {

        List<String> camino = grafo.caminoMasCorto("E01", "E04");

        assertEquals(
            List.of("E01", "E03", "E02", "E04"),
            camino
        );

    }

    // Comprueba que se calcule correctamente la distancia total
    @Test
    void debeCalcularLaDistanciaDelCaminoMasCorto() {

        List<String> camino = grafo.caminoMasCorto("E01", "E04");

        double distancia = grafo.obtenerDistanciaCamino(camino);

        assertEquals(3.5, distancia, 0.0001);

    }

    // Comprueba que devuelva una lista vacia si no existe un camino
    @Test
    void debeDevolverListaVaciaCuandoNoExisteCamino() {

        List<String> camino = grafo.caminoMasCorto("E01", "E05");

        assertTrue(camino.isEmpty());

    }

    // Comprueba el comportamiento cuando una estacion no existe
    @Test
    void debeRechazarEstacionesInexistentes() {

        List<String> camino = grafo.caminoMasCorto("E01", "E99");

        assertTrue(camino.isEmpty());

    }

    // Comprueba el camino cuando el origen y destino son iguales
    @Test
    void debeDevolverLaMismaEstacionComoCamino() {

        List<String> camino = grafo.caminoMasCorto("E01", "E01");

        assertEquals(List.of("E01"), camino);
        assertEquals(0.0, grafo.obtenerDistanciaCamino(camino), 0.0001);

    }

    // Comprueba que se puede registrar una nueva estacion
    @Test
    void debeAgregarUnVerticeCorrectamente() {

        assertTrue(grafo.agregarVertice("E06"));
        assertTrue(grafo.existeVertice("E06"));

    }

    // Comprueba que no se permiten identificadores duplicados
    @Test
    void noDebeAgregarVerticesDuplicados() {

        assertFalse(grafo.agregarVertice("E01"));

        // El grafo debe conservar el vertice original
        assertTrue(grafo.existeVertice("E01"));

    }

    // Comprueba que no se permiten identificadores invalidos
    @Test
    void noDebeAgregarVerticesConIdentificadoresInvalidos() {

        assertFalse(grafo.agregarVertice(null));
        assertFalse(grafo.agregarVertice(""));
        assertFalse(grafo.agregarVertice("   "));

    }

    // Comprueba que se pueden consultar los vertices registrados
    @Test
    void debeObtenerTodosLosVertices() {

        List<String> vertices = List.copyOf(grafo.obtenerVertices());

        assertEquals(5, vertices.size());

        assertTrue(vertices.contains("E01"));
        assertTrue(vertices.contains("E02"));
        assertTrue(vertices.contains("E03"));
        assertTrue(vertices.contains("E04"));
        assertTrue(vertices.contains("E05"));

    }

    // Comprueba que consultar un vertice inexistente devuelva false
    @Test
    void debeDetectarVerticesInexistentes() {

        assertFalse(grafo.existeVertice("E99"));
        assertFalse(grafo.existeVertice(null));

    }

    // Comprueba que una conexion se registre en ambas direcciones
    @Test
    void debeAgregarConexionBidireccional() {

        assertTrue(grafo.existeConexion("E01", "E02"));
        assertTrue(grafo.existeConexion("E02", "E01"));

    }

    // Comprueba que no se permiten conexiones duplicados
    @Test
    void noDebeAgregarConexionesDuplicadas() {

        assertFalse(grafo.agregarConexion("E01", "E02", 2.0));

        // La conexion original debe conservar su distancia
        assertEquals(2.0, grafo.obtenerDistancia("E01", "E02"), 0.0001);

    }

    // Comprueba que no se puedan conectar estaciones inexistentes
    @Test
    void noDebeConectarEstacionesInexistentes() {

        assertFalse(grafo.agregarConexion("E01", "E99", 3.0));
        assertFalse(grafo.agregarConexion("E99", "E01", 3.0));

    }

    // Comprueba que no se permita conectar una estacion consigo misma
    @Test
    void noDebePermitirConexionesConsigoMismo() {

        assertFalse(grafo.agregarConexion("E01", "E01", 2.0));
        assertFalse(grafo.existeConexion("E01", "E01"));

    }

    // Comprueba que las distancias sean positivas y validas
    @Test
    void noDebePermitirDistanciasInvalidas() {

        assertFalse(grafo.agregarConexion("E01", "E05", 0));
        assertFalse(grafo.agregarConexion("E01", "E05", -2.0));
        assertFalse(grafo.agregarConexion("E01", "E05", Double.NaN));
        assertFalse(grafo.agregarConexion("E01", "E05", Double.POSITIVE_INFINITY));

        assertFalse(grafo.existeConexion("E01", "E05"));
    }

    // Comprueba la consulta de conexiones existentes e inexistentes
    @Test
    void debeConsultarCorrectamenteLasConexiones() {

        assertTrue(grafo.existeConexion("E01", "E02"));
        assertFalse(grafo.existeConexion("E01", "E05"));
        assertFalse(grafo.existeConexion("E99", "E01"));

    }

    // Comprueba que la distancia sea igual en ambas direcciones
    @Test
    void debeConservarLaDistanciaEnAmbasDirecciones() {

        assertEquals(2.0, grafo.obtenerDistancia("E01", "E02"), 0.0001);
        assertEquals(2.0, grafo.obtenerDistancia("E02", "E01"), 0.0001);

    }

    // Comprueba el resultado cuando no existe una conexion
    @Test
    void debeIndicarCuandoNoExisteUnaDistancia() {

        assertEquals(-1, grafo.obtenerDistancia("E01", "E05"));
        assertEquals(-1, grafo.obtenerDistancia("E99", "E01"));

    }

    // Comprueba que se obtengan correctamente los vecinos de una estacion
    @Test
    void debeObtenerLosVecinosDeUnaEstacion() {

        List<String> vecinos = grafo.obtenerVecinos("E01");

        assertEquals(2, vecinos.size());
        assertTrue(vecinos.contains("E02"));
        assertTrue(vecinos.contains("E03"));

    }

    // Comprueba que una estacion inexistente no tenga vecinos
    @Test
    void debeDevolverListaVaciaParaEstacionInexistente() {

        List<String> vecinos = grafo.obtenerVecinos("E99");

        assertNotNull(vecinos);
        assertTrue(vecinos.isEmpty());

    }

    // Comprueba que una estacion aislada tenga una lista vacia de vecinos
    @Test
    void debeDevolverListaVaciaParaEstacionAislada() {

        List<String> vecinos = grafo.obtenerVecinos("E05");

        assertTrue(vecinos.isEmpty());

    }

    // Comprueba el grado de diferentes estaciones
    @Test
    void debeObtenerElGradoDeUnaEstacion() {

        assertEquals(2, grafo.obtenerGrado("E01"));
        assertEquals(3, grafo.obtenerGrado("E02"));
        assertEquals(0, grafo.obtenerGrado("E05"));

    }

    // Comprueba que una estacion inexistente devuelva -1 como grado
    @Test
    void debeDevolverMenosUnoParaGradoDeEstacionInexistente() {

        assertEquals(-1, grafo.obtenerGrado("E99"));

    }

    // Comprueba las distancias de diferentes conexiones
    @Test
    void debeObtenerDistanciasCorrectamente() {

        assertEquals(2.0, grafo.obtenerDistancia("E01", "E02"), 0.0001);
        assertEquals(1.0, grafo.obtenerDistancia("E01", "E03"), 0.0001);
        assertEquals(0.5, grafo.obtenerDistancia("E03", "E02"), 0.0001);
        assertEquals(2.0, grafo.obtenerDistancia("E02", "E04"), 0.0001);

    }

    // Comprueba que una conexion se elimine en ambas direcciones
    @Test
    void debeEliminarConexionBidireccional() {

        assertTrue(grafo.eliminarConexion("E01", "E02"));

        assertFalse(grafo.existeConexion("E01", "E02"));
        assertFalse(grafo.existeConexion("E02", "E01"));

    }

    // Comprueba que no se pueda eliminar una conexion inexistente
    @Test
    void noDebeEliminarConexionesInexistentes() {

        assertFalse(grafo.eliminarConexion("E01", "E05"));
        assertFalse(grafo.eliminarConexion("E99", "E01"));

    }

    // Comprueba que eliminar una conexion no afecte otras conexiones
    @Test
    void debeConservarLasDemasConexionesAlEliminarUna() {

        grafo.eliminarConexion("E01", "E02");

        assertTrue(grafo.existeConexion("E01", "E03"));
        assertTrue(grafo.existeConexion("E02", "E03"));
        assertTrue(grafo.existeConexion("E02", "E04"));

    }

    // Comprueba que se pueda eliminar una estacion
    @Test
    void debeEliminarVerticeCorrectamente() {

        assertTrue(grafo.eliminarVertice("E03"));

        assertFalse(grafo.existeVertice("E03"));

    }

    // Comprueba que al eliminar un vertice desaparezcan todas sus conexiones
    @Test
    void debeEliminarTodasLasConexionesDelVerticeEliminado() {

        grafo.eliminarVertice("E02");

        assertFalse(grafo.existeConexion("E01", "E02"));
        assertFalse(grafo.existeConexion("E03", "E02"));
        assertFalse(grafo.existeConexion("E02", "E04"));

        assertTrue(grafo.existeVertice("E01"));
        assertTrue(grafo.existeVertice("E03"));
        assertTrue(grafo.existeVertice("E04"));

    }

    // Comprueba que no se pueda eliminar un vertice inexistente
    @Test
    void noDebeEliminarVerticesInexistentes() {

        assertFalse(grafo.eliminarVertice("E99"));

    }

    // Comprueba que los vecinos se actualicen despues de eliminar un vertice
    @Test
    void debeActualizarVecinosDespuesDeEliminarVertice() {

        grafo.eliminarVertice("E02");

        List<String> vecinos = grafo.obtenerVecinos("E01");

        assertEquals(1, vecinos.size());
        assertTrue(vecinos.contains("E03"));

    }

    // Comprueba el recorrido BFS desde una estacion inicial
    @Test
    void debeRealizarRecorridoBFS() {

        List<String> recorrido = grafo.recorridoBFS("E01");

        assertEquals(
            List.of("E01", "E02", "E03", "E04"),
            recorrido
        );

    }

    // Comprueba que BFS no visite estaciones aisladas
    @Test
    void bfsNoDebeVisitarEstacionesDesconectadas() {

        List<String> recorrido = grafo.recorridoBFS("E01");

        assertFalse(recorrido.contains("E05"));
        assertEquals(4, recorrido.size());

    }

    // Comprueba BFS cuando la estacion inicial no existe
    @Test
    void bfsDebeDevolverListaVaciaSiElInicioNoExiste() {

        List<String> recorrido = grafo.recorridoBFS("E99");

        assertNotNull(recorrido);
        assertTrue(recorrido.isEmpty());

    }

    // Comprueba que BFS funcione con una estacion aislada
    @Test
    void bfsDebeRecorrerUnaEstacionAislada() {

        List<String> recorrido = grafo.recorridoBFS("E05");

        assertEquals(List.of("E05"), recorrido);

    }

    // Comprueba el recorrido DFS desde una estacion inicial
    @Test
    void debeRealizarRecorridoDFS() {

        List<String> recorrido = grafo.recorridoDFS("E01");

        assertEquals(
            List.of("E01", "E02", "E03", "E04"),
            recorrido
        );

    }

    // Comprueba que DFS no visite estaciones aisladas
    @Test
    void dfsNoDebeVisitarEstacionesDesconectadas() {

        List<String> recorrido = grafo.recorridoDFS("E01");

        assertFalse(recorrido.contains("E05"));
        assertEquals(4, recorrido.size());

    }

    // Comprueba DFS cuando la estacion inicial no existe
    @Test
    void dfsDebeDevolverListaVaciaSiElInicioNoExiste() {

        List<String> recorrido = grafo.recorridoDFS("E99");

        assertNotNull(recorrido);
        assertTrue(recorrido.isEmpty());

    }

    // Comprueba que DFS funcione con una estacion aislada
    @Test
    void dfsDebeRecorrerUnaEstacionAislada() {

        List<String> recorrido = grafo.recorridoDFS("E05");

        assertEquals(List.of("E05"), recorrido);

    }
    
}