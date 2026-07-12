package model;

// Interfaz que define el contrato comun para todas las entidades gestionables.
// Cualquier clase que implemente Registrable esta obligada a tener mostrarResumen().
public interface Registrable {

    // Metodo sin cuerpo: cada clase que implemente esta interfaz debe definirlo.
    String mostrarResumen();
}