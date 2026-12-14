package cl.agencia.turismo.model;

/**
 * Paseo lacustre de la agencia. Hereda de ServicioTuristico y agrega el tipo de embarcación
 *
 * @author Elizabeth Pettersen
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    /**
     * Crea un paseo lacustre. Los datos comunes se envían a ServicioTuristico con super
     *
     * @param nombre          nombre del paseo
     * @param duracionHoras   duración en horas
     * @param tipoEmbarcacion tipo de embarcación (no puede estar vacío)
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    /**
     * @return el tipo de embarcación
     */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /**
     * @param tipoEmbarcacion nuevo tipo de embarcación (no puede ser nulo ni vacío)
     * @throws IllegalArgumentException si el tipo de embarcación es nulo o vacío
     */
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        if (tipoEmbarcacion == null || tipoEmbarcacion.isBlank()) {
            throw new IllegalArgumentException("El tipo de embarcación no puede estar vacío");
        }
        this.tipoEmbarcacion = tipoEmbarcacion.trim();
    }

    /**
     * @return el tipo de servicio
     */
    @Override
    public String getTipo() {
        return "Paseo lacustre";
    }

    /**
     * @return un resumen en una línea del paseo, con su tipo de embarcación
     */
    @Override
    public String mostrarResumen() {
        return "[" + getTipo() + "] " + getNombre() + " | " + getDuracionHoras() + " horas | Embarcación: " + tipoEmbarcacion;
    }

    /**
     * @return los datos del paseo, incluyendo los de ServicioTuristico
     */
    @Override
    public String toString() {
        return "---- PASEO LACUSTRE ----" + super.toString() +
                "\nTipo de embarcación: " + tipoEmbarcacion;
    }
}
