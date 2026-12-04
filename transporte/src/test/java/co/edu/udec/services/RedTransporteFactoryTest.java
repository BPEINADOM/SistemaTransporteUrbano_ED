package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.structures.graph.Graph;

public class RedTransporteFactoryTest {

    private Graph grafo;

    // Construye la red antes de cada prueba
    @BeforeEach
    void setUp() {
        grafo = RedTransporteFactory.crearGrafo();
    }

    // Comprueba que la red tenga exactamente 12 estaciones
    @Test
    void debeCrearDoceEstaciones() {

        Set<String> vertices = grafo.obtenerVertices();

        assertEquals(12, vertices.size());

        for (int i = 1; i <= 12; i++) {

            String id = String.format("E%02d", i);

            assertTrue(grafo.existeVertice(id));

        }

    }

    // Comprueba que la red tenga exactamente 18 conexiones
    @Test
    void debeCrearDieciochoConexiones() {

        int sumaGrados = 0;

        for (String vertice : grafo.obtenerVertices()) {
            sumaGrados += grafo.obtenerGrado(vertice);
        }

        int cantidadConexiones = sumaGrados / 2;

        assertEquals(36, sumaGrados);
        assertEquals(18, cantidadConexiones);

    }

    // Comprueba las 18 conexiones y sus distancias
    @Test
    void debeCrearTodasLasConexionesConSusDistancias() {

        // Conexiones principales
        verificarConexion("E01", "E02", 2.0);
        verificarConexion("E02", "E03", 1.5);
        verificarConexion("E03", "E04", 2.0);
        verificarConexion("E04", "E05", 3.0);
        verificarConexion("E05", "E06", 1.2);
        verificarConexion("E06", "E07", 2.0);
        verificarConexion("E07", "E08", 3.0);
        verificarConexion("E08", "E09", 4.0);
        verificarConexion("E09", "E10", 2.0);
        verificarConexion("E10", "E11", 2.5);
        verificarConexion("E11", "E12", 3.0);

        // Conexiones alternativas
        verificarConexion("E02", "E05", 5.0);
        verificarConexion("E04", "E07", 4.0);
        verificarConexion("E05", "E08", 3.5);
        verificarConexion("E06", "E08", 2.0);
        verificarConexion("E07", "E09", 4.5);
        verificarConexion("E08", "E11", 3.0);
        verificarConexion("E09", "E12", 5.0);

    }

    // Comprueba que las conexiones tenga la misma distancia en ambas direcciones
    @Test
    void lasConexionesDebenSerBidireccionales() {

        assertEquals(2.0, grafo.obtenerDistancia("E01", "E02"), 0.0001);
        assertEquals(2.0, grafo.obtenerDistancia("E02", "E01"), 0.0001);

        assertEquals(5.0, grafo.obtenerDistancia("E02", "E05"), 0.0001);
        assertEquals(5.0, grafo.obtenerDistancia("E05", "E02"), 0.0001);

    }

    // Comprueba que todas las estaciones sean alcanzables comenzando desde el norte
    @Test
    void todasLasEstacionesDebenEstarConectadas() {

        assertEquals(12, grafo.recorridoBFS("E01").size());

    }

    // Metodo auxiliar para verificar una conexion y su distancia
    private void verificarConexion(String origen, String destino, double distanciaEsperada) {

        assertTrue(grafo.existeConexion(origen, destino));
        assertTrue(grafo.existeConexion(destino, origen));

        assertEquals(
            distanciaEsperada,
            grafo.obtenerDistancia(origen, destino),
            0.0001
        );

        assertEquals(
            distanciaEsperada,
            grafo.obtenerDistancia(destino, origen),
            0.0001
        );
        
    }

}
