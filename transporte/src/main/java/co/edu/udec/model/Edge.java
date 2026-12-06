package co.edu.udec.model;

/**
 * Representa una conexion entre dos estaciones del grafo.
 * Almacena el identificador de la estacion de destino
 * y la distancia de la conexion en kilometros.
 */

public class Edge {

    private String destino;
    private double distancia;

    public Edge(String destino, double distancia) {
        this.destino = destino;
        this.distancia = distancia;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistancia() {
        return distancia;
    }

    @Override
    public String toString() {
        return destino + " (" + distancia + " km)";
    }
}
