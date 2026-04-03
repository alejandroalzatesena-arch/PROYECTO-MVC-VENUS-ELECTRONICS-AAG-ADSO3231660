package com.venus.vista;

import com.venus.controlador.DevolucionControlador;
import com.venus.dto.DevolucionDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * VISTA - PanelDevoluciones
 * Usa DevolucionDTO para llenar la tabla. No importa Devolucion del modelo.
 */
public class PanelDevoluciones extends JPanel {

    private DevolucionControlador controlador = new DevolucionControlador();

    private JTextField campoVentaId  = new JTextField(15);
    private JTextField campoProducto = new JTextField(15);
    private JTextField campoValor    = new JTextField(15);
    private JTextArea  areaMotivo    = new JTextArea(3, 15);
    private JLabel     lblMensaje    = new JLabel(" ");

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Venta ID", "Producto", "Motivo", "Valor Devuelto", "Estado", "Fecha"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public PanelDevoluciones() {
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Devoluciones");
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
                idSeleccionado = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
            }
        });
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Registrar Devolucion"));

        panel.add(new JLabel("ID de Venta:"));       panel.add(campoVentaId);
        panel.add(new JLabel("Producto:"));          panel.add(campoProducto);
        panel.add(new JLabel("Valor a devolver:"));  panel.add(campoValor);
        panel.add(new JLabel("Motivo:"));
        areaMotivo.setLineWrap(true);
        areaMotivo.setWrapStyleWord(true);
        panel.add(new JScrollPane(areaMotivo));

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnAprobar   = new JButton("Aprobar");
        JButton btnRechazar  = new JButton("Rechazar");
        JButton btnNuevo     = new JButton("Nuevo");

        btnRegistrar.setBackground(new Color(70, 130, 180)); btnRegistrar.setForeground(Color.WHITE);
        btnAprobar.setBackground(new Color(34, 139, 34));    btnAprobar.setForeground(Color.WHITE);
        btnRechazar.setBackground(new Color(178, 34, 34));   btnRechazar.setForeground(Color.WHITE);

        panel.add(btnRegistrar); panel.add(btnAprobar);
        panel.add(btnRechazar);  panel.add(btnNuevo);

        btnRegistrar.addActionListener(e -> registrar());
        btnAprobar.addActionListener(e   -> cambiarEstado("APROBADA"));
        btnRechazar.addActionListener(e  -> cambiarEstado("RECHAZADA"));
        btnNuevo.addActionListener(e     -> limpiar());

        return panel;
    }

    private void registrar() {
        try {
            controlador.registrar(campoVentaId.getText(), campoProducto.getText(),
                    areaMotivo.getText(), campoValor.getText());
            mostrarMensaje("Devolucion registrada correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cambiarEstado(String estado) {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona una devolucion de la tabla.", false); return; }
        try {
            controlador.cambiarEstado(idSeleccionado, estado);
            mostrarMensaje("Estado cambiado a: " + estado, true);
            cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            // El controlador retorna DevolucionDTO, no Devolucion del modelo
            // El motivo ya viene recortado desde el controlador
            List<DevolucionDTO> lista = controlador.listarTodas();
            for (DevolucionDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getVentaId(), dto.getProductoNombre(),
                        dto.getMotivo(),
                        MONEDA.format(dto.getValorDevuelto()),
                        dto.getEstado(),
                        dto.getFecha()
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiar() {
        campoVentaId.setText(""); campoProducto.setText("");
        campoValor.setText(""); areaMotivo.setText("");
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
