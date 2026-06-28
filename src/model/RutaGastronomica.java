package model;

public class RutaGastronomica extends ServicioTuristico {
    // Atributo propio de esta subclase
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras); // llama al constructor del padre
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    @Override
    public String toString() {
        return super.toString() + " | Paradas: " + numeroDeParadas;
    }
}