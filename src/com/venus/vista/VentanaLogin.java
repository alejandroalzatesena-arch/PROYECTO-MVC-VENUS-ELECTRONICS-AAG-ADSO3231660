package com.venus.vista;

import com.venus.controlador.UsuarioControlador;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * VISTA - VentanaLogin
 *
 * 
 *
 * Usuarios de prueba:
 *   admin    / admin123
 *   vendedor / venus2025
 */
public class VentanaLogin extends JFrame {

    private UsuarioControlador controlador;

    private JTextField     campoUsuario   = new JTextField(18);
    private JPasswordField campoContrasena = new JPasswordField(18);
    private JLabel         lblMensaje     = new JLabel(" ");

    public VentanaLogin(UsuarioControlador controlador) {
        this.controlador = controlador;
        construirVentana();
    }

    private void construirVentana() {
        setTitle("VenusElectronics - Iniciar Sesion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 280);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Titulo
        JLabel titulo = new JLabel("VenusElectronics", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(30, 100, 180));
        JLabel subtitulo = new JLabel("Sistema de Gestion", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(Color.GRAY);

        JPanel norte = new JPanel(new GridLayout(2, 1, 0, 4));
        norte.add(titulo);
        norte.add(subtitulo);
        panel.add(norte, BorderLayout.NORTH);

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        formulario.add(new JLabel("Usuario:"));
        formulario.add(campoUsuario);
        formulario.add(new JLabel("Contrasena:"));
        formulario.add(campoContrasena);
        panel.add(formulario, BorderLayout.CENTER);

        // Boton y mensaje
        JPanel sur = new JPanel(new BorderLayout(5, 5));
        JButton btnEntrar = new JButton("Ingresar");
        btnEntrar.setBackground(new Color(30, 100, 180));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 13));

        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 11));

        sur.add(btnEntrar, BorderLayout.NORTH);
        sur.add(lblMensaje, BorderLayout.CENTER);
        panel.add(sur, BorderLayout.SOUTH);

        btnEntrar.addActionListener(e -> intentarLogin());

        // Tambien iniciamos sesion al presionar Enter en cualquier campo
        KeyAdapter enterListener = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) intentarLogin();
            }
        };
        campoUsuario.addKeyListener(enterListener);
        campoContrasena.addKeyListener(enterListener);

        add(panel);
    }

    private void intentarLogin() {
        try {
            String usuario    = campoUsuario.getText();
            String contrasena = new String(campoContrasena.getPassword());

            boolean ok = controlador.iniciarSesion(usuario, contrasena);

            if (ok) {
                // Login exitoso: abrimos la ventana principal y cerramos el login
                VentanaMain ventanaMain = new VentanaMain(controlador);
                ventanaMain.setVisible(true);
                dispose();
            } else {
                lblMensaje.setText("Usuario o contrasena incorrectos.");
                campoContrasena.setText("");
            }
        } catch (Exception ex) {
            lblMensaje.setText(ex.getMessage());
        }
    }

    // Punto de entrada de la aplicacion
    public static void iniciar() {
        SwingUtilities.invokeLater(() -> {
            UsuarioControlador uc = new UsuarioControlador();
            new VentanaLogin(uc).setVisible(true);
        });
    }
}
