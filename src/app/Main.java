package app;

import model.Direccion;
import model.Empleado;
import model.Persona;

/**
 * Clase principal que prueba el modelo de clases de Llanquihue Tour.
 */
public class Main {
    public static void main(String[] args) {
        // Direcciones (objetos compuestos dentro de Persona/Empleado)
        Direccion dir1 = new Direccion("Av. Vicente Perez Rosales", 1250, "Llanquihue", "Los Lagos");
        Direccion dir2 = new Direccion("Calle Los Volcanes", 340, "Puerto Varas", "Los Lagos");
        Direccion dir3 = new Direccion("Camino Ensenada", 78, "Puerto Montt", "Los Lagos");

        // 1) Un cliente (Persona)
        Persona cliente = new Persona("Camila Soto", "18.456.789-2",
                "camila.soto@mail.com", dir1);

        // 2) Un guia turistico (Empleado - hereda de Persona)
        Empleado guia = new Empleado("Rodrigo Munoz", "15.234.567-8",
                "rodrigo.munoz@llanquihuetour.cl", dir2, "Guia Turistico", 850000);

        // 3) Un coordinador (Empleado)
        Empleado coordinador = new Empleado("Valentina Reyes", "16.987.654-3",
                "valentina.reyes@llanquihuetour.cl", dir3, "Coordinadora de Tours", 1200000);

        // Mostrar resultados por consola usando toString()
        System.out.println("=== Sistema Llanquihue Tour ===");
        System.out.println("\nCliente registrado:");
        System.out.println(cliente);

        System.out.println("\nEmpleados registrados:");
        System.out.println(guia);
        System.out.println(coordinador);
    }
}