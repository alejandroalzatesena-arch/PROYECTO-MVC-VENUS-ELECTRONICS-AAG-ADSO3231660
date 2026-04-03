package com.venus.modelo;

import com.venus.db.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MODELO - ProductoDAO
 
 */
public class ProductoDAO {

    public void guardar(Producto p) throws Exception {
        String sql = "INSERT INTO productos (nombre, valor_unit, stock) VALUES (?,?,?)";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getValorUnitario());
        ps.setInt(3, p.getStock());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) p.setId(rs.getInt(1));

        rs.close(); ps.close(); con.close();
    }

    public Producto buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM productos WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Producto p = null;
        if (rs.next()) p = mapearFila(rs);

        rs.close(); ps.close(); con.close();
        return p;
    }

    public List<Producto> listarTodos() throws Exception {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos ORDER BY nombre";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) lista.add(mapearFila(rs));

        rs.close(); ps.close(); con.close();
        return lista;
    }

    public void actualizar(Producto p) throws Exception {
        String sql = "UPDATE productos SET nombre=?, valor_unit=?, stock=? WHERE id=?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getValorUnitario());
        ps.setInt(3, p.getStock());
        ps.setInt(4, p.getId());
        ps.executeUpdate();

        ps.close(); con.close();
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM productos WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    /**
     * Descuenta la cantidad vendida del stock del producto.
     * Se llama automaticamente cuando se registra una venta.
     * Lanza excepcion si no hay stock suficiente.
     */
    public void descontarStock(int productoId, int cantidad) throws Exception {
        // Primero verificamos que haya suficiente stock
        Producto p = buscarPorId(productoId);
        if (p == null) {
            throw new Exception("El producto no existe en el catalogo.");
        }
        if (p.getStock() < cantidad) {
            throw new Exception("Stock insuficiente. Disponible: " + p.getStock()
                    + " unidades. Solicitado: " + cantidad + ".");
        }

        // Se descuenta el stock directamente en la BD
        String sql = "UPDATE productos SET stock = stock - ? WHERE id = ?";
        Connection con = Conexion.obtener();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, cantidad);
        ps.setInt(2, productoId);
        ps.executeUpdate();
        ps.close(); con.close();
    }

    private Producto mapearFila(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setValorUnitario(rs.getDouble("valor_unit"));
        p.setStock(rs.getInt("stock"));
        return p;
    }
}
