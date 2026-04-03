package com.venus.controlador;

import com.venus.dto.UsuarioDTO;
import com.venus.modelo.Usuario;
import com.venus.modelo.UsuarioDAO;
import com.venus.util.Encriptador;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - UsuarioControlador
 *
 * Maneja el registro, login y gestion de usuarios del sistema.
 * Usa SHA-256 para nunca guardar contrasenas en texto plano.
 */
public class UsuarioControlador {

    private UsuarioDAO dao = new UsuarioDAO();

    // Guarda en memoria el usuario que inicio sesion
    private Usuario usuarioActual = null;

    /**
     * Verifica las credenciales y devuelve true si el login es exitoso.
     * Guarda el usuario en sesion si las credenciales son correctas.
     */
    public boolean iniciarSesion(String nombreUsuario, String contrasena) throws Exception {
        if (nombreUsuario.trim().isEmpty() || contrasena.isEmpty()) {
            throw new Exception("Ingresa el usuario y la contrasena.");
        }
        String hash = Encriptador.hashSHA256(contrasena);
        Usuario u = dao.buscarPorCredenciales(nombreUsuario.trim(), hash);
        if (u == null) return false;
        usuarioActual = u;
        return true;
    }

    /**
     * Registra un usuario nuevo en el sistema.
     * Solo los administradores pueden registrar usuarios.
     */
    public void registrarUsuario(String nombreUsuario, String contrasena,
                                  String confirmar, String rol, String nombre) throws Exception {

        if (nombreUsuario.trim().isEmpty()) throw new Exception("El nombre de usuario es obligatorio.");
        if (nombre.trim().isEmpty())        throw new Exception("El nombre real es obligatorio.");
        if (contrasena.length() < 6)        throw new Exception("La contrasena debe tener al menos 6 caracteres.");
        if (!contrasena.equals(confirmar))  throw new Exception("Las contrasenas no coinciden.");

        if (dao.existeUsuario(nombreUsuario.trim())) {
            throw new Exception("Ya existe un usuario con ese nombre.");
        }

        String hash = Encriptador.hashSHA256(contrasena);
        dao.guardar(new Usuario(nombreUsuario.trim(), hash, rol, nombre.trim()));
    }

    /**
     * Cambia la contrasea de un usuario.
     */
    public void cambiarContrasena(int id, String nueva, String confirmar) throws Exception {
        if (nueva.length() < 6)        throw new Exception("La nueva contrasena debe tener al menos 6 caracteres.");
        if (!nueva.equals(confirmar))  throw new Exception("Las contrasenas no coinciden.");
        dao.cambiarClave(id, Encriptador.hashSHA256(nueva));
    }

    /**
     * Activa o desactiva un usuario.
     */
    public void cambiarEstado(int id, boolean activo) throws Exception {
        dao.cambiarEstado(id, activo);
    }

    /**
     * Devuelve todos los usuarios como lista de UsuarioDTO (sin claves).
     */
    public List<UsuarioDTO> listarTodos() throws Exception {
        List<Usuario> usuarios = dao.listarTodos();
        List<UsuarioDTO> resultado = new ArrayList<>();
        for (Usuario u : usuarios) {
            resultado.add(new UsuarioDTO(u.getId(), u.getUsuario(),
                    u.getRol(), u.getNombre(), u.isActivo()));
        }
        return resultado;
    }

    // Cierra la sesion del usuario actual
    public void cerrarSesion() { usuarioActual = null; }

    // Devuelve el nombre del usuario en sesion
    public String getNombreUsuarioActual() {
        return usuarioActual != null ? usuarioActual.getNombre() : "";
    }

    // Devuelve el rol del usuario en sesion
    public String getRolActual() {
        return usuarioActual != null ? usuarioActual.getRol() : "";
    }

    // Verifica si el usuario actual es administrador
    public boolean esAdmin() {
        return usuarioActual != null && usuarioActual.esAdmin();
    }

    public Usuario getUsuarioActual() { return usuarioActual; }
}
