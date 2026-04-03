package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - VentaDAO
 * 
 */
public class VentaDAO {

    public void guardar(Venta v) throws Exception {
        String sql = "INSERT INTO ventas (cliente_id, producto_id, producto_nombre, valor_unitario, " +
                     "cantidad, subtotal, descuento_pct, descuento_valor, total_real) " +
                     "VALUES (?,?,?,?,?,?,?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, v.getClienteId());
        // producto_id puede ser 0 (venta manual); lo guardamos como NULL
        if (v.getProductoId() > 0) {
            ps.setInt(2, v.getProductoId());
        } else {
            ps.setNull(2, Types.INTEGER);
        }
        ps.setString(3, v.getProductoNombre());
        ps.setDouble(4, v.getValorUnitario());
        ps.setInt(5, v.getCantidad());
        ps.setDouble(6, v.getSubtotal());
        ps.setDouble(7, v.getDescuentoPct());
        ps.setDouble(8, v.getDescuentoValor());
        ps.setDouble(9, v.getTotalReal());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) v.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public List<Venta> listarTodas() throws Exception {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas ORDER BY fecha DESC";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Venta v = new Venta();
            v.setId(rs.getInt("id"));
            v.setClienteId(rs.getInt("cliente_id"));
            v.setProductoId(rs.getInt("producto_id"));
            v.setProductoNombre(rs.getString("producto_nombre"));
            v.setValorUnitario(rs.getDouble("valor_unitario"));
            v.setCantidad(rs.getInt("cantidad"));
            v.setSubtotal(rs.getDouble("subtotal"));
            v.setDescuentoPct(rs.getDouble("descuento_pct"));
            v.setDescuentoValor(rs.getDouble("descuento_valor"));
            v.setTotalReal(rs.getDouble("total_real"));
            Timestamp ts = rs.getTimestamp("fecha");
            if (ts != null) v.setFecha(ts.toLocalDateTime());
            lista.add(v);
        }

        rs.close(); ps.close(); con.close();
        return lista;
    }

    public double obtenerTotalAcumulado() throws Exception {
        String sql = "SELECT COALESCE(SUM(total_real), 0) FROM ventas";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        double total = 0;
        if (rs.next()) total = rs.getDouble(1);
        rs.close(); ps.close(); con.close();
        return total;
    }
}
