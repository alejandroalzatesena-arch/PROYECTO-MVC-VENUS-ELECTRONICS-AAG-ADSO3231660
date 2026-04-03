package com.venus.vista;

import com.venus.controlador.ProductoControlador;
import com.venus.dto.ProductoDTO;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * VISTA - PanelProductos
  
 */
public class PanelProductos extends JPanel {

    private ProductoControlador controlador = new ProductoControlador();

    private JTextField campoNombre = new JTextField(15);
    private JTextField campoValor  = new JTextField(15);
    private JTextField campoStock  = new JTextField(15);
    private JLabel     lblMensaje  = new JLabel(" ");

    // Umbral de stock bajo: si el stock es menor o igual a este numero, se resalta en amarillo
    private static final int STOCK_BAJO = 3;

    private int idSeleccionado = -1;

    private String[] columnas = {"ID", "Nombre", "Valor Unitario", "Stock"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public PanelProductos() {
        construirPanel();
        cargarTabla();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Titulo con leyenda de color
        JPanel norte = new JPanel(new BorderLayout());
        JLabel titulo = new JLabel("Gestion de Productos");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        JLabel leyenda = new JLabel("  * Amarillo = stock bajo (<= " + STOCK_BAJO + " unidades)");
        leyenda.setFont(new Font("Arial", Font.ITALIC, 11));
        leyenda.setForeground(new Color(150, 100, 0));
        norte.add(titulo, BorderLayout.WEST);
        norte.add(leyenda, BorderLayout.EAST);
        add(norte, BorderLayout.NORTH);

        JSplitPane division = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearFormulario(), crearTablaPanel());
        division.setDividerLocation(280);
        add(division, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));

        panel.add(new JLabel("Nombre:"));        panel.add(campoNombre);
        panel.add(new JLabel("Valor unitario:")); panel.add(campoValor);
        panel.add(new JLabel("Stock:"));          panel.add(campoStock);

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
        btnNuevo.addActionListener(e      -> limpiarFormulario());

        return panel;
    }

    private JPanel crearTablaPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 6));

        // Boton Recargar para ver stock actualizado despues de ventas
        JButton btnRecargar = new JButton("Recargar inventario");
        btnRecargar.setFont(new Font("Arial", Font.PLAIN, 11));
        btnRecargar.setBackground(new Color(70, 130, 180));
        btnRecargar.setForeground(Color.WHITE);
        btnRecargar.addActionListener(e -> cargarTabla());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 2));
        topPanel.add(btnRecargar);
        panel.add(topPanel, BorderLayout.NORTH);

        // Renderer personalizado: resalta en amarillo las filas con stock bajo
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value,
                        isSelected, hasFocus, row, col);
                if (!isSelected) {
                    // Columna 3 es "Stock"
                    Object stockVal = modeloTabla.getValueAt(row, 3);
                    try {
                        int stock = Integer.parseInt(stockVal.toString());
                        if (stock <= STOCK_BAJO) {
                            c.setBackground(new Color(255, 255, 180)); // Amarillo suave
                            c.setForeground(new Color(120, 80, 0));
                        } else {
                            c.setBackground(Color.WHITE);
                            c.setForeground(Color.BLACK);
                        }
                    } catch (NumberFormatException ignored) {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                return c;
            }
        });

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                int fila = tabla.getSelectedRow();
                idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
                campoNombre.setText((String) modeloTabla.getValueAt(fila, 1));
                String valorStr = modeloTabla.getValueAt(fila, 2).toString()
                        .replaceAll("[^0-9,.]", "").replace(",", ".");
                campoValor.setText(valorStr);
                campoStock.setText(modeloTabla.getValueAt(fila, 3).toString());
            }
        });

        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private void guardar() {
        try {
            controlador.guardar(campoNombre.getText(), campoValor.getText(), campoStock.getText());
            mostrarMensaje("Producto guardado correctamente.", true);
            limpiarFormulario(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void actualizar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un producto de la tabla.", false); return; }
        try {
            controlador.actualizar(idSeleccionado, campoNombre.getText(),
                    campoValor.getText(), campoStock.getText());
            mostrarMensaje("Producto actualizado.", true);
            limpiarFormulario(); cargarTabla();
        } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
    }

    private void eliminar() {
        if (idSeleccionado < 0) { mostrarMensaje("Selecciona un producto de la tabla.", false); return; }
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar este producto?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            try {
                controlador.eliminar(idSeleccionado);
                mostrarMensaje("Producto eliminado.", true);
                limpiarFormulario(); cargarTabla();
            } catch (Exception ex) { mostrarMensaje("Error: " + ex.getMessage(), false); }
        }
    }

    public void cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            List<ProductoDTO> lista = controlador.listarTodos();
            for (ProductoDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getId(),
                        dto.getNombre(),
                        MONEDA.format(dto.getValorUnitario()),
                        dto.getStock()
                });
            }
        } catch (Exception ex) { mostrarMensaje("Error al cargar: " + ex.getMessage(), false); }
    }

    private void limpiarFormulario() {
        campoNombre.setText(""); campoValor.setText(""); campoStock.setText("");
        idSeleccionado = -1; lblMensaje.setText(" "); tabla.clearSelection();
    }

    private void mostrarMensaje(String texto, boolean esExito) {
        lblMensaje.setText(texto);
        lblMensaje.setForeground(esExito ? new Color(0, 128, 0) : Color.RED);
    }
}
