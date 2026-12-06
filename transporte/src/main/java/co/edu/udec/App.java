package co.edu.udec;

import co.edu.udec.services.SistemaTransporteService;
import co.edu.udec.ui.MenuTransporte;


public class App 
{
    public static void main( String[] args )
    {
        // Inicializa las estructuras y los datos del sistema
        SistemaTransporteService servicio = new SistemaTransporteService();

        // Inicia la interfaz de consola
        MenuTransporte menu = new MenuTransporte(servicio);
        menu.iniciar();

    }
}
