package co.edu.udec.model;

/**
 * Representa una estacion del sistema de transporte urbano.
 * Cada estacion pertenece a una zona y puede conectarse
 * con otras estaciones mediante el grafo.
 */

public class Estacion extends ElementoJerarquico {

    // Ubicacion o referencia geografica de la estacion
    private String ubicacion;

    // Indica si la estacion se encuentra habilitada
    private boolean activa;

    public Estacion(String id, String nombre, String ubicacion, boolean activa) {
        super(id, nombre);
        this.ubicacion = ubicacion;
        this.activa = activa;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean isActiva() {
        return activa;
    }

    // Devuelve la informacion principal de la estacion
    @Override
    public String toString() {
        String estado = activa ? "Activa" : "Inactiva";

        return super.toString()
             + " - Ubicacion: " + ubicacion
             + " - Estado: " + estado;
            
    }
}
