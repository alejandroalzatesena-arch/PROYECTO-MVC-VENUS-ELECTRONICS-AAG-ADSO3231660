package com.venus.vista;

import com.venus.controlador.UsuarioControlador;
import com.venus.dto.UsuarioDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * VISTA - PanelUsuarios
 * Solo visible para ADMIN.
 * Permite registrar nuevos usuarios y cambiar su senha o estado.
 */
public class PanelUsuarios extends JPanel {

    private UsuarioControlador controlador;

    private JTextField     campoUsuario    = new JTextField(15);
    private JTextField     campoNombre     = new JTextField(15);
    private JPasswordField campoContrasena = new JPasswordField(15);
    private JPasswordField campoConfirmar  = new JPasswordField(15);
    private JComboBox<String> comboRol     = new JComboBox<>(new String[]{"VENDEDOR", "ADMIN"});
    private JLabel            lblMensaje   = new JLabel(" ");

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Usuario", "Nombre", "Rol", "Activo"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    public PanelUsuarios(UsuarioControlador controlador) {
        this.controlador = controlador;
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Usuarios del Sistema");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearFormulario(), new JScrollPane(tabla));
        division.setDividerLocation(320);
        add(division, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                idSeleccionado = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
            }
        });
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Registrar / Actualizar Usuario"));

        panel.add(new JLabel("Nombre de usuario:"));  panel.add(campoUsuario);
        panel.add(new JLabel("Nombre real:"));         panel.add(campoNombre);
        panel.add(new JLabel("Contrasena:"));          panel.add(campoContrasena);
        panel.add(new JLabel("Confirmar contrasena:")); panel.add(campoConfirmar);
        panel.add(new JLabel("Rol:"));                 panel.add(comboRol);

        JButton btnRegistrar  = new JButton("Registrar");
        JButton btnCambiarClave = new JButton("Cambiar Clave");
        JButton btnDesactivar = new JButton("Desactivar");
        JButton btnActivar    = new JButton("Activar");
        JButton btnNuevo      = new JButton("Limpiar");

        btnRegistrar.setBackground(new Color(70, 130, 180));  btnRegistrar.setForeground(Color.WHITE);
        btnDesactivar.setBackground(new Color(178, 34, 34));  btnDesactivar.setForeground(Color.WHITE);
        btnActivar.setBackground(new Color(34, 139, 34));     btnActivar.setForeground(Color.WHITE);

        panel.add(btnRegistrar);    panel.add(btnCambiarClave);
        panel.add(btnDesactivar);   panel.add(btnActivar);
        panel.add(btnNuevo);        panel.add(new JLabel(""));

        btnRegistrar.addActionListener(e   -> registrar());
        btnCambiarClave.addActionListener(e -> cambiarClave());
        btnDesactivar.addActionListener(e  -> cambiarEstado(false));
        btnActivar.addActionListener(e     -> cambiarEstado(true));
        btnNuevo.addActionListener(e       -> limpiar());

        return panel;
    }

    private void registrar() {
        try {
            controlador.registrarUsuario(
                    campoUsuario.getText(),
                    new String(campoContrasena.getPassword()),
                    new String(campoConfirmar.getPassword()),
                    (String) comboRol.getSelectedItem(),
                    campoNombre.getText()
            );
            mostrarMensaje("Usuario registrado correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cambiarClave() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un usuario de la tabla.", false); return; }
        try {
            controlador.cambiarContrasena(idSeleccionado,
                    new String(campoContrasena.getPassword()),
                    new String(campoConfirmar.getPassword()));
            mostrarMensaje("Contrasena actualizada correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cambiarEstado(boolean activo) {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un usuario de la tabla.", false); return; }
        try {
            controlador.cambiarEstado(idSeleccionado, activo);
            mostrarMensaje("Estado actualizado.", true);
            cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            List<UsuarioDTO> lista = controlador.listarTodos();
            for (UsuarioDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getUsuario(), dto.getNombre(),
                        dto.getRol(), dto.isActivo() ? "Si" : "No"
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiar() {
        campoUsuario.setText(""); campoNombre.setText("");
        campoContrasena.setText(""); campoConfirmar.setText("");
        comboRol.setSelectedIndex(0);
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
