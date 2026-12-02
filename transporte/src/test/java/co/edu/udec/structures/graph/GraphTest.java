package co.edu.udec.structures.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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


}
