package model;

/**
 * Clase que extiende a Persona (herencia).
 * Representa a un empleado de la agencia, como un guia turistico.
 */
public class Empleado extends Persona {
    private String cargo;
    private double sueldo;

    public Empleado(String nombre, String rut, String correo, Direccion direccion,
                    String cargo, double sueldo) {
        super(nombre, rut, correo, direccion); // Llama al constructor de Persona
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    // Getters y setters
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + getNombre() + '\'' +
                ", rut='" + getRut() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", cargo='" + cargo + '\'' +
                ", sueldo=" + sueldo +
                ", direccion=" + getDireccion() +
                '}';
    }
}