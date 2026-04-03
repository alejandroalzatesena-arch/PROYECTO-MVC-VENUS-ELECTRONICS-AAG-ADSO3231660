package com.venus.controlador;

import com.venus.dto.ClienteDTO;
import com.venus.dto.VentaReporteDTO;
import com.venus.dto.VentaResultadoDTO;
import com.venus.modelo.Cliente;
import com.venus.modelo.ClienteDAO;
import com.venus.modelo.Producto;
import com.venus.modelo.ProductoDAO;
import com.venus.modelo.Venta;
import com.venus.modelo.VentaDAO;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - VentaControlador
 *
 * Gestiona clientes y ventas.
 
 */
public class VentaControlador {

    private ClienteDAO  clienteDAO  = new ClienteDAO();
    private VentaDAO    ventaDAO    = new VentaDAO();
    private ProductoDAO productoDAO = new ProductoDAO();

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Cliente cargado en la sesion actual
    private Cliente clienteActual = null;

    /**
     * Registra un cliente nuevo y lo deja listo para vender.
     * Retorna un ClienteDTO con los datos del cliente guardado.
     */
    public ClienteDTO registrarCliente(String cedula, String nombre, String apellido,
                                        String edadTexto, String telefono,
                                        String tipo) throws Exception {

        if (cedula.trim().isEmpty())    throw new Exception("La cedula es obligatoria.");
        if (nombre.trim().isEmpty())    throw new Exception("El nombre es obligatorio.");
        if (apellido.trim().isEmpty())  throw new Exception("El apellido es obligatorio.");
        if (edadTexto.trim().isEmpty()) throw new Exception("La edad es obligatoria.");
        if (telefono.trim().isEmpty())  throw new Exception("El telefono es obligatorio.");

        int edad;
        try {
            edad = Integer.parseInt(edadTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("La edad debe ser un numero entero.");
        }
        if (edad < 1 || edad > 120) throw new Exception("La edad debe estar entre 1 y 120.");

        String tipoFinal = tipo.equals("Ninguno") ? null : tipo;
        Cliente c = new Cliente(cedula.trim(), nombre.trim(), apellido.trim(),
                                edad, telefono.trim(), tipoFinal);
        clienteDAO.guardar(c);
        clienteActual = c;

        String tipoLabel = (tipoFinal == null) ? "Sin tipo" : "Tipo " + tipoFinal;
        return new ClienteDTO(c.getId(), c.getCedula(), c.getNombreCompleto(),
                              edad, telefono.trim(), tipoLabel);
    }

    /**
     * Busca un cliente por cedula y lo carga en sesion.
     * Retorna null si no existe, con la vista se decide que hacer.
     */
    public ClienteDTO buscarClientePorCedula(String cedula) throws Exception {
        if (cedula.trim().isEmpty()) throw new Exception("Ingresa un numero de cedula.");
        Cliente c = clienteDAO.buscarPorCedula(cedula.trim());
        if (c == null) return null;
        clienteActual = c;
        String tipoLabel = (c.getTipo() == null) ? "Sin tipo" : "Tipo " + c.getTipo();
        return new ClienteDTO(c.getId(), c.getCedula(), c.getNombreCompleto(),
                              c.getEdad(), c.getTelefono(), tipoLabel);
    }

    /**
     * Devuelve todos los clientes registrados como lista de ClienteDTO.
     * Lo usa PanelClientes para mostrar la tabla completa.
     */
    public List<ClienteDTO> listarClientes() throws Exception {
        List<Cliente> clientes = clienteDAO.listarTodos();
        List<ClienteDTO> resultado = new ArrayList<>();
        for (Cliente c : clientes) {
            String tipoLabel = (c.getTipo() == null) ? "Sin tipo" : "Tipo " + c.getTipo();
            resultado.add(new ClienteDTO(c.getId(), c.getCedula(),
                    c.getNombreCompleto(), c.getEdad(), c.getTelefono(), tipoLabel));
        }
        return resultado;
    }

    /**
     * Realiza la venta para el cliente actual.
     * Si productoId > 0: descuenta stock automaticamente y valida disponibilidad.
     * Si productoId = 0: venta manual sin tocar inventario.
     */
    public VentaResultadoDTO realizarCompra(int productoId, String productoNombre,
                                             String valorTexto, String cantidadTexto) throws Exception {

        if (clienteActual == null)
            throw new Exception("Primero carga un cliente por cedula o registra uno nuevo.");
        if (productoNombre.trim().isEmpty())
            throw new Exception("El nombre del producto no puede estar vacio.");

        double valorUnit;
        int cantidad;
        try {
            valorUnit = Double.parseDouble(valorTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El valor unitario debe ser un numero valido.");
        }
        try {
            cantidad = Integer.parseInt(cantidadTexto.trim());
        } catch (NumberFormatException e) {
            throw new Exception("La cantidad debe ser un numero entero.");
        }
        if (valorUnit <= 0) throw new Exception("El valor debe ser mayor a cero.");
        if (cantidad  <= 0) throw new Exception("La cantidad debe ser mayor a cero.");

        // Descuento automatico de stock solo si es producto del catalogo
        if (productoId > 0) {
            productoDAO.descontarStock(productoId, cantidad);
        }

        double subtotal       = valorUnit * cantidad;
        double descuentoPct   = calcularDescuento(clienteActual.getTipo());
        double descuentoValor = subtotal * (descuentoPct / 100.0);
        double totalReal      = subtotal - descuentoValor;

        Venta v = new Venta();
        v.setClienteId(clienteActual.getId());
        v.setProductoId(productoId);
        v.setProductoNombre(productoNombre.trim());
        v.setValorUnitario(valorUnit);
        v.setCantidad(cantidad);
        v.setSubtotal(subtotal);
        v.setDescuentoPct(descuentoPct);
        v.setDescuentoValor(descuentoValor);
        v.setTotalReal(totalReal);
        ventaDAO.guardar(v);

        String tipoLabel = (clienteActual.getTipo() == null) ? "Sin tipo" : "Tipo " + clienteActual.getTipo();
        return new VentaResultadoDTO(clienteActual.getNombreCompleto(), tipoLabel,
                subtotal, descuentoPct, descuentoValor, totalReal);
    }

    /** Devuelve el cliente de sesion como DTO. Null si no hay ninguno cargado. */
    public ClienteDTO getClienteActualDTO() {
        if (clienteActual == null) return null;
        String tipoLabel = (clienteActual.getTipo() == null) ? "Sin tipo" : "Tipo " + clienteActual.getTipo();
        return new ClienteDTO(clienteActual.getId(), clienteActual.getCedula(),
                clienteActual.getNombreCompleto(), clienteActual.getEdad(),
                clienteActual.getTelefono(), tipoLabel);
    }

    public void limpiarClienteActual() { clienteActual = null; }

    /** Historial de ventas como lista de VentaReporteDTO. */
    public List<VentaReporteDTO> obtenerHistorial() throws Exception {
        List<Venta> ventas = ventaDAO.listarTodas();
        List<VentaReporteDTO> resultado = new ArrayList<>();
        int numero = 1;
        for (Venta v : ventas) {
            String fecha = (v.getFecha() != null) ? v.getFecha().format(FORMATO_FECHA) : "—";
            resultado.add(new VentaReporteDTO(numero++, v.getClienteId(), v.getProductoNombre(),
                    v.getValorUnitario(), v.getCantidad(), v.getSubtotal(),
                    v.getDescuentoPct(), v.getTotalReal(), fecha));
        }
        return resultado;
    }

    public double obtenerTotalAcumulado() throws Exception {
        return ventaDAO.obtenerTotalAcumulado();
    }

    /** Productos del catalogo para el combo de ventas. */
    public List<Producto> listarProductos() throws Exception {
        return productoDAO.listarTodos();
    }

    private double calcularDescuento(String tipo) {
        if (tipo == null) return 0;
        switch (tipo.toUpperCase()) {
            case "A": return 40.0;
            case "B": return 20.0;
            case "C": return 10.0;
            default:  return 0.0;
        }
    }
}
