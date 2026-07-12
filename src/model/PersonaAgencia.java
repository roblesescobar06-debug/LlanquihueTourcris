package model;

// Superclase base para las entidades que son personas (guias, colaboradores).
public class PersonaAgencia {
    protected String nombre;
    protected String rut;

    public PersonaAgencia(String nombre, String rut) {
        this.nombre = nombre;
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRut() {
        return rut;
    }
}