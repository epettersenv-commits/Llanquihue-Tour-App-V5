package cl.agencia.turismo.ui;

import cl.agencia.turismo.data.GestorEntidades;
import cl.agencia.turismo.model.Direccion;
import cl.agencia.turismo.model.GuiaTuristico;
import cl.agencia.turismo.model.RutaGastronomica;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana para ingresar nuevas entidades (guías y rutas gastronómicas) y ver las registradas
 *
 * @author Elizabeth Pettersen
 */
public class VentanaRegistro extends JFrame {
    private final GestorEntidades gestorEntidades;
    private final JTextArea areaRegistros = new JTextArea();

    //Campos del formulario de guía
    private final JTextField txtRut = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtApellido = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtIdioma = new JTextField();
    private final JTextField txtCalle = new JTextField();
    private final JTextField txtNumero = new JTextField();
    private final JTextField txtComuna = new JTextField();
    private final JTextField txtRegion = new JTextField();
    private final JTextField txtEspecialidad = new JTextField();

    //Campos del formulario de ruta gastronómica
    private final JTextField txtNombreRuta = new JTextField();
    private final JTextField txtDuracion = new JTextField();
    private final JTextField txtParadas = new JTextField();

    public VentanaRegistro(GestorEntidades gestorEntidades) {
        this.gestorEntidades = gestorEntidades;

        setTitle("Llanquihue Tour - Registro de entidades");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Guía turístico", crearPanelGuia());
        pestanas.addTab("Ruta gastronómica", crearPanelRuta());
        add(pestanas, BorderLayout.NORTH);

        areaRegistros.setEditable(false);
        add(new JScrollPane(areaRegistros), BorderLayout.CENTER);

        JButton btnReporte = new JButton("Ver reporte por tipo");
        btnReporte.addActionListener(e -> verReporte());
        add(btnReporte, BorderLayout.SOUTH);

        actualizarRegistros();
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelGuia() {
        JPanel formulario = new JPanel(new GridLayout(0, 4, 8, 6));
        agregarCampo(formulario, "Rut: ", txtRut);
        agregarCampo(formulario, "Nombre: ", txtNombre);
        agregarCampo(formulario, "Apellido: ", txtApellido);
        agregarCampo(formulario, "Teléfono: ", txtTelefono);
        agregarCampo(formulario, "Email: ", txtEmail);
        agregarCampo(formulario, "Idioma: ", txtIdioma);
        agregarCampo(formulario, "Calle: ", txtCalle);
        agregarCampo(formulario, "Número: ", txtNumero);
        agregarCampo(formulario, "Comuna: ", txtComuna);
        agregarCampo(formulario, "Región: ", txtRegion);
        agregarCampo(formulario, "Especialidad: ", txtEspecialidad);

        JButton btnAgregar = new JButton("Agregar guía");
        btnAgregar.addActionListener(e -> agregarGuia());

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(formulario, BorderLayout.CENTER);
        panel.add(btnAgregar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelRuta() {
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 6));
        agregarCampo(formulario, "Nombre de la ruta: ", txtNombreRuta);
        agregarCampo(formulario, "Duración (horas): ", txtDuracion);
        agregarCampo(formulario, "Número de paradas: ", txtParadas);

        JButton btnAgregar = new JButton("Agregar ruta");
        btnAgregar.addActionListener(e -> agregarRuta());

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(formulario, BorderLayout.CENTER);
        panel.add(btnAgregar, BorderLayout.SOUTH);
        return panel;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    /**
     * Crea un guía con los datos del formulario. Si algún dato no es válido, muestra el error
     */
    private void agregarGuia() {
        try {
            Direccion direccion = new Direccion(txtCalle.getText(), Integer.parseInt(txtNumero.getText().trim()),
                    txtComuna.getText(), txtRegion.getText());
            GuiaTuristico guia = new GuiaTuristico(txtRut.getText(), txtNombre.getText(), txtApellido.getText(),
                    txtTelefono.getText(), txtEmail.getText(), direccion, txtIdioma.getText(), txtEspecialidad.getText());

            if (!gestorEntidades.agregar(guia)) {
                mostrarError("Ya existe una persona registrada con ese rut");
                return;
            }
            limpiar(txtRut, txtNombre, txtApellido, txtTelefono, txtEmail, txtIdioma,
                    txtCalle, txtNumero, txtComuna, txtRegion, txtEspecialidad);
            actualizarRegistros();
            JOptionPane.showMessageDialog(this, "Guía agregado:\n" + guia.mostrarResumen());
        } catch (NumberFormatException e) {
            mostrarError("El número de la dirección debe ser un número entero");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    /**
     * Crea una ruta gastronómica con los datos del formulario. Si algún dato no es válido, muestra el error
     */
    private void agregarRuta() {
        try {
            double duracion = Double.parseDouble(txtDuracion.getText().trim().replace(',', '.'));
            int paradas = Integer.parseInt(txtParadas.getText().trim());
            RutaGastronomica ruta = new RutaGastronomica(txtNombreRuta.getText(), duracion, paradas);

            gestorEntidades.agregar(ruta);
            limpiar(txtNombreRuta, txtDuracion, txtParadas);
            actualizarRegistros();
            JOptionPane.showMessageDialog(this, "Ruta agregada:\n" + ruta.mostrarResumen());
        } catch (NumberFormatException e) {
            mostrarError("La duración debe ser un número y las paradas un número entero");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    private void actualizarRegistros() {
        areaRegistros.setText(gestorEntidades.obtenerResumenes());
    }

    private void verReporte() {
        JOptionPane.showMessageDialog(this, gestorEntidades.generarReporte(), "Reporte por tipo",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.ERROR_MESSAGE);
    }

    private void limpiar (JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }
}
