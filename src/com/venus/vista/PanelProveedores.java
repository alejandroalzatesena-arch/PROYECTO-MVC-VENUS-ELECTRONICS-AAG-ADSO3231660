package com.venus.vista;

import com.venus.controlador.ProveedorControlador;
import com.venus.dto.ProveedorDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * VISTA - PanelProveedores
 * Usa ProveedorDTO para llenar la tabla. No importa Proveedor del modelo.
 */
public class PanelProveedores extends JPanel {

    private ProveedorControlador controlador = new ProveedorControlador();

    private JTextField campoNombre    = new JTextField(15);
    private JTextField campoContacto  = new JTextField(15);
    private JTextField campoTelefono  = new JTextField(15);
    private JTextField campoEmail     = new JTextField(15);
    private JTextField campoDireccion = new JTextField(15);
    private JLabel     lblMensaje     = new JLabel(" ");

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Nombre", "Contacto", "Telefono", "Email", "Direccion"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    public PanelProveedores() {
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Proveedores");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearFormulario(), new JScrollPane(tabla));
        division.setDividerLocation(300);
        add(division, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                int fila = tabla.getSelectedRow();
                idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
                campoNombre.setText((String) modeloTabla.getValueAt(fila, 1));
                campoContacto.setText((String) modeloTabla.getValueAt(fila, 2));
                campoTelefono.setText((String) modeloTabla.getValueAt(fila, 3));
                campoEmail.setText((String) modeloTabla.getValueAt(fila, 4));
                campoDireccion.setText((String) modeloTabla.getValueAt(fila, 5));
            }
        });
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Proveedor"));

        panel.add(new JLabel("Nombre:"));     panel.add(campoNombre);
        panel.add(new JLabel("Contacto:"));   panel.add(campoContacto);
        panel.add(new JLabel("Telefono:"));   panel.add(campoTelefono);
        panel.add(new JLabel("Email:"));      panel.add(campoEmail);
        panel.add(new JLabel("Direccion:"));  panel.add(campoDireccion);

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
            controlador.guardar(campoNombre.getText(), campoContacto.getText(),
                    campoTelefono.getText(), campoEmail.getText(), campoDireccion.getText());
            mostrarMensaje("Proveedor guardado correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void actualizar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un proveedor de la tabla.", false); return; }
        try {
            controlador.actualizar(idSeleccionado, campoNombre.getText(), campoContacto.getText(),
                    campoTelefono.getText(), campoEmail.getText(), campoDireccion.getText());
            mostrarMensaje("Proveedor actualizado.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void eliminar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un proveedor de la tabla.", false); return; }
        int ok = JOptionPane.showConfirmDialog(this, "¿Eliminar este proveedor?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            try {
                controlador.eliminar(idSeleccionado);
                mostrarMensaje("Proveedor eliminado.", true);
                limpiar(); cargarTabla();
            } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            // El controlador retorna ProveedorDTO, no Proveedor del modelo
            List<ProveedorDTO> lista = controlador.listarTodos();
            for (ProveedorDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getNombre(), dto.getContacto(),
                        dto.getTelefono(), dto.getEmail(), dto.getDireccion()
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiar() {
        campoNombre.setText(""); campoContacto.setText(""); campoTelefono.setText("");
        campoEmail.setText(""); campoDireccion.setText("");
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
