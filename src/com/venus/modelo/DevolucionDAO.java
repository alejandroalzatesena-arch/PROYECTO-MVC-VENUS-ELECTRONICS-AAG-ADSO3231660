package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - DevolucionDAO
 * Maneja las operaciones de la tabla "devoluciones".
 */
public class DevolucionDAO {

    public void guardar(Devolucion d) throws Exception {
        String sql = "INSERT INTO devoluciones (venta_id, producto_nombre, motivo, valor_devuelto, estado) VALUES (?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, d.getVentaId());
        ps.setString(2, d.getProductoNombre());
        ps.setString(3, d.getMotivo());
        ps.setDouble(4, d.getValorDevuelto());
        ps.setString(5, d.getEstado() == null ? "PENDIENTE" : d.getEstado());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) d.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public List<Devolucion> listarTodas() throws Exception {
        List<Devolucion> lista = new ArrayList<>();
        String sql = "SELECT * FROM devoluciones ORDER BY fecha DESC";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    // Cambia el estado de la devolucion (APROBADA o RECHAZADA)
    public void actualizarEstado(int id, String estado) throws Exception {
        String sql = "UPDATE devoluciones SET estado = ? WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, estado);
        ps.setInt(2, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Devolucion mapearFila(ResultSet rs) throws SQLException {
        Devolucion d = new Devolucion();
        d.setId(rs.getInt("id"));
        d.setVentaId(rs.getInt("venta_id"));
        d.setProductoNombre(rs.getString("producto_nombre"));
        d.setMotivo(rs.getString("motivo"));
        d.setValorDevuelto(rs.getDouble("valor_devuelto"));
        d.setEstado(rs.getString("estado"));
        Timestamp ts = rs.getTimestamp("fecha");
        if (ts != null) d.setFecha(ts.toLocalDateTime());
        return d;
    }
}
