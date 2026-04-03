package com.venus.vista;

import com.venus.controlador.EmpleadoControlador;
import com.venus.dto.EmpleadoDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * VISTA - PanelEmpleados
 * Usa EmpleadoDTO para llenar la tabla. No importa Empleado del modelo.
 */
public class PanelEmpleados extends JPanel {

    private EmpleadoControlador controlador = new EmpleadoControlador();

    private JTextField campoNombre   = new JTextField(15);
    private JTextField campoApellido = new JTextField(15);
    private JTextField campoCargo    = new JTextField(15);
    private JTextField campoTelefono = new JTextField(15);
    private JTextField campoEmail    = new JTextField(15);
    private JTextField campoSalario  = new JTextField(15);
    private JLabel     lblMensaje    = new JLabel(" ");

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Nombre", "Apellido", "Cargo", "Telefono", "Email", "Salario"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public PanelEmpleados() {
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Empleados");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearFormulario(), new JScrollPane(tabla));
        division.setDividerLocation(310);
        add(division, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                int fila = tabla.getSelectedRow();
                idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
                campoNombre.setText((String) modeloTabla.getValueAt(fila, 1));
                campoApellido.setText((String) modeloTabla.getValueAt(fila, 2));
                campoCargo.setText((String) modeloTabla.getValueAt(fila, 3));
                campoTelefono.setText((String) modeloTabla.getValueAt(fila, 4));
                campoEmail.setText((String) modeloTabla.getValueAt(fila, 5));
                // Limpiamos el formato de moneda para mostrar solo el numero
                campoSalario.setText(modeloTabla.getValueAt(fila, 6).toString()
                        .replaceAll("[^0-9.]", ""));
            }
        });
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));

        panel.add(new JLabel("Nombre:"));   panel.add(campoNombre);
        panel.add(new JLabel("Apellido:")); panel.add(campoApellido);
        panel.add(new JLabel("Cargo:"));    panel.add(campoCargo);
        panel.add(new JLabel("Telefono:")); panel.add(campoTelefono);
        panel.add(new JLabel("Email:"));    panel.add(campoEmail);
        panel.add(new JLabel("Salario:"));  panel.add(campoSalario);

        JButton btnGuardar    = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar   = new JButton("Eliminar");
        JButton btnNuevo      = new JButton("Nuevo");

        btnGuardar.setBackground(new Color(70, 130, 180));  btnGuardar.setForeground(Color.WHITE);
        btnEliminar.setBackground(new Color(178, 34, 34));  btnEliminar.setForeground(Color.WHITE);

        panel.add(btnGuardar);    panel.add(btnActualizar);
        panel.add(btnEliminar);   panel.add(btnNuevo);

        btnGuardar.addActionListener(e    -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e   -> eliminar());
        btnNuevo.addActionListener(e      -> limpiar());

        return panel;
    }

    private void guardar() {
        try {
            controlador.guardar(campoNombre.getText(), campoApellido.getText(), campoCargo.getText(),
                    campoTelefono.getText(), campoEmail.getText(), campoSalario.getText());
            mostrarMensaje("Empleado guardado correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void actualizar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un empleado de la tabla.", false); return; }
        try {
            controlador.actualizar(idSeleccionado, campoNombre.getText(), campoApellido.getText(),
                    campoCargo.getText(), campoTelefono.getText(), campoEmail.getText(), campoSalario.getText());
            mostrarMensaje("Empleado actualizado.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void eliminar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un empleado de la tabla.", false); return; }
        int ok = JOptionPane.showConfirmDialog(this, "¿Eliminar este empleado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            try {
                controlador.eliminar(idSeleccionado);
                mostrarMensaje("Empleado eliminado.", true);
                limpiar(); cargarTabla();
            } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            // El controlador retorna EmpleadoDTO, no Empleado del modelo
            List<EmpleadoDTO> lista = controlador.listarTodos();
            for (EmpleadoDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getNombre(), dto.getApellido(),
                        dto.getCargo(), dto.getTelefono(), dto.getEmail(),
                        MONEDA.format(dto.getSalario())
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiar() {
        campoNombre.setText(""); campoApellido.setText(""); campoCargo.setText("");
        campoTelefono.setText(""); campoEmail.setText(""); campoSalario.setText("");
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
