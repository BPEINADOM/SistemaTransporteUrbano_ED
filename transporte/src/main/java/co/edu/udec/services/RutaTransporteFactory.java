package co.edu.udec.services;

import java.util.ArrayList;
import java.util.List;

import co.edu.udec.model.ElementoJerarquico;
import co.edu.udec.model.Estacion;
import co.edu.udec.model.Ruta;
import co.edu.udec.structures.tree.GeneralTree;

/**
 * Construye las rutas iniciales del sistema de transporte.
 *
 * Las rutas utilizan las estaciones que ya estan registradas
 * en el arbol jerarquico del sistema.
 */
public class RutaTransporteFactory {

    public static List<Ruta> crearRutas(GeneralTree arbol) {

        List<Ruta> rutas = new ArrayList<>();

        // Ruta que conecta la zona Norte con la zona Centro
        Ruta rutaNorteCentro = new Ruta("R01", "Norte a Centro");

        rutaNorteCentro.agregarEstacion(obtenerEstacion(arbol, "E01"));
        rutaNorteCentro.agregarEstacion(obtenerEstacion(arbol, "E02"));
        rutaNorteCentro.agregarEstacion(obtenerEstacion(arbol, "E05"));
        rutaNorteCentro.agregarEstacion(obtenerEstacion(arbol, "E06"));
        rutaNorteCentro.agregarEstacion(obtenerEstacion(arbol, "E07"));

        rutas.add(rutaNorteCentro);

        // Ruta que conecta la zona Centro con la zona Sur
        Ruta rutaCentroSur = new Ruta("R02", "Centro a Sur");

        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E05"));
        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E06"));
        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E08"));
        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E09"));
        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E10"));
        rutaCentroSur.agregarEstacion(obtenerEstacion(arbol, "E11"));

        rutas.add(rutaCentroSur);

        // Ruta que conecta la zona Norte con la zona Sur.
        Ruta rutaNorteSur = new Ruta("R03", "Norte a Sur");

        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E01"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E02"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E03"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E04"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E05"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E08"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E11"));
        rutaNorteSur.agregarEstacion(obtenerEstacion(arbol, "E12"));

        rutas.add(rutaNorteSur);

        return rutas;
    }

    // Busca una estacion en el arbol y comprueba que exista
    private static Estacion obtenerEstacion(GeneralTree arbol, String id) {

        ElementoJerarquico elemento = arbol.buscar(id);

        if (!(elemento instanceof Estacion estacion)) {
            throw new IllegalStateException(
                "No se encontró la estación " + id + " en el árbol."
            );
        }

        return estacion;

    }

    
}
