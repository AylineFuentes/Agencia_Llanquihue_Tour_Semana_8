package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;
import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    private List<ServicioTuristico> servicios;

    public GestorServicios(){
        this.servicios = new ArrayList<>();
        cargarServiciosIniciales();
    }

    private void cargarServiciosIniciales(){
        servicios.add(new RutaGastronomica("RG-01", "Asado Patagónico en Ensenada", 52000, 4, "Cordero al Palo y Papas Chilotas", 4));
        servicios.add(new PaseoLacustre("PL-01", "Paseo al Atardecer frente al Volcán Osorno", 39000, 2, "Velero", 10));
        servicios.add(new ExcursionCultural("EC-01", "Recorrido por Casonas Históricas", 31000, 3, "Barrio Patrimonial Puerto Varas", true));
        servicios.add(new RutaGastronomica("RG-02", "Mariscos y Cocina Costera en Calbuco", 49000, 5, "Paila Marina y Cancato", 4));
        servicios.add(new PaseoLacustre("PL-02", "Crucero Diurno Cuenca del Llanquihue", 62000, 6, "Catamarán Ejecutivo", 45));
        servicios.add(new ExcursionCultural("EC-02", "Circuito de Iglesias Patrimoniales", 33000, 4, "Iglesia Sagrado Corazón de Jesús", false));
    }

    public List<ServicioTuristico> obtenerServicios() {
        return servicios;
    }
}
