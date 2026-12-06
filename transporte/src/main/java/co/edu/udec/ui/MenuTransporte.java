package co.edu.udec.ui;

import java.util.List;
import java.util.Scanner;

import co.edu.udec.model.Estacion;
import co.edu.udec.model.Ruta;
import co.edu.udec.services.SistemaTransporteService;

public class MenuTransporte {

    private final SistemaTransporteService servicio;
    private final Scanner scanner;

    public MenuTransporte(SistemaTransporteService servicio) {
        this.servicio = servicio;
        this.scanner = new Scanner(System.in);
    }

    // Inicia el ciclo principal del menu
    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n==================================");
            System.out.println("   SISTEMA DE TRANSPORTE URBANO");
            System.out.println("==================================");
            System.out.println("1. Consultar estaciones");
            System.out.println("2. Consultar estaciones por zona");
            System.out.println("3. Registrar estacion");
            System.out.println("4. Consultar conexiones de una estacion");
            System.out.println("5. Registrar conexion");
            System.out.println("6. Buscar camino mas corto");
            System.out.println("7. Consultar rutas");
            System.out.println("8. Consultar estaciones de una ruta");
            System.out.println("9. Consultar rutas por estacion");
            System.out.println("10. Consultar distancia de una ruta");
            System.out.println("11. Mostrar arbol de transporte");
            System.out.println("12. Recorrer red BFS");
            System.out.println("13. Recorrer red DFS");
            System.out.println("14. Mostrar grafo de transporte");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> consultarEstaciones();
                case 2 -> consultarEstacionesPorZona();
                case 3 -> registrarEstacion();
                case 4 -> consultarConexiones();
                case 5 -> registrarConexion();
                case 6 -> consultarCaminoMasCorto();
                case 7 -> consultarRutas();
                case 8 -> consultarEstacionesDeRuta();
                case 9 -> consultarRutasPorEstacion();
                case 10 -> consultarDistanciaRuta();
                case 11 -> mostrarArbol();
                case 12 -> recorrerBFS();
                case 13 -> recorrerDFS();
                case 14 -> mostrarGrafo();
                case 0 -> System.out.println("Finalizando el sistema...");
                default -> System.out.println("Opcion no valida.");
                
            }

        } while (opcion != 0);
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void consultarEstaciones() {
        System.out.println("\nESTACIONES REGISTRADAS");

        for (Estacion estacion : servicio.obtenerEstaciones()) {
            System.out.println(estacion);
        }
    }

    private void consultarEstacionesPorZona() {
        System.out.print("Ingrese el ID de la zona (Z01, Z02, Z03): ");
        String id = scanner.nextLine();

        List<Estacion> estaciones = servicio.obtenerEstacionesPorZona(id);

        if (estaciones.isEmpty()) {
            System.out.println("No se encontraron estaciones para esa zona.");
            return;
        }

        estaciones.forEach(System.out::println);
    }

    private void registrarEstacion() {
        System.out.print("ID de la estación: ");
        String id = scanner.nextLine();

        System.out.print("Nombre de la estacion: ");
        String nombre = scanner.nextLine();

        System.out.print("Ubicacion: ");
        String ubicacion = scanner.nextLine();

        System.out.print("ID de la zona: ");
        String idZona = scanner.nextLine();

        Estacion estacion = new Estacion(id, nombre, ubicacion, true);

        if (servicio.registrarEstacion(estacion, idZona)) {
            System.out.println("Estacion registrada correctamente.");
        } else {
            System.out.println("No fue posible registrar la estacion.");
        }
    }

    private void consultarConexiones() {
        System.out.print("ID de la estacion: ");
        String id = scanner.nextLine();

        List<String> vecinos = servicio.obtenerVecinos(id);

        if (vecinos.isEmpty()) {
            System.out.println("No hay conexiones o la estacion no existe.");
            return;
        }

        System.out.println("Estaciones conectadas: " + vecinos);
    }

    private void registrarConexion() {
        System.out.print("ID de la estacion de origen: ");
        String origen = scanner.nextLine();

        System.out.print("ID de la estacion de destino: ");
        String destino = scanner.nextLine();

        System.out.print("Distancia en kilometros: ");

        try {
            double distancia = Double.parseDouble(scanner.nextLine());

            if (servicio.registrarConexion(origen, destino, distancia)) {
                System.out.println("Conexion registrada correctamente.");
            } else {
                System.out.println("No fue posible registrar la conexion.");
            }

        } catch (NumberFormatException e) {
            System.out.println("La distancia debe ser numerica.");
        }
    }

    private void consultarCaminoMasCorto() {
        System.out.print("Estacion de origen: ");
        String origen = scanner.nextLine();

        System.out.print("Estacion de destino: ");
        String destino = scanner.nextLine();

        List<String> camino = servicio.calcularCaminoMasCorto(origen, destino);

        if (camino.isEmpty()) {
            System.out.println("No existe un camino entre esas estaciones.");
            return;
        }

        double distancia = servicio.calcularDistanciaCamino(camino);

        System.out.println("Camino mas corto: " + camino);
        System.out.println("Distancia total: " + distancia + " km");
    }

    private void consultarRutas() {
        System.out.println("\nRUTAS DISPONIBLES");

        for (Ruta ruta : servicio.obtenerRutas()) {
            System.out.println(ruta);
        }
    }

    private void consultarEstacionesDeRuta() {
        System.out.print("ID de la ruta: ");
        String id = scanner.nextLine();

        List<Estacion> estaciones = servicio.obtenerEstacionesDeRuta(id);

        if (estaciones.isEmpty()) {
            System.out.println("No se encontro la ruta.");
            return;
        }

        System.out.println("Recorrido de la ruta:");
        estaciones.forEach(System.out::println);
    }

    private void consultarRutasPorEstacion() {
        System.out.print("ID de la estacion: ");
        String id = scanner.nextLine();

        List<Ruta> rutas = servicio.obtenerRutasPorEstacion(id);

        if (rutas.isEmpty()) {
            System.out.println("No se encontraron rutas para esa estacion.");
            return;
        }

        rutas.forEach(System.out::println);
    }

    private void consultarDistanciaRuta() {
        System.out.print("ID de la ruta: ");
        String id = scanner.nextLine();

        double distancia = servicio.calcularDistanciaRuta(id);

        if (distancia < 0) {
            System.out.println("La ruta no existe o no es valida.");
        } else {
            System.out.println("Distancia total: " + distancia + " km");
        }
    }

    private void mostrarArbol() {
        System.out.println("\nJERARQUIA DEL SISTEMA");
        servicio.getArbol().mostrarArbol();
    }

    private void recorrerBFS() {
        System.out.print("Estacion inicial: ");
        String inicio = scanner.nextLine();

        List<String> recorrido = servicio.recorrerRedBFS(inicio);
        System.out.println("Recorrido BFS: " + recorrido);
    }

    private void recorrerDFS() {
        System.out.print("Estacion inicial: ");
        String inicio = scanner.nextLine();

        List<String> recorrido = servicio.recorrerRedDFS(inicio);
        System.out.println("Recorrido DFS: " + recorrido);
    }

    // Muestra las conexiones de toda la red de transporte
    private void mostrarGrafo() {
        servicio.getGrafo().mostrarGrafo();
    }

}
