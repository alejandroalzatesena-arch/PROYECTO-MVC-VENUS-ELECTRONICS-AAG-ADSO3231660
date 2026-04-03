package com.venus.controlador;

import com.venus.dto.ProductoDTO;
import com.venus.modelo.Producto;
import com.venus.modelo.ProductoDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - ProductoControlador
 * Intermediario entre la pantalla de productos y la base de datos.
 * Retorna ProductoDTO a la vista para que no dependa del modelo.
 */
public class ProductoControlador {

    private ProductoDAO dao = new ProductoDAO();

    public void guardar(String nombre, String valorTexto, String stockTexto) throws Exception {
        if (nombre.trim().isEmpty()) throw new Exception("El nombre del producto es obligatorio.");
        double valor;
        int stock;
        try {
            valor = Double.parseDouble(valorTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El valor unitario debe ser un numero valido.");
        }
        try {
            stock = Integer.parseInt(stockTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("El stock debe ser un numero entero.");
        }
        if (valor <= 0) throw new Exception("El valor debe ser mayor a cero.");
        if (stock < 0)  throw new Exception("El stock no puede ser negativo.");
        dao.guardar(new Producto(nombre.trim(), valor, stock));
    }

    public void actualizar(int id, String nombre, String valorTexto, String stockTexto) throws Exception {
        if (nombre.trim().isEmpty()) throw new Exception("El nombre del producto es obligatorio.");
        double valor;
        int stock;
        try {
            valor = Double.parseDouble(valorTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El valor unitario debe ser un numero valido.");
        }
        try {
            stock = Integer.parseInt(stockTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("El stock debe ser un numero entero.");
        }
        Producto p = new Producto(nombre.trim(), valor, stock);
        p.setId(id);
        dao.actualizar(p);
    }

    public void eliminar(int id) throws Exception {
        dao.eliminar(id);
    }

    /**
     * Devuelve todos los productos como lista de ProductoDTO.
     
     */
    public List<ProductoDTO> listarTodos() throws Exception {
        List<Producto> productos = dao.listarTodos();
        List<ProductoDTO> resultado = new ArrayList<>();
        for (Producto p : productos) {
            resultado.add(new ProductoDTO(p.getId(), p.getNombre(),
                    p.getValorUnitario(), p.getStock()));
        }
        return resultado;
    }
}
