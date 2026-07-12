package model;

// Vehiculo NO es una PersonaAgencia, pero SI es Registrable (implementa el contrato).
public class Vehiculo implements Registrable {
    private String patente;
    private String tipo;
    private int capacidad;

    public Vehiculo(String patente, String tipo, int capacidad) {
        this.patente = patente;
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "Vehículo: " + tipo + " | Patente: " + patente + " | Capacidad: " + capacidad + " pasajeros";
    }
}