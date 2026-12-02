package co.edu.udec.structures.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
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

    // Elimina la conexion bidireccional entre dos estaciones
    public boolean eliminarConexion(String origen, String destino) {

        // Comprueba que ambas estaciones existan
        if (!existeVertice(origen) || !existeVertice(destino)) {
            return false;
        }

        // Comprueba que exista una conexion directa
        if (!existeConexion(origen, destino)) {
            return false;
        }

        // Elimina la conexion en ambas direcciones
        adjacencyList.get(origen).removeIf(
            conexion -> conexion.getDestino().equals(destino)
        );

        adjacencyList.get(destino).removeIf(
            conexion -> conexion.getDestino().equals(origen)
        );

        return true;

    }

    // Elimina una estacion y todas sus conexiones
    public boolean eliminarVertice(String id) {

        // Comprueba que la estacion exista
        if (!existeVertice(id)) {
            return false;
        }

        // Elimina las referencias a esta estacion en los demas vertices
        for (List<Edge> conexiones : adjacencyList.values()) {
            conexiones.removeIf(
                conexion -> conexion.getDestino().equals(id)
            );
        }

        adjacencyList.remove(id);

        return true;

    }

    // Recorre el grafo utilizando busqueda en anchura (BFS)
    public List<String> recorridoBFS(String inicio) {

        // Almacena el resultado del recorrido
        List<String> recorrido = new ArrayList<>();

        if (!existeVertice(inicio)) {
            return recorrido;
        }

        // La cola controla el orden de visita
        Queue<String> cola = new ArrayDeque<>();

        Set<String> visitados = new HashSet<>();

        cola.offer(inicio);
        visitados.add(inicio);

        // Continúa mientras existan estaciones pendientes.
        while (!cola.isEmpty()) {
            
            String actual = cola.poll();

            recorrido.add(actual);

            // Explora sus estaciones vecinas
            for (String vecino : obtenerVecinos(actual)) {

                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.offer(vecino);
                }

            }
        }

        return recorrido;
        
    }

    // Recorre el grafo utilizando busqueda en profundidad (DFS)
    public List<String> recorridoDFS(String inicio) {

        List<String> recorrido = new ArrayList<>();

        Set<String> visitados = new HashSet<>();

        if (!existeVertice(inicio)) {
            return recorrido;
        }

        // Inicia el recorrido desde la estacion indicada
        recorridoDFSRecursivo(inicio, visitados, recorrido);

        return recorrido;

    }

    // Metodo auxiliar que realiza el recorrido DFS recursivamente
    private void recorridoDFSRecursivo(String actual, Set<String> visitados, List<String> recorrido) {

        // Marca la estacion actual como visitada
        visitados.add(actual);

        // Agrega la estacio al resultado
        recorrido.add(actual);

        // Explora todos sus vecinos
        for (String vecino : obtenerVecinos(actual)) {

            if (!visitados.contains(vecino)) {
                recorridoDFSRecursivo(vecino, visitados, recorrido);
            }

        }
    }
    
}
