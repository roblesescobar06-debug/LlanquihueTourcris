package util;

public class Validador {

    // Valida que un texto no sea nulo ni esté vacío
    public static void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío.");
        }
    }

    // Valida que un número no sea negativo
    public static void validarNumeroPositivo(int valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser negativo.");
        }
    }
}