package com.venus.vista;

import com.venus.controlador.VentaControlador;
import com.venus.dto.ClienteDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * VISTA - PanelClientes
 *
 * Permite:
 *  - Buscar un cliente existente por cedula y cargarlo en sesion.
 *  - Registrar clientes nuevos.
 *  - Ver la tabla con todos los clientes registrados.
 */
public class PanelClientes extends JPanel {

    private VentaControlador controlador;

    // Buscador rapido por cedula
    private JTextField campoBuscarCedula = new JTextField(14);

    // Formulario de registro
    private JTextField    campoCedula   = new JTextField(15);
    private JTextField    campoNombre   = new JTextField(15);
    private JTextField    campoApellido = new JTextField(15);
    private JTextField    campoEdad     = new JTextField(15);
    private JTextField    campoTelefono = new JTextField(15);
    private JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Ninguno", "A", "B", "C"});
    private JLabel        lblMensaje    = new JLabel(" ");

    // Tabla con todos los clientes
    private String[] columnas = {"ID", "Cedula", "Nombre Completo", "Edad", "Telefono", "Tipo"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    public PanelClientes(VentaControlador controlador) {
        this.controlador = controlador;
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Clientes");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearPanelIzquierdo(), new JScrollPane(tabla));
        division.setDividerLocation(340);
        add(division, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);

        // Al hacer clic en una fila de la tabla, precargamos la cedula en el buscador
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                String cedula = modeloTabla.getValueAt(tabla.getSelectedRow(), 1).toString();
                campoBuscarCedula.setText(cedula);
            }
        });
    }

    private JPanel crearPanelIzquierdo() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        // --- Buscador rapido por cedula ---
        JPanel buscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        buscar.setBorder(BorderFactory.createTitledBorder("Cargar cliente existente"));
        JButton btnBuscar = new JButton("Buscar y Cargar");
        btnBuscar.setBackground(new Color(34, 139, 34));
        btnBuscar.setForeground(Color.WHITE);
        buscar.add(new JLabel("Cedula:"));
        buscar.add(campoBuscarCedula);
        buscar.add(btnBuscar);
        btnBuscar.addActionListener(e -> buscarPorCedula());
        // Tambien busca al presionar Enter en el campo cedula
        campoBuscarCedula.addActionListener(e -> buscarPorCedula());

        // --- Formulario de registro ---
        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Registrar cliente nuevo"));

        form.add(new JLabel("Cedula:"));    form.add(campoCedula);
        form.add(new JLabel("Nombre:"));    form.add(campoNombre);
        form.add(new JLabel("Apellido:"));  form.add(campoApellido);
        form.add(new JLabel("Edad:"));      form.add(campoEdad);
        form.add(new JLabel("Telefono:"));  form.add(campoTelefono);
        form.add(new JLabel("Tipo:"));      form.add(comboTipo);
        form.add(new JLabel("<html><small><i>A=40%  B=20%  C=10% dto.</i></small></html>"));
        form.add(new JLabel(""));

        JButton btnGuardar = new JButton("Registrar Cliente");
        JButton btnLimpiar = new JButton("Limpiar");
        btnGuardar.setBackground(new Color(70, 130, 180));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        botones.add(btnGuardar);
        botones.add(btnLimpiar);

        btnGuardar.addActionListener(e -> registrarCliente());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(buscar,  BorderLayout.NORTH);
        panel.add(form,    BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private void buscarPorCedula() {
        try {
            ClienteDTO dto = controlador.buscarClientePorCedula(campoBuscarCedula.getText());
            if (dto == null) {
                // No existe: pre-llenamos la cedula en el formulario de registro
                campoCedula.setText(campoBuscarCedula.getText());
                mostrarMensaje("Cliente no encontrado. Registralo con el formulario.", false);
            } else {
                mostrarMensaje("Cliente cargado en sesion: "
                        + dto.getNombreCompleto() + " | " + dto.getTipo(), true);
            }
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void registrarCliente() {
        try {
            ClienteDTO dto = controlador.registrarCliente(
                    campoCedula.getText(), campoNombre.getText(), campoApellido.getText(),
                    campoEdad.getText(), campoTelefono.getText(),
                    (String) comboTipo.getSelectedItem());
            mostrarMensaje("Cliente registrado y cargado. ID: " + dto.getId()
                    + " | " + dto.getNombreCompleto() + " | " + dto.getTipo(), true);
            limpiarFormulario();
            cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    // Carga la tabla con TODOS los clientes registrados
    public void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            List<ClienteDTO> lista = controlador.listarClientes();
            for (ClienteDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getCedula(), dto.getNombreCompleto(),
                        dto.getEdad(), dto.getTelefono(), dto.getTipo()
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar tabla: " + ex.getMessage(), false); }
    }

    public void limpiarFormulario() {
        campoCedula.setText(""); campoNombre.setText(""); campoApellido.setText("");
        campoEdad.setText(""); campoTelefono.setText(""); comboTipo.setSelectedIndex(0);
        campoBuscarCedula.setText(""); lblMensaje.setText(" ");
        tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
