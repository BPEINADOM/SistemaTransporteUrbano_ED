package co.edu.udec.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.model.Estacion;
import co.edu.udec.model.Ruta;

public class SistemaTransporteServiceTest {

    private SistemaTransporteService servicio;

    @BeforeEach
    void setUp() {
        servicio = new SistemaTransporteService();
    }

    @Test
    void debeInicializarAmbasEstructuras() {
        assertNotNull(servicio.getArbol());
        assertNotNull(servicio.getGrafo());
    }

    @Test
    void debeContenerLasDoceEstacionesEnAmbasEstructuras() {

        assertEquals(12, servicio.getGrafo().obtenerVertices().size());

        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);

            assertInstanceOf(Estacion.class, servicio.getArbol().buscar(id));
            assertTrue(servicio.getGrafo().existeVertice(id));
        }

    }

    @Test
    void debeMantenerLasEstructurasSincronizadas() {
        assertTrue(servicio.estanSincronizadas());
    }

    @Test
    void debeDetectarUnaEstacionQueNoEsteEnElGrafo() {

        servicio.getGrafo().eliminarVertice("E01");

        assertFalse(servicio.estanSincronizadas());

    }

    @Test
    void debeDetectarUnVerticeQueNoEsteEnElArbol() {

        servicio.getGrafo().agregarVertice("E13");

        assertFalse(servicio.estanSincronizadas());
        
    }

    // Comprueba que una estacion valida que se registre correctamente en el arbol y en el grafo
    @Test
    void debeRegistrarUnaNuevaEstacion() {
        
        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        assertNotNull(servicio.getArbol().buscar("E13"));
        assertTrue(servicio.getGrafo().existeVertice("E13"));
        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que no se permita registrar una estacion cuyo identificador ya existe
    @Test
    void noDebeRegistrarUnaEstacionDuplicada() {

        Estacion duplicada = new Estacion(
            "E01", 
            "Estacion duplicada", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(duplicada, "Z01"));

    }

    // Comprueba que no se permita registrar una estacion en una zona que no existe
    @Test
    void noDebeRegistrarEnUnaZonaInexistente() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, "Z99"));

        assertNull(servicio.getArbol().buscar("E13"));
        assertFalse(servicio.getGrafo().existeVertice("E13"));

    }

    // Comprueba que no se permite utilizar como zona un identificador que corresponde a una estacion
    @Test
    void noDebeRegistrarUnaEstacionDentroDeOtraEstacion() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, "E01"));

    }

    // Comprueba que no se acepten estaciones nulas
    @Test
    void noDebeRegistrarUnaEstacionNula() {
        assertFalse(servicio.registrarEstacion(null, "Z01"));
    }

    // Comprueba que no se acepte un identificador de zona nulo o vacio
    @Test
    void noDebeRegistrarConUnIdentificadorDeZonaInvalido() {

        Estacion nueva = new Estacion(
            "E13", 
            "Estacion de prueba", 
            "Sector de prueba", 
            true
        );

        assertFalse(servicio.registrarEstacion(nueva, null));
        assertFalse(servicio.registrarEstacion(nueva, ""));
        assertFalse(servicio.registrarEstacion(nueva, "   "));

    }

    // Comprueba que se pueda conectar correctamente dos estaciones existentes
    @Test
    void debeRegistrarUnaConexionEntreEstaciones() {

        assertTrue(servicio.registrarConexion("E01", "E05", 4.5));

        assertTrue(servicio.getGrafo().existeConexion("E01", "E05"));
        assertTrue(servicio.getGrafo().existeConexion("E05", "E01"));

        assertEquals(4.5, servicio.getGrafo().obtenerDistancia("E01", "E05"), 0.0001);

        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que no se permita conectar una estacion consigo misma
    @Test
    void noDebeRegistrarUnaConexionConsigoMisma() {
        assertFalse(servicio.registrarConexion("E01", "E01", 2.0));
    }

    // Comprueba que no se permita conectar estaciones que no existen
    @Test
    void noDebeRegistrarUnaConexionConEstacionesInexistentes() {
        assertFalse(servicio.registrarConexion("E01", "E99", 2.0));
        assertFalse(servicio.registrarConexion("E99", "E01", 2.0));
    }

    // Comprueba que no se permita registrar una conexion duplicada
    @Test
    void noDebeRegistrarUnaConexionDuplicada() {
        assertFalse(servicio.registrarConexion("E01", "E02", 3.0));
    }

    // Comprueba que las distancias invalidas sean rechazadas
    @Test
    void noDebeRegistrarDistanciasInvalidas() {
        assertFalse(servicio.registrarConexion("E01", "E02", 0));
        assertFalse(servicio.registrarConexion("E01", "E02", -2.5));
        assertFalse(servicio.registrarConexion("E01", "E02", Double.NaN));
        assertFalse(servicio.registrarConexion("E01", "E02", Double.POSITIVE_INFINITY));
    }

    // Comprueba que no se acepten identificadores nulos o vacios
    @Test
    void noDebeRegistrarUnaConexionConIdentificadoresInvalidos() {
        assertFalse(servicio.registrarConexion(null, "E02", 2.0));
        assertFalse(servicio.registrarConexion("E01", null, 2.0));
        assertFalse(servicio.registrarConexion("", "E02", 2.0));
        assertFalse(servicio.registrarConexion("E01", "   ", 2.0));
    }

    // Comprueba que una estacion se elimine correctamente del arbol y del grafo
    @Test
    void debeEliminarUnaEstacionDeAmbasEstructuras() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion Experimental",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(nueva, "Z01");

        assertTrue(servicio.eliminarEstacion("E13"));

        assertNull(servicio.getArbol().buscar("E13"));
        assertFalse(servicio.getGrafo().existeVertice("E13"));
        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que al eliminar una estacion tambien desaparezcan todas sus conexiones
    @Test
    void debeEliminarLasConexionesDeLaEstacion() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion Experimental",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(nueva, "Z01");

        servicio.registrarConexion("E13", "E01", 2.0);
        servicio.registrarConexion("E13", "E02", 3.0);

        assertTrue(servicio.eliminarEstacion("E13"));

        assertFalse(servicio.getGrafo().existeConexion("E13", "E01"));
        assertFalse(servicio.getGrafo().existeConexion("E13", "E02"));

    }

    // Comprueba que las demas estaciones permanezcan registradas despues de eliminar una
    @Test
    void debeConservarLasDemasEstaciones() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion Experimental",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(nueva, "Z01");

        assertTrue(servicio.eliminarEstacion("E13"));

        assertEquals(12, servicio.getGrafo().obtenerVertices().size());

        for (int i = 1; i <= 12; i++) {

            String id = String.format("E%02d", i);

            assertNotNull(servicio.getArbol().buscar(id));
            assertTrue(servicio.getGrafo().existeVertice(id));

        }

    }

    // Comprueba que no se permita eliminar una estacion que no existe
    @Test
    void noDebeEliminarUnaEstacionInexistente() {
        assertFalse(servicio.eliminarEstacion("E99"));
    }

    // Comprueba que no se permita eliminar una zona del arbol mediante este metodo
    @Test
    void noDebeEliminarUnaZona() {

        assertFalse(servicio.eliminarEstacion("Z01"));

        assertNotNull(servicio.getArbol().buscar("Z01"));

    }

    // Comprobar que no se acepten identificadores nulos o vacios
    @Test
    void noDebeEliminarConUnIdentificadorInvalido() {
        assertFalse(servicio.eliminarEstacion(null));
        assertFalse(servicio.eliminarEstacion(""));
        assertFalse(servicio.eliminarEstacion("   "));
    }

    // Comprobar que se pueda buscar una estacion mediante el ID
    @Test
    void debeBuscarUnaEstacionPorSuIdentificador() {

        Estacion estacion = servicio.buscarEstacion("E01");

        assertNotNull(estacion);
        assertEquals("Terminal Norte", estacion.getNombre());
        assertEquals("E01", estacion.getId());

    }

    // Comprobar que la busqueda devuelva null cuando la estacion no existe
    @Test
    void debeDevolverNullCuandoLaEstacionNoExiste() {
        assertNull(servicio.buscarEstacion("E99"));
    }

    // Comprobar que la busqueda no devuelva zonas cuando se utiliza su identificador
    @Test
    void noDebeBuscarUnaZonaComoEstacion() {
        assertNull(servicio.buscarEstacion("Z01"));
    }

    // Comprobar que se rechacen identificadores nulos o vacios en la busqueda
    @Test
    void debeValidarElIdentificadorDeBusqueda() {
        assertNull(servicio.buscarEstacion(null));
        assertNull(servicio.buscarEstacion(""));
        assertNull(servicio.buscarEstacion("   "));
    }

    // Comprobar que se obtengan las estaciones correspondientes a una zona
    @Test
    void debeObtenerLasEstacionesDeUnaZona() {

        var estaciones = servicio.obtenerEstacionesPorZona("Z01");

        assertEquals(4, estaciones.size());

        assertTrue(estaciones.stream().anyMatch(e -> e.getId().equals("E01")));

        assertTrue(estaciones.stream().anyMatch(e -> e.getId().equals("E02")));

        assertTrue(estaciones.stream().anyMatch(e -> e.getId().equals("E03")));

        assertTrue(estaciones.stream().anyMatch(e -> e.getId().equals("E04")));

    }

    // Comprobar que una zona inexistente devuelva una lista vacia
    @Test
    void debeDevolverListaVaciaParaUnaZonaInexistente() {
        assertTrue(servicio.obtenerEstacionesPorZona("Z99").isEmpty());
    }

    // Comprobar que no se utilice una estacion como identificador de una zona
    @Test
    void noDebeObtenerEstacionesUsandoUnaEstacionComoZona() {
        assertTrue(servicio.obtenerEstacionesPorZona("E01").isEmpty());
    }

    // Comprobar que no se obtenga el listado completo de estaciones registradas
    @Test
    void debeObtenerTodasLasEstaciones() {

        var estaciones = servicio.obtenerEstaciones();

        assertEquals(12, estaciones.size());

        for (int i = 1; i <= 12; i++) {

            String id = String.format("E%02d", i);

            assertTrue(estaciones.stream().anyMatch(e -> e.getId().equals(id)));

        }

    }

    // Comprobar que el listado completo no incluya zonas ni la raiz del arbol
    @Test
    void elListadoCompletoSoloDebeContenerEstaciones() {

        var estaciones = servicio.obtenerEstaciones();

        assertTrue(estaciones.stream().allMatch(Estacion.class::isInstance));

    }

    // Comprobar que se pueden consultar los vecinos en una estacion
    @Test
    void debeObtenerLosVecinosDeUnaEstacion() {

        var vecinos = servicio.obtenerVecinos("E02");

        assertEquals(3, vecinos.size());

        assertTrue(vecinos.contains("E01"));
        assertTrue(vecinos.contains("E03"));
        assertTrue(vecinos.contains("E05"));

    }

    // Comprobar que una estacion sin conexiones devuelva una lista vacia
    @Test
    void debeDevolverListaVaciaParaUnaEstacionAislada() {

        Estacion nueva = new Estacion(
            "E13",
            "Estación aislada",
            "Sector de prueba",
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        assertTrue(servicio.obtenerVecinos("E13").isEmpty());

    }

    // Comprobar que una estacion inexistente no tenga vecinos
    @Test
    void debeDevolverListaVaciaParaUnaEstacionInexistente() {
        assertTrue(servicio.obtenerVecinos("E99").isEmpty());
    }

    // Comprobar que se pueda identificar una conexion directa entre estaciones
    @Test
    void debeDetectarEstacionesConectadas() {
        assertTrue(servicio.estanConectadas("E01", "E02"));
        assertTrue(servicio.estanConectadas("E02", "E01"));
    }

    // Comprobar que se detecte cuando dos estaciones no tienen conexion directa
    @Test
    void debeDetectarEstacionesNoConectadas() {
        assertFalse(servicio.estanConectadas("E01", "E12"));
    }

    // Comprobar que no se consideren conectadas estaciones inexistentes
    @Test
    void noDebeConsiderarConectadasEstacionesInexistentes() {
        assertFalse(servicio.estanConectadas("E01", "E99"));
        assertFalse(servicio.estanConectadas("E99", "E01"));
    }

    // Comprobar que se obtenga correctamente el grado de una estacion
    @Test
    void debeObtenerElGradoDeUnaEstacion() {
        assertEquals(1, servicio.obtenerGradosEstacion("E01"));
        assertEquals(3, servicio.obtenerGradosEstacion("E02"));
        assertEquals(4, servicio.obtenerGradosEstacion("E05"));
        assertEquals(5, servicio.obtenerGradosEstacion("E08"));
    }

    // Comprobar que una estacion aislada tenga grado cero
    @Test
    void unaEstacionAisladaDebeTenerGradoCero() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion aislada",
            "Sector de prueba",
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        assertEquals(0, servicio.obtenerGradosEstacion("E13"));

    }

    // Comprobar que una estacion inexistente devuelva -1 como grado
    @Test
    void debeDevolverMenosUnoParaUnaEstacionInexistente() {
        assertEquals(-1, servicio.obtenerGradosEstacion("E99"));
    }

    // Comprobar que el recorrido BFS visite todas las estaciones de la red
    @Test
    void debeRealizarRecorridoBFS() {

        var recorrido = servicio.recorrerRedBFS("E01");

        assertEquals(12, recorrido.size());
        assertEquals("E01", recorrido.get(0));

        // Ninguna estacion debe aparecer mas de una vez
        assertEquals(12, recorrido.stream().distinct().count());

    }

    // Comprobar que el recorrido BFS devuelva una lista vacia si la estacion no existe
    @Test
    void bfsDebeRechazarUnaEstacionInexistente() {
        assertTrue(servicio.recorrerRedBFS("E99").isEmpty());
    }

    // Comprobar que BFS pueda recorrer una estacion que no tenga conexiones
    @Test
    void bfsDebeRecorrerUnaEstacionAislada() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion aislada",
            "Sector de prueba",
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        var recorrido = servicio.recorrerRedBFS("E13");

        assertEquals(1, recorrido.size());
        assertEquals("E13", recorrido.get(0));

    }

    // Comprobar que el recorrido DFS visite todas las estaciones de la red
    @Test
    void debeRealizarRecorridoDFS() {

        var recorrido = servicio.recorrerRedDFS("E01");

        assertEquals(12, recorrido.size());
        assertEquals("E01", recorrido.get(0));

        // Ninguna estacion debe aparecer mas de una vez
        assertEquals(12, recorrido.stream().distinct().count());

    }

    // Comprobar que el recorrido DFS devuelva una lista vacia si la estacion no existe
    @Test
    void dfsDebeRechazarUnaEstacionInexistente() {
        assertTrue(servicio.recorrerRedDFS("E99").isEmpty());
    }

    // Comprobar que DFS pueda recorrer una estacion que no tenga conexiones
    @Test
    void dfsDebeRecorrerUnaEstacionAislada() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion aislada",
            "Sector de prueba",
            true
        );

        assertTrue(servicio.registrarEstacion(nueva, "Z01"));

        var recorrido = servicio.recorrerRedDFS("E13");

        assertEquals(1, recorrido.size());
        assertEquals("E13", recorrido.get(0));

    }

    // Comprobar encontrar un camino entre dos estaciones
    @Test
    void debeCalcularCaminoMasCortoEntreEstaciones() {

        List<String> camino = servicio.calcularCaminoMasCorto("E01", "E05");

        assertFalse(camino.isEmpty());
        assertEquals("E01", camino.get(0));
        assertEquals("E05", camino.get(camino.size() - 1));

    }

    // Comprobar encontrar el camino de menor distancia
    @Test
    void debeEncontrarElCaminoDeMenorDistancia() {

        List<String> camino = servicio.calcularCaminoMasCorto("E01", "E05");

        assertEquals(List.of("E01", "E02", "E05"), camino);

    }

    // Comprobar devolver una lista vacia si el origen no existe
    @Test
    void debeRechazarOrigenInexistenteEnCaminoMasCorto() {

        List<String> camino = servicio.calcularCaminoMasCorto("E99", "E05");

        assertTrue(camino.isEmpty());

    }

    // Comprobar devolver una lista vacia si el destino no existe
    @Test
    void debeRechazarDestinoInexistenteEnCaminoMasCorto() {

        List<String> camino = servicio.calcularCaminoMasCorto("E01", "E99");

        assertTrue(camino.isEmpty());

    }

    // Comprobar calcular el camino hacia la misma estacion
    @Test
    void debeCalcularCaminoHaciaLaMismaEstacion() {

        List<String> camino = servicio.calcularCaminoMasCorto("E01", "E01");

        assertEquals(List.of("E01"), camino);

    }

    // Comprobar devolver una lista vacia si las estaciones no estan conectadas
    @Test
    void debeRechazarCaminoEntreEstacionesDesconectadas() {

        Estacion aislada = new Estacion(
            "E13",
            "Estacion Aislada",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(aislada, "Z01");

        List<String> camino = servicio.calcularCaminoMasCorto("E01", "E13");

        assertTrue(camino.isEmpty());

    }

    // Comprobar calcular la distancia de un recorrido
    @Test
    void debeCalcularDistanciaDeUnCamino() {

        List<String> camino = List.of("E01", "E02", "E05");

        double distancia = servicio.calcularDistanciaCamino(camino);

        assertEquals(7.0, distancia, 0.001);

    }

    // Comprobar rechazar un camino vacio
    @Test
    void debeRechazarCaminoVacio() {

        double distancia = servicio.calcularDistanciaCamino(List.of());

        assertEquals(-1, distancia);

    }

    // Comprobar rechazar un camino con valor nulo
    @Test
    void debeRechazarCaminoNulo() {

        double distancia = servicio.calcularDistanciaCamino(null);

        assertEquals(-1, distancia);

    }

    // Comprobar rechazar un camino que contenga una estacion inexistente
    @Test
    void debeRechazarCaminoConEstacionInexistente() {

        List<String> camino = List.of("E01", "E99");

        double distancia = servicio.calcularDistanciaCamino(camino);

        assertEquals(-1, distancia);

    }

    // Comprobar rechazar un camino sin conexion entre estaciones
    @Test
    void debeRechazarCaminoSinConexionEntreEstaciones() {

        List<String> camino = List.of("E01", "E05", "E12");

        double distancia = servicio.calcularDistanciaCamino(camino);

        assertEquals(-1, distancia);

    }

    // Comprobar calcular distancia de una sola estacion
    @Test
    void debeCalcularDistanciaDeUnaSolaEstacion() {

        List<String> camino = List.of("E01");

        double distancia = servicio.calcularDistanciaCamino(camino);

        assertEquals(0, distancia, 0.001);
        
    }

    // Comprobar que existan tres rutas iniciales
    @Test
    void debeObtenerLasTresRutasIniciales() {

        List<Ruta> rutas = servicio.obtenerRutas();

        assertEquals(3, rutas.size());

    }

    // Comprobar obtener los identificadores de las rutas correctamente
    @Test
    void debeObtenerIdentificadoresDeRutasCorrectos() {
    
        List<Ruta> rutas = servicio.obtenerRutas();

        assertEquals("R01", rutas.get(0).getId());
        assertEquals("R02", rutas.get(1).getId());
        assertEquals("R03", rutas.get(2).getId());

    }

    // Comprobar la modificacion de la lista devuelta no afecte al servicio
    @Test
    void noDebePermitirModificarLaListaInternaDeRutas() {

        List<Ruta> rutas = servicio.obtenerRutas();

        rutas.clear();

        assertEquals(3, servicio.obtenerRutas().size());

    }

    // Comprobar buscar una ruta existente por identificador
    @Test
    void debeBuscarRutaPorIdentificador() {

        Ruta ruta = servicio.buscarRuta("R02");

        assertNotNull(ruta);
        assertEquals("R02", ruta.getId());
        assertEquals("Centro a Sur", ruta.getNombre());

    }

    // Comprobar el retorno de una ruta inexistente
    @Test
    void debeRetornarNullCuandoLaRutaNoExiste() {

        Ruta ruta = servicio.buscarRuta("R99");

        assertNull(ruta);

    }

    // Comprobar rechazar un identificador nulo al buscar una ruta
    @Test
    void debeRechazarIdentificadorNuloAlBuscarRuta() {

        Ruta ruta = servicio.buscarRuta(null);

        assertNull(ruta);

    }

    // Comprobar rechazar un identificador vacio al buscar una ruta
    @Test
    void debeRechazarIdentificadorVacioAlBuscarRuta() {

        Ruta ruta = servicio.buscarRuta("   ");

        assertNull(ruta);

    }

    // Comprobaciones de la validacion de la rutas

    @Test
    void debeValidarRutaNorteCentro() {
        assertTrue(servicio.validarRuta("R01"));
    }

    @Test
    void debeValidarRutaCentroSur() {
        assertTrue(servicio.validarRuta("R02"));
    }

    @Test
    void debeValidarRutaNorteSur() {
        assertTrue(servicio.validarRuta("R03"));
    }

    // Comprobar rechazar una ruta inexistente
    @Test
    void debeRechazarRutaInexistente() {
        assertFalse(servicio.validarRuta("R99"));
    }

    // Comprobar que un valor nulo en una ruta debe ser invalido
    @Test
    void debeRechazarIdentificadorNuloAlValidarRuta() {
        assertFalse(servicio.validarRuta(null));
    }

    // Comprobar una ruta con una conexion inexistente debe ser invalida
    @Test
    void debeRechazarRutaConConexionInexistente() {

        Ruta ruta = servicio.buscarRuta("R01");

        // Buscar la estacion Crespo en el sistema
        Estacion crespo = servicio.buscarEstacion("E02");

        // Eliminar Crespo de la secuencia de la ruta
        ruta.eliminarEstacion(crespo);

        // La ruta ahora intenta conectar E01 directamente con E05
        assertFalse(servicio.validarRuta("R01"));

    }

    // Comprobar el calculo de las rutas
    @Test
    void debeCalcularDistanciaDeRutaNorteCentro() {

        double distancia = servicio.calcularDistanciaRuta("R01");

        assertEquals(10.2, distancia, 0.001);

    }

    @Test
    void debeCalcularDistanciaDeRutaCentroSur() {

        double distancia = servicio.calcularDistanciaRuta("R02");

        assertEquals(11.7, distancia, 0.001);

    }

    @Test
    void debeCalcularDistanciaDeRutaNorteSur() {

        double distancia = servicio.calcularDistanciaRuta("R03");

        assertEquals(18.0, distancia, 0.001);

    }

    // Comprobar rechazar una ruta inexistente
    @Test
    void debeRechazarCalculoDeDistanciaDeRutaInexistente() {

        double distancia = servicio.calcularDistanciaRuta("R99");

        assertEquals(-1, distancia);

    }

    // Comprobar rechazar un calculo de distancia con ID nulo
    @Test
    void debeRechazarCalculoDeDistanciaConIdNulo() {

        double distancia = servicio.calcularDistanciaRuta(null);

        assertEquals(-1, distancia);

    }

    // Comprobar rechazar un calculo de distancia de ruta invalida
    @Test
    void debeRechazarCalculoDeDistanciaDeRutaInvalida() {

        Ruta ruta = servicio.buscarRuta("R01");

        // Retirar la estacion Crespo de la ruta
        Estacion crespo = servicio.buscarEstacion("E02");
        ruta.eliminarEstacion(crespo);

        double distancia = servicio.calcularDistanciaRuta("R01");

        assertEquals(-1, distancia);

    }

    // Comprobar eliminar una estacion que pertenezca a una ruta
    @Test
    void noDebeEliminarEstacionPertenecienteAUnaRuta() {

        boolean resultado = servicio.eliminarEstacion("E02");

        assertFalse(resultado);

        assertNotNull(servicio.buscarEstacion("E02"));
        assertTrue(servicio.getGrafo().existeVertice("E02"));

    }

    @Test
    void debeConservarLasRutasCuandoSeRechazaUnaEliminacion() {

        servicio.eliminarEstacion("E02");

        assertEquals(3, servicio.obtenerRutas().size());

        assertNotNull(servicio.buscarRuta("R01"));
        assertNotNull(servicio.buscarRuta("R02"));
        assertNotNull(servicio.buscarRuta("R03"));

    }

    @Test
    void debeEliminarEstacionQueNoPerteneceANingunaRuta() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion Experimental",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(nueva, "Z01");

        boolean resultado = servicio.eliminarEstacion("E13");

        assertTrue(resultado);
        assertNull(servicio.buscarEstacion("E13"));
        assertFalse(servicio.getGrafo().existeVertice("E13"));

    }

    @Test
    void debeMantenerSincronizadasLasEstructurasAlEliminarEstacion() {

        Estacion nueva = new Estacion(
            "E13",
            "Estacion Experimental",
            "Zona Norte",
            true
        );

        servicio.registrarEstacion(nueva, "Z01");

        servicio.eliminarEstacion("E13");

        assertTrue(servicio.estanSincronizadas());

    }

    // Comprueba que se encuentren todas las rutas que pasan por una estacion
    @Test
    void debeObtenerRutasPorEstacion() {

        List<Ruta> rutas = servicio.obtenerRutasPorEstacion("E05");

        assertEquals(3, rutas.size());
        assertTrue(rutas.stream().anyMatch(ruta -> ruta.getId().equals("R01")));
        assertTrue(rutas.stream().anyMatch(ruta -> ruta.getId().equals("R02")));
        assertTrue(rutas.stream().anyMatch(ruta -> ruta.getId().equals("R03")));

    }

    // Comprueba que una estacion utilizada por una sola ruta devuelva esa ruta
    @Test
    void debeObtenerUnaSolaRutaPorEstacion() {

        List<Ruta> rutas = servicio.obtenerRutasPorEstacion("E07");

        assertEquals(1, rutas.size());
        assertEquals("R01", rutas.get(0).getId());

    }

    // Comprueba que una estacion inexistente no devuelva rutas
    @Test
    void noDebeObtenerRutasDeUnaEstacionInexistente() {

        List<Ruta> rutas = servicio.obtenerRutasPorEstacion("E99");

        assertTrue(rutas.isEmpty());

    }

    // Comprueba que un identificador nulo o vacio devuelva una lista vacia
    @Test
    void debeDevolverListaVaciaConIdentificadorInvalido() {

        assertTrue(servicio.obtenerRutasPorEstacion(null).isEmpty());
        assertTrue(servicio.obtenerRutasPorEstacion("").isEmpty());
        assertTrue(servicio.obtenerRutasPorEstacion("   ").isEmpty());

    }

    // Comprueba que se obtengan las estaciones de una ruta en el orden correcto
    @Test
    void debeObtenerEstacionesDeUnaRuta() {

        List<Estacion> estaciones = servicio.obtenerEstacionesDeRuta("R01");

        assertEquals(5, estaciones.size());
        assertEquals("E01", estaciones.get(0).getId());
        assertEquals("E02", estaciones.get(1).getId());
        assertEquals("E05", estaciones.get(2).getId());
        assertEquals("E06", estaciones.get(3).getId());
        assertEquals("E07", estaciones.get(4).getId());
        
    }

    // Comprueba que una ruta inexistente devuelva una lista vacia
    @Test
    void debeDevolverListaVaciaParaRutaInexistente() {

        assertTrue(servicio.obtenerEstacionesDeRuta("R99").isEmpty());

    }

    // Comprueba que modificar la lista obtenida no altere la ruta original
    @Test
    void debeProtegerLasEstacionesOriginalesDeUnaRuta() {

        List<Estacion> estaciones = servicio.obtenerEstacionesDeRuta("R01");

        estaciones.clear();

        assertEquals(5, servicio.buscarRuta("R01").getEstaciones().size());

    }

}
