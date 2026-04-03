package com.venus.vista;

import com.venus.controlador.VentaControlador;
import com.venus.dto.ClienteDTO;
import com.venus.dto.VentaResultadoDTO;
import com.venus.modelo.Producto;
import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * VISTA - PanelVentas
 
 */
public class PanelVentas extends JPanel {

    private VentaControlador controlador;

    // Busqueda de cliente
    private JTextField campoCedula     = new JTextField(14);
    private JLabel     lblClienteInfo  = new JLabel("Sin cliente cargado");

    // Datos de la venta
    private JComboBox<String> comboProducto = new JComboBox<>();
    private JTextField campoValor     = new JTextField(15);
    private JTextField campoCantidad  = new JTextField(15);

    // Resultados
    private JLabel lblCliente   = new JLabel("—");
    private JLabel lblTipo      = new JLabel("—");
    private JLabel lblSubtotal  = new JLabel("—");
    private JLabel lblDescuento = new JLabel("—");
    private JLabel lblTotal     = new JLabel("—");
    private JLabel lblMensaje   = new JLabel(" ");

    // Lista de productos del catalogo (para saber el ID al vender)
    private List<Producto> listaProductos;
    private int productoIdSeleccionado = 0; // 0 = escrito manualmente

    private static final NumberFormat MONEDA =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public PanelVentas(VentaControlador controlador) {
        this.controlador = controlador;
        construirPanel();
        actualizarComboProductos();
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Modulo de Ventas");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 16, 0));
        centro.add(crearFormulario());
        centro.add(crearResumen());
        add(centro, BorderLayout.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblMensaje, BorderLayout.SOUTH);
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));

        // Buscador de cliente por cedula
        JPanel buscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        buscar.setBorder(BorderFactory.createTitledBorder("Cliente"));
        JButton btnBuscar = new JButton("Buscar por Cedula");
        btnBuscar.setBackground(new Color(34, 139, 34));
        btnBuscar.setForeground(Color.WHITE);
        lblClienteInfo.setFont(new Font("Arial", Font.BOLD, 11));
        lblClienteInfo.setForeground(new Color(70, 130, 180));
        buscar.add(new JLabel("Cedula:"));
        buscar.add(campoCedula);
        buscar.add(btnBuscar);
        buscar.add(lblClienteInfo);
        btnBuscar.addActionListener(e -> buscarCliente());

        // Formulario de la venta
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));

        form.add(new JLabel("Producto del catalogo:"));
        form.add(comboProducto);
        form.add(new JLabel("Valor unitario ($):"));
        form.add(campoValor);
        form.add(new JLabel("Cantidad:"));
        form.add(campoCantidad);

        JButton btnVender  = new JButton("Registrar Venta");
        JButton btnLimpiar = new JButton("Limpiar");
        btnVender.setBackground(new Color(34, 100, 34));
        btnVender.setForeground(Color.WHITE);
        btnVender.setFont(new Font("Arial", Font.BOLD, 13));

        form.add(btnVender);
        form.add(btnLimpiar);

        btnVender.addActionListener(e  -> realizarVenta());
        btnLimpiar.addActionListener(e -> limpiar());

        // Cuando cambia el combo, autocompletamos el precio
        comboProducto.addActionListener(e -> autocompletarPrecio());

        panel.add(buscar, BorderLayout.NORTH);
        panel.add(form,   BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearResumen() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen de la Venta"));

        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setForeground(new Color(0, 100, 200));

        panel.add(new JLabel("Cliente:"));       panel.add(lblCliente);
        panel.add(new JLabel("Tipo:"));          panel.add(lblTipo);
        panel.add(new JLabel("Subtotal:"));      panel.add(lblSubtotal);
        panel.add(new JLabel("Descuento:"));     panel.add(lblDescuento);
        panel.add(new JLabel("Total a pagar:")); panel.add(lblTotal);

        return panel;
    }

    // Carga los productos del catalogo en el combo
    public void actualizarComboProductos() {
        try {
            listaProductos = controlador.listarProductos();
            comboProducto.removeAllItems();
            comboProducto.addItem("-- Escribir manualmente --");
            for (Producto p : listaProductos) {
                comboProducto.addItem(p.getNombre() + "  [Stock: " + p.getStock() + "]");
            }
        } catch (Exception ex) {
            lblMensaje.setForeground(Color.RED);
            lblMensaje.setText("Error al cargar productos: " + ex.getMessage());
        }
    }

    // Cuando el usuario elige un producto del combo, autocompleta el precio
    private void autocompletarPrecio() {
        int idx = comboProducto.getSelectedIndex();
        if (idx <= 0 || listaProductos == null) {
            productoIdSeleccionado = 0;
            campoValor.setText("");
            campoValor.setEditable(true);
            return;
        }
        Producto p = listaProductos.get(idx - 1); // -1 por el item "Escribir manualmente"
        productoIdSeleccionado = p.getId();
        campoValor.setText(String.valueOf(p.getValorUnitario()));
        campoValor.setEditable(false); // El precio viene del catalogo, no se puede cambiar
    }

    private void buscarCliente() {
        try {
            ClienteDTO dto = controlador.buscarClientePorCedula(campoCedula.getText());
            if (dto == null) {
                lblClienteInfo.setForeground(Color.RED);
                lblClienteInfo.setText("No encontrado. Registralo en Clientes.");
            } else {
                lblClienteInfo.setForeground(new Color(0, 128, 0));
                lblClienteInfo.setText(dto.getNombreCompleto() + " | " + dto.getTipo());
                lblCliente.setText(dto.getNombreCompleto());
                lblTipo.setText(dto.getTipo());
            }
        } catch (Exception ex) {
            lblClienteInfo.setForeground(Color.RED);
            lblClienteInfo.setText(ex.getMessage());
        }
    }

    private void realizarVenta() {
        lblMensaje.setText(" ");
        try {
            // Determinamos el nombre del producto segun si fue del combo o manual
            String nombreProducto;
            if (productoIdSeleccionado > 0 && listaProductos != null) {
                nombreProducto = listaProductos.stream()
                        .filter(p -> p.getId() == productoIdSeleccionado)
                        .findFirst()
                        .map(Producto::getNombre)
                        .orElse("");
            } else {
                nombreProducto = (String) comboProducto.getSelectedItem();
                if (nombreProducto != null && nombreProducto.startsWith("--")) {
                    nombreProducto = JOptionPane.showInputDialog(this,
                            "Escribe el nombre del producto:", "Producto manual",
                            JOptionPane.PLAIN_MESSAGE);
                    if (nombreProducto == null || nombreProducto.trim().isEmpty()) return;
                }
            }

            VentaResultadoDTO dto = controlador.realizarCompra(
                    productoIdSeleccionado,
                    nombreProducto,
                    campoValor.getText(),
                    campoCantidad.getText()
            );

            lblCliente.setText(dto.getNombreCliente());
            lblTipo.setText(dto.getTipoCliente());
            lblSubtotal.setText(MONEDA.format(dto.getSubtotal()));
            if (dto.getDescuentoPct() == 0) {
                lblDescuento.setText("Sin descuento");
            } else {
                lblDescuento.setText(String.format("%.0f%% = %s",
                        dto.getDescuentoPct(), MONEDA.format(dto.getDescuentoValor())));
            }
            lblTotal.setText(MONEDA.format(dto.getTotalReal()));
            lblMensaje.setForeground(new Color(0, 128, 0));
            lblMensaje.setText("Venta registrada. Stock actualizado automaticamente.");

            // Recargamos el combo para mostrar el stock actualizado
            actualizarComboProductos();

        } catch (Exception ex) {
            lblMensaje.setForeground(Color.RED);
            lblMensaje.setText("Error: " + ex.getMessage());
        }
    }

    public void limpiar() {
        campoCedula.setText("");
        comboProducto.setSelectedIndex(0);
        campoValor.setText("");
        campoValor.setEditable(true);
        campoCantidad.setText("");
        productoIdSeleccionado = 0;
        lblCliente.setText("—"); lblTipo.setText("—"); lblSubtotal.setText("—");
        lblDescuento.setText("—"); lblTotal.setText("—"); lblMensaje.setText(" ");
        lblClienteInfo.setText("Sin cliente cargado");
        lblClienteInfo.setForeground(new Color(70, 130, 180));
        controlador.limpiarClienteActual();
    }
}
