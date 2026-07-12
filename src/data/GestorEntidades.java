package data;

import java.util.ArrayList;
import java.util.List;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

// Gestiona una coleccion de entidades que comparten el contrato Registrable.
public class GestorEntidades {

    private List<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
    }

    // Agrega una entidad cualquiera que cumpla el contrato Registrable.
    public void agregar(Registrable entidad) {
        entidades.add(entidad);
    }

    public List<Registrable> getEntidades() {
        return entidades;
    }

    // Carga datos de ejemplo combinando las tres clases.
    public void cargarDatosDeEjemplo() {
        entidades.add(new GuiaTuristico("Ana Pérez", "12.345.678-9", "Inglés"));
        entidades.add(new Vehiculo("GH-JK-45", "Van", 12));
        entidades.add(new ColaboradorExterno("Luis Soto", "9.876.543-2", "Fotografía Sur"));
        entidades.add(new GuiaTuristico("Marco Díaz", "15.111.222-3", "Alemán"));
        entidades.add(new Vehiculo("LM-NP-78", "Bus", 40));
    }

    // Recorre la coleccion y usa instanceof para diferenciar el tipo de cada objeto.
    public void mostrarTodas() {
        for (Registrable entidad : entidades) {
            // El contrato comun: toda entidad sabe mostrar su resumen.
            System.out.println(entidad.mostrarResumen());

            // Logica diferenciada segun el tipo real del objeto.
            if (entidad instanceof GuiaTuristico) {
                System.out.println("   -> Es un guía. Puede dirigir tours.");
            } else if (entidad instanceof Vehiculo) {
                System.out.println("   -> Es un vehículo. Requiere revisión técnica.");
            } else if (entidad instanceof ColaboradorExterno) {
                System.out.println("   -> Es un colaborador externo. Trabaja por contrato.");
            }
        }
    }
}