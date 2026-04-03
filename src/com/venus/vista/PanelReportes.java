package com.venus.vista;

import com.venus.controlador.VentaControlador;
import com.venus.dto.VentaReporteDTO;
import com.venus.util.ExportadorCSV;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * VISTA - PanelReportes
 *
 */
public class PanelReportes extends JPanel {

    private VentaControlador controlador;
    private JLabel lblTotal = new JLabel("Total acumulado: —");

    private String[] columnas = {"#", "Cliente ID", "Producto", "Valor Unit.",
                                  "Cant.", "Subtotal", "Descuento %", "Total", "Fecha"};
    private DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
        @Override public boolean isCellEditable(int f, int c) { return false; }
    };
    private JTable tabla = new JTable(modeloTabla);

    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public PanelReportes(VentaControlador controlador) {
        this.controlador = controlador;
        construirPanel();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Encabezado: titulo + botones
        JPanel norte = new JPanel(new BorderLayout());
        JLabel titulo = new JLabel("Historial de Ventas");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(70, 130, 180));
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.addActionListener(e -> cargarDatos());

        JButton btnExportar = new JButton("Exportar CSV");
        btnExportar.setBackground(new Color(34, 139, 34));
        btnExportar.setForeground(Color.WHITE);
        btnExportar.addActionListener(e -> exportarCSV());

        botones.add(btnActualizar);
        botones.add(btnExportar);

        norte.add(titulo,  BorderLayout.WEST);
        norte.add(botones, BorderLayout.EAST);
        add(norte, BorderLayout.NORTH);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setForeground(new Color(0, 100, 180));
        JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sur.setBorder(BorderFactory.createTitledBorder(""));
        sur.add(lblTotal);
        add(sur, BorderLayout.SOUTH);
    }

    public void cargarDatos() {
        modeloTabla.setRowCount(0);
        try {
            List<VentaReporteDTO> lista = controlador.obtenerHistorial();
            for (VentaReporteDTO dto : lista) {
                modeloTabla.addRow(new Object[]{
                        dto.getNumero(),
                        dto.getClienteId(),
                        dto.getProductoNombre(),
                        MONEDA.format(dto.getValorUnitario()),
                        dto.getCantidad(),
                        MONEDA.format(dto.getSubtotal()),
                        String.format("%.0f%%", dto.getDescuentoPct()),
                        MONEDA.format(dto.getTotalReal()),
                        dto.getFecha()
                });
            }
            double total = controlador.obtenerTotalAcumulado();
            lblTotal.setForeground(new Color(0, 100, 180));
            lblTotal.setText("Total acumulado: " + MONEDA.format(total));
        } catch (Exception ex) {
            lblTotal.setForeground(Color.RED);
            lblTotal.setText("Error al cargar reportes: " + ex.getMessage());
        }
    }

    private void exportarCSV() {
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No hay datos para exportar.\nPresiona Actualizar primero.",
                    "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Le preguntamos al usuario donde guardar el archivo
        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new java.io.File("reporte_ventas.csv"));
        selector.setDialogTitle("Guardar reporte como CSV");

        int resultado = selector.showSaveDialog(this);
        if (resultado != JFileChooser.APPROVE_OPTION) return;

        try {
            // Convertimos los datos de la tabla a Object[][]
            int filas = modeloTabla.getRowCount();
            int cols  = modeloTabla.getColumnCount();
            Object[][] datos = new Object[filas][cols];
            for (int f = 0; f < filas; f++) {
                for (int c = 0; c < cols; c++) {
                    datos[f][c] = modeloTabla.getValueAt(f, c);
                }
            }

            String ruta = selector.getSelectedFile().getAbsolutePath();
            if (!ruta.endsWith(".csv")) ruta += ".csv";

            ExportadorCSV.exportar(columnas, datos, ruta);

            JOptionPane.showMessageDialog(this,
                    "Archivo guardado en:\n" + ruta,
                    "Exportacion exitosa", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al exportar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
