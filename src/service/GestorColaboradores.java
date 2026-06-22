package service;

import model.Direccion;
import model.Guia;
import model.Operador;
import model.Persona;
import util.Validador;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorColaboradores {

    // La colección genérica que guarda todos los colaboradores
    private List<Persona> colaboradores = new ArrayList<>();
    // Lee el archivo CSV y carga los colaboradores en la colección
    public void cargarDesdeArchivo(String ruta) {
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = lector.readLine()) != null) {

                // Saltar líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] campos = linea.split(";");

                try {
                    String tipo = campos[0];

                    // Datos comunes a toda Persona
                    String nombre = campos[1];
                    String rut = campos[2];
                    String correo = campos[3];
                    Direccion direccion = new Direccion(campos[4], Integer.parseInt(campos[5]), campos[6], campos[7]);

                    // Validaciones básicas
                    Validador.validarTexto(nombre, "nombre");
                    Validador.validarTexto(rut, "rut");

                    if (tipo.equalsIgnoreCase("GUIA")) {
                        String especialidad = campos[8];
                        int anios = Integer.parseInt(campos[9]);
                        Validador.validarNumeroPositivo(anios, "aniosExperiencia");
                        colaboradores.add(new Guia(nombre, rut, correo, direccion, especialidad, anios));

                    } else if (tipo.equalsIgnoreCase("OPERADOR")) {
                        String empresa = campos[8];
                        String tipoServicio = campos[9];
                        colaboradores.add(new Operador(nombre, rut, correo, direccion, empresa, tipoServicio));

                    } else {
                        System.out.println("Tipo desconocido, línea ignorada: " + linea);
                    }

                } catch (Exception e) {
                    System.out.println("Error al procesar la línea: " + linea + " -> " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }

    }
    // Recorre la lista e imprime todos los colaboradores
    public void listarTodos() {
        for (Persona p : colaboradores) {
            System.out.println(p);
        }
    }

    // Busca colaboradores cuyo nombre contenga el texto dado
    public void buscarPorNombre(String texto) {
        for (Persona p : colaboradores) {
            if (p.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                System.out.println(p);
            }
        }
    }

    // Filtra y muestra solo los que son Guía
    public void filtrarGuias() {
        for (Persona p : colaboradores) {
            if (p instanceof Guia) {
                System.out.println(p);
            }
        }
    }
}