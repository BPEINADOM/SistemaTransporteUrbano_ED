package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.model.Estacion;
import co.edu.udec.model.Ruta;
import co.edu.udec.structures.tree.GeneralTree;

public class RutaTransporteFactoryTest {

    private GeneralTree arbol;
    private List<Ruta> rutas;

    @BeforeEach
    void configurar() {

        // Construir el arbol inicial de transporte
        arbol = ArbolTransporteFactory.crearArbol();

        // Construir las rutas utilizando las estaciones del arbol
        rutas = RutaTransporteFactory.crearRutas(arbol);

    }

    @Test
    void debeCrearTresRutas() {

        assertEquals(3, rutas.size());

    }

    @Test
    void debeCrearLasRutasConSusIdentificadores() {

        assertEquals("R01", rutas.get(0).getId());
        assertEquals("R02", rutas.get(1).getId());
        assertEquals("R03", rutas.get(2).getId());

    }

    @Test
    void debeCrearRutaNorteCentroCorrectamente() {

        List<String> estaciones = obtenerIds(rutas.get(0));

        assertEquals(
            List.of("E01", "E02", "E05", "E06", "E07"),
            estaciones
        );

    }

    @Test
    void debeCrearRutaCentroSurCorrectamente() {

        List<String> estaciones = obtenerIds(rutas.get(1));

        assertEquals(
            List.of("E05", "E06", "E08", "E09", "E10", "E11"),
            estaciones
        );

    }

    @Test
    void debeCrearRutaNorteSurCorrectamente() {

        List<String> estaciones = obtenerIds(rutas.get(2));

        assertEquals(
            List.of("E01", "E02", "E03", "E04", "E05", "E08", "E11", "E12"),
            estaciones
        );

    }

    @Test
    void debeUtilizarEstacionesExistentesEnElArbol() {

        for (Ruta ruta : rutas) {

            for (Estacion estacion : ruta.getEstaciones()) {

                assertSame(
                    arbol.buscar(estacion.getId()),
                    estacion
                );
            }
        }
        
    }

    // Obtiene los identificadores de las estaciones de una ruta respetando su orden
    private List<String> obtenerIds(Ruta ruta) {

        return ruta.getEstaciones().stream().map(Estacion::getId).collect(Collectors.toList());

    }
}
