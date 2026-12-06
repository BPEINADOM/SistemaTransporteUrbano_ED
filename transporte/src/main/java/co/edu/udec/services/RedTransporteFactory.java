package co.edu.udec.services;

import co.edu.udec.structures.graph.Graph;

/**
 * Construye la red inicial de estaciones y conexiones
 * del sistema de transporte urbano de Cartagena.
 */

public class RedTransporteFactory {

    // Constructor privado para evitar crear objetos de esta clase al ser sus metodos estaticos
    private RedTransporteFactory() {

    }

    public static Graph crearGrafo() {

        Graph grafo = new Graph();

        // Registro de estaciones (Vertices)

        // Zona Norte
        grafo.agregarVertice("E01"); // Terminal Norte
        grafo.agregarVertice("E02"); // Crespo
        grafo.agregarVertice("E03"); // Marbella
        grafo.agregarVertice("E04"); // Torices

        // Zona Centro
        grafo.agregarVertice("E05"); // Centro Histórico
        grafo.agregarVertice("E06"); // Getsemaní
        grafo.agregarVertice("E07"); // Manga
        grafo.agregarVertice("E08"); // Mercado Bazurto

        // Zona Sur
        grafo.agregarVertice("E09"); // La Castellana
        grafo.agregarVertice("E10"); // El Recreo
        grafo.agregarVertice("E11"); // Socorro
        grafo.agregarVertice("E12"); // Terminal Sur

        // Registros de conexiones (Aristas)

        // Conexiones principales entre estaciones
        grafo.agregarConexion("E01", "E02", 2.0);
        grafo.agregarConexion("E02", "E03", 1.5);
        grafo.agregarConexion("E03", "E04", 2.0);
        grafo.agregarConexion("E04", "E05", 3.0);
        grafo.agregarConexion("E05", "E06", 1.2);
        grafo.agregarConexion("E06", "E07", 2.0);
        grafo.agregarConexion("E07", "E08", 3.0);
        grafo.agregarConexion("E08", "E09", 4.0);
        grafo.agregarConexion("E09", "E10", 2.0);
        grafo.agregarConexion("E10", "E11", 2.5);
        grafo.agregarConexion("E11", "E12", 3.0);

        // Conexiones alternativas entre zonas
        grafo.agregarConexion("E02", "E05", 5.0);
        grafo.agregarConexion("E04", "E07", 4.0);
        grafo.agregarConexion("E05", "E08", 3.5);
        grafo.agregarConexion("E06", "E08", 2.0);
        grafo.agregarConexion("E07", "E09", 4.5);
        grafo.agregarConexion("E08", "E11", 3.0);
        grafo.agregarConexion("E09", "E12", 5.0);

        return grafo;
        
    }
}
