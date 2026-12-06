package co.edu.udec.structures.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import co.edu.udec.model.Estacion;
import co.edu.udec.model.SistemaTransporte;
import co.edu.udec.model.Zona;

public class GeneralTreeTest {

    private GeneralTree arbol;

    @BeforeEach
    void configurar() {

        SistemaTransporte sistema = new SistemaTransporte(
            "ST01", "Sistema de Transporte Urbano"
        );

        arbol = new GeneralTree(sistema);

    }

    // Prueba de insertar zonas y estaciones y encontrarlas por ID
    @Test
    void debeInsertarBuscarElemento() {
        
        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        assertTrue(arbol.insertar(zonaNorte, "ST01"));

        Estacion terminalNorte = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector Norte", 
            true
        );

        assertTrue(arbol.insertar(terminalNorte, "ZN01"));

        // Comprobamos que ambos elementos existen
        assertNotNull(arbol.buscar("ZN01"));
        assertNotNull(arbol.buscar("E01"));

        // Comprobamos que los nombres sean correctos
        assertEquals(
            "Zona Norte", 
            arbol.buscar("ZN01").getNombre()
        );

        assertEquals(
            "Terminal Norte", 
            arbol.buscar("E01").getNombre()
        );

    }

    // Comprueba que el arbol rechaza identificadores duplicados
    @Test
    void noDebePermitirIdentificadoresDuplicados() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Zona otraZona = new Zona(
            "ZN01", 
            "Otra Zona", 
            "Otro sector de Cartagena"
        );

        assertTrue(arbol.insertar(zonaNorte, "ST01"));

        assertFalse(arbol.insertar(otraZona, "ST01"));

        // El arbol debe conservar el elemento original
        assertEquals("Zona Norte", arbol.buscar("ZN01").getNombre());

    }

    // Comprueba que no se pueden insertar elementos
    @Test
    void noDebeInsertarCuandoPadreNoExiste() {

        Estacion estacion = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector Norte", 
            true
        );

        // Intentamos insertar la estacion bajo una zona inexistente
        assertFalse(arbol.insertar(estacion, "ZN99"));

        assertNull(arbol.buscar("E01"));

    }

    // Comprueba que podemos modificar la informacion de una estacion
    @Test
    void debeModificarUnaEstacion() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Estacion estacion = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(estacion, "ZN01");

        // Creamos una nueva version de la estacion con el mismo ID
        Estacion estacionActualizada = new Estacion(
            "E01", 
            "Terminal Norte Actualizada", 
            "Ubicacion actualizada", 
            false
        );

        // Comprobamos que la modificacion se realiza correctamente
        assertTrue(arbol.modificar("E01", estacionActualizada));

        assertEquals(
            "Terminal Norte Actualizada", 
            arbol.buscar("E01").getNombre()
        );

    }

    // Comprobamos que podemos eliminar una estacion
    @Test
    void debeEliminarUnaEstacion() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Estacion estacion = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(estacion, "ZN01");

        assertTrue(arbol.eliminar("E01"));

        assertNull(arbol.buscar("E01"));

        // La zona debe seguir existiendo
        assertNotNull(arbol.buscar("ZN01"));

    }

    // Comprueba que no podemos eliminar la raiz ni una zona que todavia contiene estaciones
    @Test
    void noDebeEliminarRaizNodosConHijos() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Estacion estacion = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(estacion, "ZN01");

        assertFalse(arbol.eliminar("ST01"));

        assertFalse(arbol.eliminar("ZN01"));

        // Ambos elementos deben seguir existiendo
        assertNotNull(arbol.buscar("ST01"));
        assertNotNull(arbol.buscar("ZN01"));

    }

    // Comprueba los niveles de los elementos del arbol
    @Test
    void debeObtenerElNivelDeElementos() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Estacion estacion = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(estacion, "ZN01");

        assertEquals(0, arbol.obtenerNivel("ST01"));
        assertEquals(1, arbol.obtenerNivel("ZN01"));
        assertEquals(2, arbol.obtenerNivel("E01"));

        // Un identificador inexistente debe devolver -1.
        assertEquals(-1, arbol.obtenerNivel("E99"));

    }

    // Comprueba que la altura del arbol se calcula correctamente
    @Test
    void debeCalcularLaAlturaArbol() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte"
        );

        Zona zonaCentro = new Zona(
            "ZC01", 
            "Zona Centro", 
            "Sector centro"
        );

        Estacion terminalNorte = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        Estacion crespo = new Estacion(
            "E02", 
            "Crespo", 
            "Barrio Crespo", 
            true
        );

        Estacion centroHistorico = new Estacion(
            "E05", 
            "Centro Histórico", 
            "Centro", 
            true
        );

        // Construimos las zonas y sus estaciones.
        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(zonaCentro, "ST01");

        arbol.insertar(terminalNorte, "ZN01");
        arbol.insertar(crespo, "ZN01");
        arbol.insertar(centroHistorico, "ZC01");

        // La ruta más larga tiene dos aristas.
        assertEquals(2, arbol.obtenerAltura());
    }

    // Comprueba que el recorrido DFS visita los nodos comenzando por la raiz y profundidad en cada rama
    @Test
    void debeRealizarRecorridoDFS() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte"
        );

        Zona zonaCentro = new Zona(
            "ZC01", 
            "Zona Centro", 
            "Sector centro"
        );

        Estacion terminalNorte = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        Estacion crespo = new Estacion(
            "E02", 
            "Crespo", 
            "Barrio Crespo", 
            true
        );

        Estacion centroHistorico = new Estacion(
            "E05", 
            "Centro Histórico", 
            "Centro", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(zonaCentro, "ST01");

        arbol.insertar(terminalNorte, "ZN01");
        arbol.insertar(crespo, "ZN01");
        arbol.insertar(centroHistorico, "ZC01");

        var recorrido = arbol.recorridoDFS();

        // Comprobamos la cantidad de elementos visitados.
        assertEquals(6, recorrido.size());

        // Comprobamos el orden del recorrido en profundidad.
        assertEquals("ST01", recorrido.get(0).getId());
        assertEquals("ZN01", recorrido.get(1).getId());
        assertEquals("E01", recorrido.get(2).getId());
        assertEquals("E02", recorrido.get(3).getId());
        assertEquals("ZC01", recorrido.get(4).getId());
        assertEquals("E05", recorrido.get(5).getId());

    }

    // Comprueba que el recorrido BFS visita los nodos
    @Test
    void debeRealizarRecorridoBFS() {

        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte"
        );

        Zona zonaCentro = new Zona(
            "ZC01", 
            "Zona Centro", 
            "Sector centro"
        );

        Estacion terminalNorte = new Estacion(
            "E01", 
            "Terminal Norte", 
            "Sector norte", 
            true
        );

        Estacion crespo = new Estacion(
            "E02", 
            "Crespo", 
            "Barrio Crespo", 
            true
        );

        Estacion centroHistorico = new Estacion(
            "E05", 
            "Centro Histórico", 
            "Centro", 
            true
        );

        arbol.insertar(zonaNorte, "ST01");
        arbol.insertar(zonaCentro, "ST01");

        arbol.insertar(terminalNorte, "ZN01");
        arbol.insertar(crespo, "ZN01");
        arbol.insertar(centroHistorico, "ZC01");

        var recorrido = arbol.recorridoBFS();

        assertEquals(6, recorrido.size());

        // Primero debe aparecer la raiz
        assertEquals("ST01", recorrido.get(0).getId());

        // Despues deben aparecer las dos zonas
        assertEquals("ZN01", recorrido.get(1).getId());
        assertEquals("ZC01", recorrido.get(2).getId());

        // Finalmente deben aparecer las estaciones
        assertEquals("E01", recorrido.get(3).getId());
        assertEquals("E02", recorrido.get(4).getId());
        assertEquals("E05", recorrido.get(5).getId());

    }

    // Comprueba que podemos construir el arbol completo con las tres zonas y las doce estaciones
    @Test
    void debeConstruirJerarquiaCompletaDelSistema() {

        // Creamos las tres zonas.
        Zona zonaNorte = new Zona(
            "ZN01", 
            "Zona Norte", 
            "Sector norte de Cartagena"
        );

        Zona zonaCentro = new Zona(
            "ZC01", 
            "Zona Centro", 
            "Sector central de Cartagena"
        );

        Zona zonaSur = new Zona(
            "ZS01", 
            "Zona Sur", 
            "Sector sur de Cartagena"
        );

        // Insertamos las zonas en la raiz
        assertTrue(arbol.insertar(zonaNorte, "ST01"));
        assertTrue(arbol.insertar(zonaCentro, "ST01"));
        assertTrue(arbol.insertar(zonaSur, "ST01"));

        // Estaciones de la Zona Norte
        assertTrue(arbol.insertar(new Estacion("E01", "Terminal Norte", "Sector norte", true), "ZN01"));
        assertTrue(arbol.insertar(new Estacion("E02", "Crespo", "Barrio Crespo", true), "ZN01"));
        assertTrue(arbol.insertar(new Estacion("E03", "Marbella", "Barrio Marbella", true), "ZN01"));
        assertTrue(arbol.insertar(new Estacion("E04", "Torices", "Barrio Torices", true), "ZN01"));

        // Estaciones de la Zona Centro
        assertTrue(arbol.insertar(new Estacion("E05", "Centro Histórico", "Centro", true), "ZC01"));
        assertTrue(arbol.insertar(new Estacion("E06", "Getsemaní", "Getsemaní", true), "ZC01"));
        assertTrue(arbol.insertar(new Estacion("E07", "Manga", "Barrio Manga", true), "ZC01"));
        assertTrue(arbol.insertar(new Estacion("E08", "Mercado Bazurto", "Bazurto", true), "ZC01"));

        // Estaciones de la Zona Sur
        assertTrue(arbol.insertar(new Estacion("E09", "La Castellana", "La Castellana", true), "ZS01"));
        assertTrue(arbol.insertar(new Estacion("E10", "El Recreo", "El Recreo", true), "ZS01"));
        assertTrue(arbol.insertar(new Estacion("E11", "Socorro", "El Socorro", true), "ZS01"));
        assertTrue(arbol.insertar(new Estacion("E12", "Terminal Sur", "Sector sur", true), "ZS01"));

        // Comprobamos que el arbol contiene los 16 nodos
        assertEquals(16, arbol.recorridoDFS().size());

        // Comprobamos que existen las tres zonas.
        assertNotNull(arbol.buscar("ZN01"));
        assertNotNull(arbol.buscar("ZC01"));
        assertNotNull(arbol.buscar("ZS01"));

        // Comprobamos que existen las doce estaciones
        for (int i = 1; i <= 12; i++) {
            String id = String.format("E%02d", i);
            assertNotNull(arbol.buscar(id));
        }

        // La altura esperada sigue siendo de dos aristas
        assertEquals(2, arbol.obtenerAltura());

        // La raíz tiene tres zonas como hijos
        assertEquals(3, arbol.obtenerHijos("ST01").size());

        // Cada zona contiene cuatro estaciones
        assertEquals(4, arbol.obtenerHijos("ZN01").size());
        assertEquals(4, arbol.obtenerHijos("ZC01").size());
        assertEquals(4, arbol.obtenerHijos("ZS01").size());

    }

}
