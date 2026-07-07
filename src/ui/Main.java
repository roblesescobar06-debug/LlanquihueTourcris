package ui;

import java.util.List;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        List<ServicioTuristico> servicios = gestor.crearServicios();

        System.out.println("=== Servicios turísticos de Llanquihue Tour ===\n");

        // Recorrido polimorfico: cada objeto responde segun su tipo real
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}