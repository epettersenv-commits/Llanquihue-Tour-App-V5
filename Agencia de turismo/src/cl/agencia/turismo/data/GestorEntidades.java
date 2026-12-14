package cl.agencia.turismo.data;

import cl.agencia.turismo.model.*;

import java.util.ArrayList;

/**
 * Administra en una sola colección todas las entidades Registrable de la agencia
 * (personas y servicios turísticos)
 *
 * @author Elizabeth Pettersen
 */
public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    /**
     * Agrega una entidad a la colección. Si es una persona, revisa que su rut no esté registrado
     *
     * @param entidad entidad a agregar
     * @return true si se agregó, false si es una persona con un rut ya registrado
     */
    public boolean agregar(Registrable entidad) {
        if (entidad instanceof Persona) {
            String rut = ((Persona) entidad).getRut();
            for (Registrable existente : entidades) {
                if (existente instanceof Persona && ((Persona) existente).getRut().equalsIgnoreCase(rut)) {
                    return false;
                }
            }
        }
        entidades.add(entidad);
        return true;
    }

    /**
     * @return una copia de la lista de entidades
     */
    public ArrayList<Registrable> getEntidades() {
        return new ArrayList<>(entidades);
    }

    public int total() {
        return entidades.size();
    }

    /**
     * Recorre la colección y junta el resumen de cada entidad. Se llama a mostrarResumen() desde una
     * referencia de tipo Registrable y Java ejecuta la versión de cada clase (polimorfismo)
     *
     * @return un resumen por línea
     */
    public String obtenerResumenes() {
        StringBuilder resumenes = new StringBuilder();
        for (Registrable entidad : entidades) {
            resumenes.append(entidad.mostrarResumen()).append("\n");
        }
        return resumenes.toString();
    }

    /**
     * Muestra por consola todas las entidades
     */
    public void mostrarEntidades() {
        if (entidades.isEmpty()) {
            System.out.println("Sin entidades registradas");
            return;
        }
        System.out.println(obtenerResumenes());
        System.out.println("(" + entidades.size() + " entidad(es))");
    }

    /**
     * Genera un reporte por tipo de entidad. Se usa instanceof porque cada clase aporta un dato propio
     * que Registrable no expone (sueldo, especialidad, horas)
     *
     * @return el reporte en texto
     */
    public String generarReporte() {
        int empleados = 0;
        int sueldoTotal = 0;
        int guias = 0;
        StringBuilder especialidades = new StringBuilder();
        int clientes = 0;
        int servicios = 0;
        double horasTotales = 0;

        for (Registrable entidad : entidades) {
            if (entidad instanceof Empleado) {
                Empleado empleado = (Empleado) entidad;
                empleados++;
                sueldoTotal += empleado.getSueldoBase();
            } else if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                guias++;
                if (especialidades.length() > 0) {
                    especialidades.append(", ");
                }
                especialidades.append(guia.getEspecialidad());
            } else if (entidad instanceof Cliente) {
                clientes++;
            } else if (entidad instanceof ServicioTuristico) {
                ServicioTuristico servicio = (ServicioTuristico) entidad;
                servicios++;
                horasTotales += servicio.getDuracionHoras();
            }
        }

        return "Empleados: " + empleados + " (sueldo base total: $" + sueldoTotal + ")\n"
                + "Guías turísticos: " + guias + " (especialidades: " + especialidades + ")\n"
                + "Clientes: " + clientes + "\n"
                + "Servicios turísticos: " + servicios + " (" + horasTotales + " horas en total)";
    }
}
