package ui;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        ServicioTuristico[] servicios = gestor.crearServicios();

        System.out.println("=== Servicios turísticos de Llanquihue Tour ===\n");

        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
        }
    }
}