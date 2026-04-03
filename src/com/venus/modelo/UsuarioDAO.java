package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - UsuarioDAO
 * Maneja las operaciones de la tabla "usuarios".
 */
public class UsuarioDAO {

    // Guarda un usuario nuevo
    public void guardar(Usuario u) throws Exception {
        String sql = "INSERT INTO usuarios (usuario, clave_hash, rol, nombre) VALUES (?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, u.getUsuario());
        ps.setString(2, u.getClaveHash());
        ps.setString(3, u.getRol());
        ps.setString(4, u.getNombre());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) u.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    // Busca un usuario por nombre de usuario y clave hash (para login)
    public Usuario buscarPorCredenciales(String usuario, String claveHash) throws Exception {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND clave_hash = ? AND activo = 1";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, usuario);
        ps.setString(2, claveHash);
        ResultSet rs = ps.executeQuery();

        Usuario u = null;
        if (rs.next()) u = mapearFila(rs);

        rs.close(); ps.close(); con.close();
        return u;
    }

    // Verifica si ya existe un usuario con ese nombre
    public boolean existeUsuario(String nombreUsuario) throws Exception {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE usuario = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nombreUsuario);
        ResultSet rs = ps.executeQuery();

        boolean existe = false;
        if (rs.next()) existe = rs.getInt(1) > 0;

        rs.close(); ps.close(); con.close();
        return existe;
    }

    // Trae todos los usuarios
    public List<Usuario> listarTodos() throws Exception {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY nombre";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    // Cambia la contrase de un usuario
    public void cambiarClave(int id, String nuevaClaveHash) throws Exception {
        String sql = "UPDATE usuarios SET clave_hash = ? WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nuevaClaveHash);
        ps.setInt(2, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    // Activa o desactiva un usuario
    public void cambiarEstado(int id, boolean activo) throws Exception {
        String sql = "UPDATE usuarios SET activo = ? WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, activo ? 1 : 0);
        ps.setInt(2, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Usuario mapearFila(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setUsuario(rs.getString("usuario"));
        u.setClaveHash(rs.getString("clave_hash"));
        u.setRol(rs.getString("rol"));
        u.setNombre(rs.getString("nombre"));
        u.setActivo(rs.getInt("activo") == 1);
        return u;
    }
}
