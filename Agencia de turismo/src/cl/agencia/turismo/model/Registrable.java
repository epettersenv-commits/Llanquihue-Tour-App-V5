package cl.agencia.turismo.model;

/**
 * Contrato común de las entidades que se pueden registrar y gestionar en la agencia
 * (personas y servicios turísticos)
 */
public interface Registrable {

    /**
     * @return el tipo de entidad, por ejemplo, "Guía turístico" o "Paseo lacustre"
     */
    String getTipo();

    /**
     * @return un resumen de la entidad en una línea, adaptado a su tipo
     */
    String mostrarResumen();
}
