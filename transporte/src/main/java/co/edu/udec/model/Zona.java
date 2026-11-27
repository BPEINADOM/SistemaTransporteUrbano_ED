package co.edu.udec.model;

/**
 * Representa una zona territorial del sistema de transporte.
 * Cada zona agrupa varias estaciones.
 */

public class Zona extends ElementoJerarquico {

    private String descripcion;

    // Crea una zona con su identificador

    public Zona(String id, String nombre, String descripcion) {
        super(id, nombre);
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + descripcion;
    }

}
