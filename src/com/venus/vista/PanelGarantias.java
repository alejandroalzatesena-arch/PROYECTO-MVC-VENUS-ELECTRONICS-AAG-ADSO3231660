package com.venus.vista;

import com.venus.controlador.GarantiaControlador;
import com.venus.dto.GarantiaDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * VISTA - PanelGarantias
 * Usa GarantiaDTO para llenar la tabla. No importa Garantia del modelo.
 */
public class PanelGarantias extends JPanel {

    private GarantiaControlador controlador = new GarantiaControlador();

    private JTextField campoVentaId  = new JTextField(15);
    private JTextField campoProducto = new JTextField(15);
    private JTextField campoMeses    = new JTextField(15);
    private JTextArea  areaDesc      = new JTextArea(3, 15);
    private JLabel     lblMensaje    = new JLabel(" ");

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Venta ID", "Producto", "Inicio", "Fin", "Meses", "Estado"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    public PanelGarantias() {
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de Garantias");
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
        panel.setBorder(BorderFactory.createTitledBorder("Registrar Garantia"));

        panel.add(new JLabel("ID de Venta:"));       panel.add(campoVentaId);
        panel.add(new JLabel("Producto:"));          panel.add(campoProducto);
        panel.add(new JLabel("Meses de garantia:")); panel.add(campoMeses);
        panel.add(new JLabel("Descripcion:"));
        areaDesc.setLineWrap(true);
        areaDesc.setWrapStyleWord(true);
        panel.add(new JScrollPane(areaDesc));

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnVencida   = new JButton("Marcar Vencida");
        JButton btnReclamada = new JButton("Marcar Reclamada");
        JButton btnNuevo     = new JButton("Nuevo");

        btnRegistrar.setBackground(new Color(70, 130, 180)); btnRegistrar.setForeground(Color.WHITE);
        btnVencida.setBackground(new Color(210, 105, 30));   btnVencida.setForeground(Color.WHITE);

        panel.add(btnRegistrar); panel.add(btnVencida);
        panel.add(btnReclamada); panel.add(btnNuevo);

        btnRegistrar.addActionListener(e -> registrar());
        btnVencida.addActionListener(e   -> cambiarEstado("VENCIDA"));
        btnReclamada.addActionListener(e -> cambiarEstado("RECLAMADA"));
        btnNuevo.addActionListener(e     -> limpiar());

        return panel;
    }

    private void registrar() {
        try {
            controlador.registrar(campoVentaId.getText(), campoProducto.getText(),
                    campoMeses.getText(), areaDesc.getText());
            mostrarMensaje("Garantia registrada correctamente.", true);
            limpiar(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cambiarEstado(String estado) {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona una garantia de la tabla.", false); return; }
        try {
            controlador.cambiarEstado(idSeleccionado, estado);
            mostrarMensaje("Estado cambiado a: " + estado, true);
            cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            // El controlador retorna GarantiaDTO, no Garantia del modelo
            List<GarantiaDTO> lista = controlador.listarTodas();
            for (GarantiaDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(), dto.getVentaId(), dto.getProductoNombre(),
                        dto.getFechaInicio(), dto.getFechaFin(),
                        dto.getMeses(), dto.getEstado()
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiar() {
        campoVentaId.setText(""); campoProducto.setText("");
        campoMeses.setText(""); areaDesc.setText("");
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
