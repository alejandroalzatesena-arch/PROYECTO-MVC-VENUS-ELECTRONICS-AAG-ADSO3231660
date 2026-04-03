package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - GarantiaDAO
 * Maneja las operaciones de la tabla "garantias".
 */
public class GarantiaDAO {

    public void guardar(Garantia g) throws Exception {
        String sql = "INSERT INTO garantias (venta_id, producto_nombre, fecha_inicio, fecha_fin, meses, descripcion, estado) " +
                     "VALUES (?,?,?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, g.getVentaId());
        ps.setString(2, g.getProductoNombre());
        ps.setDate(3, Date.valueOf(g.getFechaInicio()));
        ps.setDate(4, Date.valueOf(g.getFechaFin()));
        ps.setInt(5, g.getMeses());
        ps.setString(6, g.getDescripcion());
        ps.setString(7, g.getEstado() == null ? "ACTIVA" : g.getEstado());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) g.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public List<Garantia> listarTodas() throws Exception {
        List<Garantia> lista = new ArrayList<>();
        String sql = "SELECT * FROM garantias ORDER BY fecha_inicio DESC";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    // Solo actualiza el estado (ACTIVA, VENCIDA, RECLAMADA)
    public void actualizarEstado(int id, String estado) throws Exception {
        String sql = "UPDATE garantias SET estado = ? WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, estado);
        ps.setInt(2, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM garantias WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Garantia mapearFila(ResultSet rs) throws SQLException {
        Garantia g = new Garantia();
        g.setId(rs.getInt("id"));
        g.setVentaId(rs.getInt("venta_id"));
        g.setProductoNombre(rs.getString("producto_nombre"));
        g.setFechaInicio(rs.getDate("fecha_inicio").toLocalDate());
        g.setFechaFin(rs.getDate("fecha_fin").toLocalDate());
        g.setMeses(rs.getInt("meses"));
        g.setDescripcion(rs.getString("descripcion"));
        g.setEstado(rs.getString("estado"));
        return g;
    }
}
