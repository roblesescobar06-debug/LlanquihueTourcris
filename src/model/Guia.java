package model;

public class Guia extends Persona {
    private String especialidad;
    private int aniosExperiencia;

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String toString() {
        return "Guia{" + super.toString() +
                ", especialidad='" + especialidad + '\'' +
                ", aniosExperiencia=" + aniosExperiencia +
                '}';
    }

    public Guia(String nombre, String rut, String correo, Direccion direccion, String especialidad, int aniosExperiencia) {
        super(nombre, rut, correo, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;

    }
}