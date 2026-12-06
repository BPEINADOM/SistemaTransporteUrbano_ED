package co.edu.udec.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una ruta de transporte conformada por una
 * secuencia ordenada de estaciones.
 */

public class Ruta {

    private String id;
    private String nombre;
    private List<Estacion> estaciones;

    // Inicializa una ruta con sus datos y una lista vacia de estaciones
    public Ruta(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.estaciones = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Estacion> getEstaciones() {
        return estaciones;
    }

    // Agrega una estacion al final de la secuencia de ruta
    public void agregarEstacion(Estacion estacion) {
        estaciones.add(estacion);
    }

    // Elimina una estacion de la secuencia de ruta
    public boolean eliminarEstacion(Estacion estacion) {
        return estaciones.remove(estacion);
    }

    // Devuelve la representacion de la ruta
    @Override
    public String toString() {
        return nombre + " (" + id + ") - Estaciones: " + estaciones.size();
    }
}
