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
    
}
