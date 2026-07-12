package ui;

import javax.swing.JOptionPane;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

// Interfaz grafica simple basada en JOptionPane para ingresar y visualizar entidades.
public class MenuPrincipal {

    private GestorEntidades gestor;

    public MenuPrincipal() {
        this.gestor = new GestorEntidades();
    }

    // Metodo que arranca el menu y se repite hasta que el usuario elige salir.
    public void iniciar() {
        boolean continuar = true;

        while (continuar) {
            String opcion = JOptionPane.showInputDialog(null,
                    "=== Llanquihue Tour - Gestión de Entidades ===\n\n"
                            + "1. Agregar Guía Turístico\n"
                            + "2. Agregar Vehículo\n"
                            + "3. Mostrar todas las entidades\n"
                            + "4. Salir\n\n"
                            + "Ingrese una opción:",
                    "Menú Principal",
                    JOptionPane.QUESTION_MESSAGE);

            // Si el usuario cierra la ventana o cancela, opcion es null: salimos.
            if (opcion == null) {
                continuar = false;
                continue;
            }

            switch (opcion) {
                case "1":
                    agregarGuia();
                    break;
                case "2":
                    agregarVehiculo();
                    break;
                case "3":
                    mostrarEntidades();
                    break;
                case "4":
                    continuar = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
            }
        }

        JOptionPane.showMessageDialog(null, "¡Gracias por usar el sistema!");
    }

    // Pide los datos de un guia y lo agrega a la coleccion.
    private void agregarGuia() {
        String nombre = JOptionPane.showInputDialog(null, "Nombre del guía:");
        String rut = JOptionPane.showInputDialog(null, "RUT del guía:");
        String idioma = JOptionPane.showInputDialog(null, "Idioma que maneja:");

        // Validacion basica: si algun campo esta vacio o cancelado, no se agrega.
        if (nombre == null || rut == null || idioma == null) {
            JOptionPane.showMessageDialog(null, "Registro cancelado.");
            return;
        }

        GuiaTuristico guia = new GuiaTuristico(nombre, rut, idioma);
        gestor.agregar(guia);
        JOptionPane.showMessageDialog(null, "Guía agregado correctamente:\n" + guia.mostrarResumen());
    }

    // Pide los datos de un vehiculo y lo agrega a la coleccion.
    private void agregarVehiculo() {
        String patente = JOptionPane.showInputDialog(null, "Patente del vehículo:");
        String tipo = JOptionPane.showInputDialog(null, "Tipo (Van, Bus, Auto):");
        String capacidadTexto = JOptionPane.showInputDialog(null, "Capacidad (número de pasajeros):");

        if (patente == null || tipo == null || capacidadTexto == null) {
            JOptionPane.showMessageDialog(null, "Registro cancelado.");
            return;
        }

        // Convertimos el texto ingresado a numero entero.
        int capacidad;
        try {
            capacidad = Integer.parseInt(capacidadTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La capacidad debe ser un número. Registro cancelado.");
            return;
        }

        Vehiculo vehiculo = new Vehiculo(patente, tipo, capacidad);
        gestor.agregar(vehiculo);
        JOptionPane.showMessageDialog(null, "Vehículo agregado correctamente:\n" + vehiculo.mostrarResumen());
    }

    // Recorre la coleccion y arma un texto con el resumen de cada entidad, diferenciando por tipo.
    private void mostrarEntidades() {
        if (gestor.getEntidades().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay entidades registradas todavía.");
            return;
        }

        StringBuilder texto = new StringBuilder("=== Entidades registradas ===\n\n");

        for (Registrable entidad : gestor.getEntidades()) {
            texto.append(entidad.mostrarResumen()).append("\n");

            // instanceof para agregar una nota segun el tipo real.
            if (entidad instanceof GuiaTuristico) {
                texto.append("   -> Puede dirigir tours.\n\n");
            } else if (entidad instanceof Vehiculo) {
                texto.append("   -> Requiere revisión técnica.\n\n");
            } else if (entidad instanceof ColaboradorExterno) {
                texto.append("   -> Trabaja por contrato.\n\n");
            }
        }

        JOptionPane.showMessageDialog(null, texto.toString());
    }
}