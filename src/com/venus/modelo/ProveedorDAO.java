package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - ProveedorDAO
 * Maneja las operaciones de la tabla "proveedores".
 */
public class ProveedorDAO {

    public void guardar(Proveedor p) throws Exception {
        String sql = "INSERT INTO proveedores (nombre, contacto, telefono, email, direccion) VALUES (?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, p.getNombre());
        ps.setString(2, p.getContacto());
        ps.setString(3, p.getTelefono());
        ps.setString(4, p.getEmail());
        ps.setString(5, p.getDireccion());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) p.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public List<Proveedor> listarTodos() throws Exception {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedores ORDER BY nombre";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    public void actualizar(Proveedor p) throws Exception {
        String sql = "UPDATE proveedores SET nombre=?, contacto=?, telefono=?, email=?, direccion=? WHERE id=?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNombre());
        ps.setString(2, p.getContacto());
        ps.setString(3, p.getTelefono());
        ps.setString(4, p.getEmail());
        ps.setString(5, p.getDireccion());
        ps.setInt(6, p.getId());
        ps.executeUpdate();

        ps.close(); con.close();
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM proveedores WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Proveedor mapearFila(ResultSet rs) throws SQLException {
        Proveedor p = new Proveedor();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setContacto(rs.getString("contacto"));
        p.setTelefono(rs.getString("telefono"));
        p.setEmail(rs.getString("email"));
        p.setDireccion(rs.getString("direccion"));
        return p;
    }
}
