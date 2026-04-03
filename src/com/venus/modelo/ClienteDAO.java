package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - ClienteDAO
 
 */
public class ClienteDAO {

    public void guardar(Cliente c) throws Exception {
        String sql = "INSERT INTO clientes (cedula, nombre, apellido, edad, telefono, tipo) VALUES (?,?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, c.getCedula());
        ps.setString(2, c.getNombre());
        ps.setString(3, c.getApellido());
        ps.setInt(4, c.getEdad());
        ps.setString(5, c.getTelefono());
        if (c.getTipo() == null || c.getTipo().isEmpty()) {
            ps.setNull(6, Types.CHAR);
        } else {
            ps.setString(6, c.getTipo());
        }
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) c.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public Cliente buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Cliente c = null;
        if (rs.next()) c = mapearFila(rs);

        rs.close(); ps.close(); con.close();
        return c;
    }

    // Busca un cliente por su numero de cedula (para ventas rapidas)
    public Cliente buscarPorCedula(String cedula) throws Exception {
        String sql = "SELECT * FROM clientes WHERE cedula = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, cedula.trim());
        ResultSet rs = ps.executeQuery();

        Cliente c = null;
        if (rs.next()) c = mapearFila(rs);

        rs.close(); ps.close(); con.close();
        return c;
    }

    public List<Cliente> listarTodos() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY apellido, nombre";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    public void actualizar(Cliente c) throws Exception {
        String sql = "UPDATE clientes SET cedula=?, nombre=?, apellido=?, edad=?, telefono=?, tipo=? WHERE id=?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, c.getCedula());
        ps.setString(2, c.getNombre());
        ps.setString(3, c.getApellido());
        ps.setInt(4, c.getEdad());
        ps.setString(5, c.getTelefono());
        if (c.getTipo() == null || c.getTipo().isEmpty()) {
            ps.setNull(6, Types.CHAR);
        } else {
            ps.setString(6, c.getTipo());
        }
        ps.setInt(7, c.getId());
        ps.executeUpdate();
        ps.close(); con.close();
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM clientes WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Cliente mapearFila(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId(rs.getInt("id"));
        c.setCedula(rs.getString("cedula"));
        c.setNombre(rs.getString("nombre"));
        c.setApellido(rs.getString("apellido"));
        c.setEdad(rs.getInt("edad"));
        c.setTelefono(rs.getString("telefono"));
        c.setTipo(rs.getString("tipo"));
        return c;
    }
}
