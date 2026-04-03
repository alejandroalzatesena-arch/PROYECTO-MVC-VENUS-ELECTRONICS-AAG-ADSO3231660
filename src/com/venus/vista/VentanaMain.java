package com.venus.vista;

import com.venus.controlador.UsuarioControlador;
import com.venus.controlador.VentaControlador;
import javax.swing.*;
import java.awt.*;

/**
 * VISTA - VentanaMain
 *
 * Ventana principal con pestanas. Recibe el UsuarioControlador para:
 *  - Mostrar quien inicio sesion en la barra inferior.
 *  - Mostrar la pestana de Usuarios solo a los ADMIN.
 *  - Permitir cerrar sesion y volver al login.
 */
public class VentanaMain extends JFrame {

    private UsuarioControlador usuarioControlador;
    private VentaControlador   ventaControlador = new VentaControlador();

    private PanelClientes     panelClientes     = new PanelClientes(ventaControlador);
    private PanelVentas       panelVentas       = new PanelVentas(ventaControlador);
    private PanelProductos    panelProductos    = new PanelProductos();
    private PanelProveedores  panelProveedores  = new PanelProveedores();
    private PanelEmpleados    panelEmpleados    = new PanelEmpleados();
    private PanelGarantias    panelGarantias    = new PanelGarantias();
    private PanelDevoluciones panelDevoluciones = new PanelDevoluciones();
    private PanelReportes     panelReportes     = new PanelReportes(ventaControlador);

    public VentanaMain(UsuarioControlador usuarioControlador) {
        this.usuarioControlador = usuarioControlador;
        configurarVentana();
        construirUI();
    }

    private void configurarVentana() {
        String rol    = usuarioControlador.getRolActual();
        String nombre = usuarioControlador.getNombreUsuarioActual();
        setTitle("VenusElectronics  |  " + nombre + "  [" + rol + "]");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
    }

    private void construirUI() {
        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab("Clientes",     panelClientes);
        pestanas.addTab("Ventas",       panelVentas);
        pestanas.addTab("Productos",    panelProductos);
        pestanas.addTab("Proveedores",  panelProveedores);
        pestanas.addTab("Empleados",    panelEmpleados);
        pestanas.addTab("Garantias",    panelGarantias);
        pestanas.addTab("Devoluciones", panelDevoluciones);
        pestanas.addTab("Reportes",     panelReportes);

        // Usuarios solo visible para ADMIN
        if (usuarioControlador.esAdmin()) {
            pestanas.addTab("Usuarios", new PanelUsuarios(usuarioControlador));
        }

        // Al cambiar de pestana recargamos los datos que lo necesitan
        pestanas.addChangeListener(e -> {
            Component sel = pestanas.getSelectedComponent();
            if (sel instanceof PanelReportes)  panelReportes.cargarDatos();
            if (sel instanceof PanelVentas)    panelVentas.actualizarComboProductos();
            if (sel instanceof PanelClientes)  panelClientes.cargarTabla();
        });

        // Barra inferior: usuario en sesion + boton cerrar sesion
        JPanel barraEstado = new JPanel(new BorderLayout());
        barraEstado.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        JLabel lblUsuario = new JLabel("Sesion: "
                + usuarioControlador.getNombreUsuarioActual()
                + "  (" + usuarioControlador.getRolActual() + ")");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 11));
        lblUsuario.setForeground(Color.GRAY);

        JButton btnCerrar = new JButton("Cerrar Sesion");
        btnCerrar.setFont(new Font("Arial", Font.PLAIN, 11));
        btnCerrar.addActionListener(e -> {
            usuarioControlador.cerrarSesion();
            dispose();
            VentanaLogin.iniciar();
        });

        barraEstado.add(lblUsuario, BorderLayout.WEST);
        barraEstado.add(btnCerrar,  BorderLayout.EAST);

        add(pestanas,    BorderLayout.CENTER);
        add(barraEstado, BorderLayout.SOUTH);
    }
}
