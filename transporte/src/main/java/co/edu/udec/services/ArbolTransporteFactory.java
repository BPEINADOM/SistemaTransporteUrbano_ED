package co.edu.udec.services;

import co.edu.udec.model.Estacion;
import co.edu.udec.model.SistemaTransporte;
import co.edu.udec.model.Zona;
import co.edu.udec.structures.tree.GeneralTree;

/**
 * Construye la estructura jerarquica inicial del sistema
 * de transporte urbano de Cartagena.
 */
public class ArbolTransporteFactory {

    // Constructor privado que evita crear objetos al solo contener un metodo estatico
    private ArbolTransporteFactory() {

    }

    // Construye el arbol con una raiz, tres zonas y doce estaciones
    public static GeneralTree crearArbol() {

        SistemaTransporte sistema = new SistemaTransporte(
            "S00", 
            "Sistema de transporte urbano"
        );

        GeneralTree arbol = new GeneralTree(sistema);

        Zona norte = new Zona(
            "Z01",
            "Zona Norte",
            "Sector norte de Cartagena"
        );

        Zona centro = new Zona(
            "Z02",
            "Zona Centro",
            "Sector central de Cartagena"
        );

        Zona sur = new Zona(
            "Z03",
            "Zona Sur",
            "Sector sur de Cartagena"
        );

        // Registrar las zonas como hijos de la raiz
        arbol.insertar(norte, "S00");
        arbol.insertar(centro, "S00");
        arbol.insertar(sur, "S00");

        // Estaciones de la Zona Norte
        arbol.insertar(new Estacion("E01", "Terminal Norte", "Sector norte", true), "Z01");
        arbol.insertar(new Estacion("E02", "Crespo", "Barrio Crespo", true), "Z01");
        arbol.insertar(new Estacion("E03", "Marbella", "Barrio Marbella", true), "Z01");
        arbol.insertar(new Estacion("E04", "Torices", "Barrio Torices", true), "Z01");

        // Estaciones de la Zona Centro
        arbol.insertar(new Estacion("E05", "Centro Histórico", "Centro Histórico", true), "Z02");
        arbol.insertar(new Estacion("E06", "Getsemaní", "Barrio Getsemaní", true), "Z02");
        arbol.insertar(new Estacion("E07", "Manga", "Barrio Manga", true), "Z02");
        arbol.insertar(new Estacion("E08", "Mercado Bazurto", "Sector Bazurto", true), "Z02");

        // Estaciones de la Zona Sur
        arbol.insertar(new Estacion("E09", "La Castellana", "Sector La Castellana", true), "Z03");
        arbol.insertar(new Estacion("E10", "El Recreo", "Barrio El Recreo", true), "Z03");
        arbol.insertar(new Estacion("E11", "Socorro", "Barrio El Socorro", true), "Z03");
        arbol.insertar(new Estacion("E12", "Terminal Sur", "Sector sur de Cartagena", true), "Z03");

        return arbol;

    }
}
