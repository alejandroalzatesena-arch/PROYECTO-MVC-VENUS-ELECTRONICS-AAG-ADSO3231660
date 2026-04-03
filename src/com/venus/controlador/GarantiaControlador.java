package com.venus.controlador;

import com.venus.dto.GarantiaDTO;
import com.venus.modelo.Garantia;
import com.venus.modelo.GarantiaDAO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - GarantiaControlador
 * Retorna GarantiaDTO a la vista.
 */
public class GarantiaControlador {

    private GarantiaDAO dao = new GarantiaDAO();

    public void registrar(String ventaIdTexto, String producto,
                          String mesesTexto, String descripcion) throws Exception {
        if (producto.trim().isEmpty()) throw new Exception("El nombre del producto es obligatorio.");
        int ventaId;
        int meses;
        try {
            ventaId = Integer.parseInt(ventaIdTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("El ID de venta debe ser un numero entero.");
        }
        try {
            meses = Integer.parseInt(mesesTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("Los meses deben ser un numero entero.");
        }
        if (ventaId <= 0) throw new Exception("El ID de venta debe ser mayor a cero.");
        if (meses   <= 0) throw new Exception("Los meses deben ser mayor a cero.");
        LocalDate inicio = LocalDate.now();
        LocalDate fin    = inicio.plusMonths(meses);
        Garantia g = new Garantia();
        g.setVentaId(ventaId);
        g.setProductoNombre(producto.trim());
        g.setFechaInicio(inicio);
        g.setFechaFin(fin);
        g.setMeses(meses);
        g.setDescripcion(descripcion.trim());
        g.setEstado("ACTIVA");
        dao.guardar(g);
    }

    public void cambiarEstado(int id, String estado) throws Exception {
        dao.actualizarEstado(id, estado);
    }

    public void eliminar(int id) throws Exception {
        dao.eliminar(id);
    }

    /**
     * Devuelve todas las garantias como lista de GarantiaDTO.
     */
    public List<GarantiaDTO> listarTodas() throws Exception {
        List<Garantia> garantias = dao.listarTodas();
        List<GarantiaDTO> resultado = new ArrayList<>();
        for (Garantia g : garantias) {
            resultado.add(new GarantiaDTO(
                    g.getId(), g.getVentaId(), g.getProductoNombre(),
                    g.getFechaInicio().toString(), g.getFechaFin().toString(),
                    g.getMeses(), g.getEstado()));
        }
        return resultado;
    }
}
