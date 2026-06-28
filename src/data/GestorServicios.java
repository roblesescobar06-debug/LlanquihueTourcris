package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {

    public ServicioTuristico[] crearServicios() {
        ServicioTuristico[] servicios = new ServicioTuristico[6];

        servicios[0] = new RutaGastronomica("Sabores del Sur", 4, 5);
        servicios[1] = new RutaGastronomica("Ruta Cervecera", 3, 4);

        servicios[2] = new PaseoLacustre("Travesía Llanquihue", 2, "Catamarán");
        servicios[3] = new PaseoLacustre("Atardecer en el Lago", 3, "Lancha");

        servicios[4] = new ExcursionCultural("Frutillar Histórico", 5, "Teatro del Lago");
        servicios[5] = new ExcursionCultural("Colonos Alemanes", 6, "Museo Colonial");

        return servicios;
    }
}