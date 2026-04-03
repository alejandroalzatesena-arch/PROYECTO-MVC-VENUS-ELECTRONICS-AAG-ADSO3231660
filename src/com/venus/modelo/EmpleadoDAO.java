package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - EmpleadoDAO
 * Maneja las operaciones de la tabla "empleados".
 */
public class EmpleadoDAO {

    public void guardar(Empleado e) throws Exception {
        String sql = "INSERT INTO empleados (nombre, apellido, cargo, telefono, email, salario) VALUES (?,?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, e.getNombre());
        ps.setString(2, e.getApellido());
        ps.setString(3, e.getCargo());
        ps.setString(4, e.getTelefono());
        ps.setString(5, e.getEmail());
        ps.setDouble(6, e.getSalario());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) e.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public List<Empleado> listarTodos() throws Exception {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleados ORDER BY apellido, nombre";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    public void actualizar(Empleado e) throws Exception {
        String sql = "UPDATE empleados SET nombre=?, apellido=?, cargo=?, telefono=?, email=?, salario=? WHERE id=?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, e.getNombre());
        ps.setString(2, e.getApellido());
        ps.setString(3, e.getCargo());
        ps.setString(4, e.getTelefono());
        ps.setString(5, e.getEmail());
        ps.setDouble(6, e.getSalario());
        ps.setInt(7, e.getId());
        ps.executeUpdate();

        ps.close(); con.close();
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM empleados WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Empleado mapearFila(ResultSet rs) throws SQLException {
        Empleado e = new Empleado();
        e.setId(rs.getInt("id"));
        e.setNombre(rs.getString("nombre"));
        e.setApellido(rs.getString("apellido"));
        e.setCargo(rs.getString("cargo"));
        e.setTelefono(rs.getString("telefono"));
        e.setEmail(rs.getString("email"));
        e.setSalario(rs.getDouble("salario"));
        return e;
    }
}
