package cl.agencia.turismo.data;

import cl.agencia.turismo.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra la colección de servicios turísticos de la agencia
 * La lista es de tipo ServicioTuristico, por lo que admite cualquier subclase (polimorfismo)
 *
 * @author Elizabeth Pettersen
 */
public class GestorServicios {
    private final List<ServicioTuristico> servicios = new ArrayList<>();

    /**
     * Agrega un servicio turístico a la colección
     *
     * @param servicio servicio a agregar (cualquier subclase de ServicioTuristico)
     */
    public void agregar(ServicioTuristico servicio) {
        servicios.add(servicio);
    }

    /**
     * Carga en la lista dos objetos de cada tipo de servicio turístico
     */
    public void cargarServiciosDePrueba() {
        agregar(new RutaGastronomica("Sabores del Lago", 4.5, 5));
        agregar(new RutaGastronomica("Ruta del Kuchen", 3, 3));
        agregar(new PaseoLacustre("Atardecer en el Lago Llanquihue", 2, "Catamarán"));
        agregar(new PaseoLacustre("Navegación al Volcán Osorno", 1.5, "Lancha"));
        agregar(new ExcursionCultural("Herencia Alemana", 5, "Museo Colonial Alemán de Frutillar"));
        agregar(new ExcursionCultural("Historia de Puerto Varas", 3.5, "Iglesia del Sagrado Corazón"));
    }

    /**
     * @return una copia de la lista de servicios
     */
    public List<ServicioTuristico> getServicios() {
        return new ArrayList<>(servicios);
    }

    /**
     * Recorre la lista y muestra cada servicio. Se llama a mostrarResumen() desde una
     * referencia de tipo ServicioTuristico y Java ejecuta la versión de cada subclase
     */
    public void mostrarServicios() {
        if (servicios.isEmpty()) {
            System.out.println("Sin servicios registrados");
            return;
        }
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio.mostrarResumen());
        }
        System.out.println("(" + servicios.size() + " servicio(s))");
    }
}