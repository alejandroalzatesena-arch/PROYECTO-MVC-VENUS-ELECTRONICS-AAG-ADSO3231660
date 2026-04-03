package com.venus.controlador;

import com.venus.dto.DevolucionDTO;
import com.venus.modelo.Devolucion;
import com.venus.modelo.DevolucionDAO;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - DevolucionControlador
 * Retorna DevolucionDTO a la vista.
 */
public class DevolucionControlador {

    private DevolucionDAO dao = new DevolucionDAO();
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void registrar(String ventaIdTexto, String producto,
                          String motivo, String valorTexto) throws Exception {
        if (producto.trim().isEmpty()) throw new Exception("El nombre del producto es obligatorio.");
        if (motivo.trim().isEmpty())   throw new Exception("El motivo es obligatorio.");
        int ventaId;
        double valor;
        try {
            ventaId = Integer.parseInt(ventaIdTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("El ID de venta debe ser un numero entero.");
        }
        try {
            valor = Double.parseDouble(valorTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El valor a devolver debe ser un numero valido.");
        }
        if (ventaId <= 0) throw new Exception("El ID de venta debe ser mayor a cero.");
        if (valor   <= 0) throw new Exception("El valor a devolver debe ser mayor a cero.");
        Devolucion d = new Devolucion();
        d.setVentaId(ventaId);
        d.setProductoNombre(producto.trim());
        d.setMotivo(motivo.trim());
        d.setValorDevuelto(valor);
        d.setEstado("PENDIENTE");
        dao.guardar(d);
    }

    public void cambiarEstado(int id, String estado) throws Exception {
        dao.actualizarEstado(id, estado);
    }

    /**
     * Devuelve todas las devoluciones como lista de DevolucionDTO.
     */
    public List<DevolucionDTO> listarTodas() throws Exception {
        List<Devolucion> devoluciones = dao.listarTodas();
        List<DevolucionDTO> resultado = new ArrayList<>();
        for (Devolucion d : devoluciones) {
            // Se recorta el motivo si es muy largo para la tabla
            String motivo = d.getMotivo();
            if (motivo != null && motivo.length() > 30) {
                motivo = motivo.substring(0, 30) + "...";
            }
            String fecha = (d.getFecha() != null) ? d.getFecha().format(FORMATO_FECHA) : "—";
            resultado.add(new DevolucionDTO(
                    d.getId(), d.getVentaId(), d.getProductoNombre(),
                    motivo, d.getValorDevuelto(), d.getEstado(), fecha));
        }
        return resultado;
    }
}
