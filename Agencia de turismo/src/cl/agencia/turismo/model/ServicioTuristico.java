package cl.agencia.turismo.model;

/**
 * SuperClase de los servicios turísticos de Llanquihue Tour
 * Contiene los atributos comunes y es extendida por RutaGastronomica, PaseoLacustre y ExcursionCultural (herencia)
 *
 * @author Elizabeth Pettersen
 */
public abstract class ServicioTuristico implements Registrable {
    private String nombre;
    private double duracionHoras;

    /**
     * Crea un servicio turístico validando cada dato
     *
     * @param nombre        nombre del servicio (no puede estar vacío)
     * @param duracionHoras duración en horas (debe ser mayor que 0)
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ServicioTuristico(String nombre, double duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    /**
     * @return el nombre del servicio
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre nuevo nombre (no puede ser nulo ni vacío)
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del servicio no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    /**
     * @return la duración en horas
     */
    public double getDuracionHoras() {
        return duracionHoras;
    }

    /**
     * @param duracionHoras nueva duración (debe ser mayor que 0)
     * @throws IllegalArgumentException si la duración es menor o igual a cero
     */
    public void setDuracionHoras(double duracionHoras) {
        if (duracionHoras <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero");
        }
        this.duracionHoras = duracionHoras;
    }

    /**
     * @return el tipo de servicio (lo define cada subclase)
     */
    @Override
    public abstract String getTipo();

    /**
     * @return los datos del servicio en texto legible
     */
    @Override
    public String toString() {
        return "\nNombre: " + nombre +
                "\nDuración: " + duracionHoras + " horas";
    }
}
