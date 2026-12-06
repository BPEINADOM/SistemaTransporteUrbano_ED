package co.edu.udec.services;

import java.util.ArrayList;
import java.util.List;

import co.edu.udec.model.ElementoJerarquico;
import co.edu.udec.model.Estacion;
import co.edu.udec.model.Ruta;
import co.edu.udec.model.Zona;
import co.edu.udec.structures.graph.Graph;
import co.edu.udec.structures.tree.GeneralTree;

/**
 * Coordina las estructuras de datos del sistema de transporte.
 *
 * Mantiene integrados el arbol jerarquico y el grafo
 * de conexiones entre estaciones.
 */
public class SistemaTransporteService {

    private final GeneralTree arbol;
    private final Graph grafo;
    private final List<Ruta> rutas;

    public SistemaTransporteService() {
        this.arbol = ArbolTransporteFactory.crearArbol();
        this.grafo = RedTransporteFactory.crearGrafo();
        this.rutas = RutaTransporteFactory.crearRutas(arbol);
    }

    // Permite consultar el arbol jerarquico
    public GeneralTree getArbol() {
        return arbol;
    }

    // Permite consultar el grafo de conexiones
    public Graph getGrafo() {
        return grafo;
    }

    // Comprueba que todas las estaciones del arbol tambien esten registrados como vertices
    public boolean estanSincronizadas() {

        // Revisar las estaciones registradas en el arbol
        for (ElementoJerarquico elemento : arbol.recorridoBFS()) {

            if (elemento instanceof Estacion) {
                if (!grafo.existeVertice(elemento.getId())) {
                    return false;
                }
            }
        }

        // Revisar que cada vertice del grafo tenga una estacion correspondiente en el arbol
        for (String id : grafo.obtenerVertices()) {

            ElementoJerarquico elemento = arbol.buscar(id);

            if (!(elemento instanceof Estacion)) {
                return false;
            }

        }

        return true;

    }

    // Registra una nueva estacion en el arbol y en el grafo
    public boolean registrarEstacion(Estacion estacion, String idZona) {

        // Validar que los datos recibidos sean correctos
        if (estacion == null || idZona == null || idZona.isBlank()) {
            return false;
        }

        ElementoJerarquico zona = arbol.buscar(idZona);

        // Comprobar que el identificador corresponda a una zona
        if (!(zona instanceof Zona)) {
            return false;
        }

        // Evita identificadores duplicados en cualquiera de las dos estructuras
        if (arbol.buscar(estacion.getId()) != null || grafo.existeVertice(estacion.getId())) {
            return false;
        }

        arbol.insertar(estacion, idZona);

        return grafo.agregarVertice(estacion.getId());
            
    }

    // Registra una conexion bidireccional entre dos estaciones
    public boolean registrarConexion(String idOrigen, String idDestino, double distancia) {

        // Validar que las identificaciones sean correctas
        if (idOrigen == null || idDestino == null || idOrigen.isBlank() || idDestino.isBlank()) {
            return false;
        }

        ElementoJerarquico origen = arbol.buscar(idOrigen);
        ElementoJerarquico destino = arbol.buscar(idDestino);

        if (!(origen instanceof Estacion) || !(destino instanceof Estacion)) {
            return false;
        }

        // Comprobar que ambas estaciones tambien existan como vertices
        if (!grafo.existeVertice(idOrigen) || !grafo.existeVertice(idDestino)) {
            return false;
        }

        return grafo.agregarConexion(idOrigen, idDestino, distancia);

    }

    // Elimina una estacion del arbol y del grafo
    public boolean eliminarEstacion(String id) {

        // Validar el identificador
        if (id == null || id.isBlank()) {
            return false;
        }

        // Buscar la estación en el arbol
        Estacion estacion = buscarEstacion(id);

        // Comprobar que la estacion exista
        if (estacion == null) {
            return false;
        }

        // Verificar que la estacion no pertenezca a ninguna ruta
        for (Ruta ruta : rutas) {

            if (ruta.getEstaciones().contains(estacion)) {
                return false;
            }

        }

        // Eliminar la estacion del arbol
        if (!arbol.eliminar(id)) {
            return false;
        }

        // Eliminar la estacion del grafo
        return grafo.eliminarVertice(id);

    }

    // Busca una estacion mediante su identificador
    public Estacion buscarEstacion(String id) {

        // Validar el identificador recibido
        if (id == null || id.isBlank()) {
            return null;
        }

        ElementoJerarquico elemento = arbol.buscar(id);

        // Devolverlo únicamente si corresponde a una estacion
        if (elemento instanceof Estacion) {
            return (Estacion) elemento;
        }

        return null;

    }

    // Obtiene las estaciones pertenencientes a una zona
    public List<Estacion> obtenerEstacionesPorZona(String idZona) {

        List<Estacion> estaciones = new ArrayList<>();

        if (idZona == null || idZona.isBlank()) {
            return estaciones;
        }

        // Comprobar que el elemento exista y sea una zona
        ElementoJerarquico elemento = arbol.buscar(idZona);

        if (!(elemento instanceof Zona)) {
            return estaciones;
        }

        // Obtener los hijos directos de la zona
        for (ElementoJerarquico hijo : arbol.obtenerHijos(idZona)) {

            if (hijo instanceof Estacion) {
                estaciones.add((Estacion) hijo);
            }

        }

        return estaciones;

    }

    // Obtiene todas las estaciones registradas en el arbol
    public List<Estacion> obtenerEstaciones() {
        
        List<Estacion> estaciones = new ArrayList<>();

        // Recorrer todos los elementos del arbol
        for (ElementoJerarquico elemento : arbol.recorridoBFS()) {

            // Seleccionar unicamente los elementos de tipo Estacion
            if (elemento instanceof Estacion) {
                estaciones.add((Estacion) elemento);
            }
        }

        return estaciones;

    }

    // Obtiene las estaciones conectadas directamente con una estacion determinada
    public List<String> obtenerVecinos(String id) {

        // Validar que el identificador sea correcto
        if (buscarEstacion(id) == null || !grafo.existeVertice(id)) {
            return new ArrayList<>();
        }

        // Consultar los vecinos directamente en el grafo
        return grafo.obtenerVecinos(id);

    }

    // Comprueba si existe una conexion directa entre dos estaciones
    public boolean estanConectadas(String origen, String destino) {

        // Verificar que ambos identificadores correspondan a estaciones registradas
        if (buscarEstacion(origen) == null || buscarEstacion(destino) == null) {
            return false;
        }

        // Consultar la conexion en el grafo
        return grafo.existeConexion(origen, destino);

    }

    // Obtiene la cantidad de conexiones directas que tiene una estacion
    public int obtenerGradosEstacion(String id) {

        // Verificar que la estacion este registrada
        if (buscarEstacion(id) == null) {
            return -1;
        }

        return grafo.obtenerGrado(id);

    }

    // Realiza un recorrido BFS por la red de transporte
    public List<String> recorrerRedBFS(String inicio) {

        // Comprobar que la estacion inicial exista
        if (buscarEstacion(inicio) == null) {
            return new ArrayList<>();
        }

        // Delegar el recorrido BFS al grafo
        return grafo.recorridoBFS(inicio);

    }

    // Realiza un recorrido DFS por la red de transporte
    public List<String> recorrerRedDFS(String inicio) {

        // Comprobar que la estacion inicial exista
        if (buscarEstacion(inicio) == null) {
            return new ArrayList<>();
        }

        // Delegar el recorrido DFS al grafo
        return grafo.recorridoDFS(inicio);

    }

    // Calcula el camino mas corto entre dos caminos utilizando el algoritmo utilizando el algoritmo Dijkstra
    public List<String> calcularCaminoMasCorto(String origen, String destino) {

        // Comprobar que ambas estaciones existan en el arbol
        if (buscarEstacion(origen) == null || buscarEstacion(destino) == null) {
            return new ArrayList<>();
        }

        // Delegar el calculo del camino mas corto al grafo
        return grafo.caminoMasCorto(origen, destino);

    }

    // Calcula la distancia total de un recorrido desde el grafo
    public double calcularDistanciaCamino(List<String> camino) {

        // Comprobar que el camino tenga estaciones
        if (camino == null || camino.isEmpty()) {
            return -1;
        }

        // Verificar que todas las estaciones existan en el sistema
        for (String id : camino) {
            if (buscarEstacion(id) == null) {
                return -1;
            }
        }

        // Delegar el calculo de la distancia al grafo
        return grafo.obtenerDistanciaCamino(camino);

    }

    // Obtiene todas las rutas registradas en el sistema
    public List<Ruta> obtenerRutas() {
        return new ArrayList<>(rutas);
    }

    // Busca una ruta por su identificador
    public Ruta buscarRuta(String id) {

        // Validar que el identificador sea valido
        if (id == null || id.isBlank()) {
            return null;
        }

        // Recorrer las rutas registradas
        for (Ruta ruta : rutas) {

            // Comparar el identificador con cada ruta
            if (ruta.getId().equals(id)) {
                return ruta;
            }

        }

        // Retornar null si no se encontro la ruta
        return null;

    }

    // Valida que una ruta tenga estaciones existentes y conexiones validas entre estaciones consecutivas
    public boolean validarRuta(String id) {

        // Buscar la ruta por su identificador
        Ruta ruta = buscarRuta(id);

        // Comprobar que la ruta exista
        if (ruta == null) {
            return false;
        }

        List<Estacion> estaciones = ruta.getEstaciones();

        // Una ruta necesita al menos dos estaciones
        if (estaciones.size() < 2) {
            return false;
        }

        // Comprobar cada estacion y su conexion con la siguiente
        for (int i = 0; i < estaciones.size() - 1; i++) {

            Estacion actual = estaciones.get(i);
            Estacion siguiente = estaciones.get(i + 1);

            // Verificar que ambas estaciones pertenezcan al sistema
            if (buscarEstacion(actual.getId()) == null || buscarEstacion(siguiente.getId()) == null) {
                return false;
            }

            // Verificar que exista una conexion directa
            if (!grafo.existeConexion(actual.getId(), siguiente.getId())) {
                return false;
            }

        }

        return true;

    }

    // Calcula la distancia total de una ruta de transporte
    public double calcularDistanciaRuta(String id) {

        // Comprobar que la ruta exista y sea valida
        if (!validarRuta(id)) {
            return -1;
        }

        // Obtener la ruta registrada
        Ruta ruta = buscarRuta(id);

        // Crear una lista con los identificadores de las estaciones
        List<String> camino = new ArrayList<>();

        // Recorrer las estaciones de la ruta
        for (Estacion estacion : ruta.getEstaciones()) {
            camino.add(estacion.getId());
        }

        // Calcular la distancia total del recorrido
        return calcularDistanciaCamino(camino);

    }

    // Obtiene todas las rutas que incluyen una estacion determinada
    public List<Ruta> obtenerRutasPorEstacion(String idEstacion) {

        List<Ruta> rutasEncontradas = new ArrayList<>();

        // Verifica que la estacion exista en el sistema
        Estacion estacion = buscarEstacion(idEstacion);

        if (estacion == null) {
            return rutasEncontradas;
        }

        // Recorre las rutas registradas
        for (Ruta ruta : rutas) {

            // Comprueba si la ruta contiene la estación consultada
            if (ruta.getEstaciones().contains(estacion)) {
                rutasEncontradas.add(ruta);
            }

        }

        return rutasEncontradas;

    }

    // Obtiene las estaciones de una ruta respetando su orden de recorrido
    public List<Estacion> obtenerEstacionesDeRuta(String idRuta) {

        Ruta ruta = buscarRuta(idRuta);

        // Si la ruta no existe, devuelve una lista vacia
        if (ruta == null) {
            return new ArrayList<>();
        }

        // Devuelve una copia para proteger la ruta original
        return new ArrayList<>(ruta.getEstaciones());

    }

}