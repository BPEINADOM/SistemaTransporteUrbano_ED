package co.edu.udec.structures.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import co.edu.udec.model.Edge;

public class Graph {

    // Almacena cada estacion y su lista de conexiones
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // Agrega una estacion como vertice del grafo
    public boolean agregarVertice(String id) {

        if (id == null || id.isBlank()) {
            return false;
        }

        if (adjacencyList.putIfAbsent(id, new ArrayList<>()) == null) {
            return true;
        }

        return false;

    }

    // Comprueba si una estacion existe en el grafo
    public boolean existeVertice(String id) {
        return id != null && adjacencyList.containsKey(id);
    }

    // Obtiene los identificadores de todas las estaciones
    public Set<String> obtenerVertices() {
        return new HashSet<>(adjacencyList.keySet());
    }
    
    // Conecta dos estaciones mediante una conexion bidireccional
    public boolean agregarConexion(String origen, String destino, double distancia) {

        if (!existeVertice(origen) || !existeVertice(destino)) {
            return false;
        }

        // Evita conectar una estación consigo misma
        if (origen.equals(destino)) {
            return false;
        }

        // La distancia debe ser positiva.
        if (distancia <= 0 || !Double.isFinite(distancia)) {
            return false;
        }

        if (existeConexion(origen, destino)) {
            return false;
        }

        // Registra la conexion en ambas direcciones
        adjacencyList.get(origen).add(new Edge(destino, distancia));
        adjacencyList.get(destino).add(new Edge(origen, distancia));

        return true;

    }

    // Comprueba si dos estaciones tienen una conexion directa
    public boolean existeConexion(String origen, String destino) {

        // Si alguna estacion no existe, no puede haber conexion
        if (!existeVertice(origen) || !existeVertice(destino)) {
            return false;
        }

        // Busca el destino dentro de las conexiones del origen
        for (Edge conexion : adjacencyList.get(origen)) {
            if (conexion.getDestino().equals(destino)) {
                return true;
            }
        }

        return false;
    }

    // Obtiene las estaciones conectadas directamente con una estacion
    public List<String> obtenerVecinos(String id) {

        List<String> vecinos = new ArrayList<>();

        if (!existeVertice(id)) {
            return vecinos;
        }

        // Recorre las conexiones y obtiene sus destinos
        for (Edge conexion : adjacencyList.get(id)) {
            vecinos.add(conexion.getDestino());
        }

        return vecinos;

    }

    // Obtiene la cantidad de conexiones directas de una estacion
    public int obtenerGrado(String id) {

        if (!existeVertice(id)) {
            return -1;
        }

        return adjacencyList.get(id).size();

    }

    // Consulta la distancia de una conexion directa
    public double obtenerDistancia(String origen, String destino) {

        if (!existeVertice(origen) || !existeVertice(destino)) {
            return -1;
        }

        for (Edge conexion : adjacencyList.get(origen)) {

            if (conexion.getDestino().equals(destino)) {
                return conexion.getDistancia();
            }
        }

        return -1;

    }

}
