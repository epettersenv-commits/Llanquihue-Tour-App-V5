package cl.agencia.turismo.model;

/**
 * Excursión cultural de la agencia. Hereda de ServicioTuristico y agrega el lugar histórico
 *
 * @author Elizabeth Pettersen
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    /**
     * Crea una excursión cultural. Los datos comunes se envían a ServicioTuristico con super
     *
     * @param nombre         nombre de la excursión
     * @param duracionHoras  duración de la excursión
     * @param lugarHistorico lugar histórico que se visita (no puede estar vacío)
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    /**
     * @return el lugar histórico
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     * @param lugarHistorico nuevo lugar histórico (no puede ser nulo ni vacío)
     * @throws IllegalArgumentException si el lugar es nulo o vacío
     */
    public void setLugarHistorico(String lugarHistorico) {
        if (lugarHistorico == null || lugarHistorico.isBlank()) {
            throw new IllegalArgumentException("El lugar no puede estar vacío");
        }
        this.lugarHistorico = lugarHistorico.trim();
    }

    /**
     * @return el tipo de servicio
     */
    @Override
    public String getTipo() {
        return "Excursión cultural";
    }

    /**
     * @return un resumen en una línea de la excursión, con el lugar histórico que se visita
     */
    @Override
    public String mostrarResumen() {
        return "[" + getTipo() + "] " + getNombre() + " | " + getDuracionHoras() + " horas | Lugar: " + lugarHistorico;
    }

    /**
     * @return los datos de la excursión, incluyendo los de ServicioTuristico
     */
    @Override
    public String toString() {
        return "---- EXCURSIÓN CULTURAL ----" + super.toString() +
                "\nLugar histórico: " + lugarHistorico;
    }
}
