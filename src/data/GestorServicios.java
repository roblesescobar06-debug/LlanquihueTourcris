package data;

import java.util.ArrayList;
import java.util.List;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {

    // Coleccion polimorfica: guarda objetos de distintas subclases
    public List<ServicioTuristico> crearServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica("Sabores del Sur", 4, 5));
        servicios.add(new PaseoLacustre("Travesía Llanquihue", 2, "Catamarán"));
        servicios.add(new ExcursionCultural("Frutillar Histórico", 5, "Teatro del Lago"));
        servicios.add(new RutaGastronomica("Ruta Cervecera", 3, 4));
        servicios.add(new PaseoLacustre("Atardecer en el Lago", 3, "Lancha"));

        return servicios;
    }
}