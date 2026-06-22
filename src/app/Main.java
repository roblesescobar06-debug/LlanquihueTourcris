package app;

import service.GestorColaboradores;

public class Main {
    public static void main(String[] args) {

        // Creamos el gestor que maneja la colección
        GestorColaboradores gestor = new GestorColaboradores();

        // Cargamos los datos desde el archivo CSV
        gestor.cargarDesdeArchivo("resources/colaboradores.csv");

        // 1) Recorrido: mostrar todos los colaboradores
        System.out.println("===== TODOS LOS COLABORADORES =====");
        gestor.listarTodos();

        // 2) Búsqueda: buscar por nombre
        System.out.println("\n===== BUSQUEDA POR NOMBRE (contiene 'maria') =====");
        gestor.buscarPorNombre("maria");

        // 3) Filtro: mostrar solo los guías
        System.out.println("\n===== SOLO GUIAS =====");
        gestor.filtrarGuias();
    }
}