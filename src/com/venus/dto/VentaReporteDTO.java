package com.venus.dto;

/**
 * DTO - VentaReporteDTO
 *
 * Representa una fila del historial de ventas que se muestra
 * en el panel de Reportes.
 *
 */
public class VentaReporteDTO {

    private int    numero;       // Numero de fila en la tabla
    private int    clienteId;
    private String productoNombre;
    private double valorUnitario;
    private int    cantidad;
    private double subtotal;
    private double descuentoPct;
    private double totalReal;
    private String fecha;        

    public VentaReporteDTO(int numero, int clienteId, String productoNombre,
                            double valorUnitario, int cantidad, double subtotal,
                            double descuentoPct, double totalReal, String fecha) {
        this.numero          = numero;
        this.clienteId       = clienteId;
        this.productoNombre  = productoNombre;
        this.valorUnitario   = valorUnitario;
        this.cantidad        = cantidad;
        this.subtotal        = subtotal;
        this.descuentoPct    = descuentoPct;
        this.totalReal       = totalReal;
        this.fecha           = fecha;
    }

    // Getters
    public int    getNumero()          { return numero; }
    public int    getClienteId()       { return clienteId; }
    public String getProductoNombre()  { return productoNombre; }
    public double getValorUnitario()   { return valorUnitario; }
    public int    getCantidad()        { return cantidad; }
    public double getSubtotal()        { return subtotal; }
    public double getDescuentoPct()    { return descuentoPct; }
    public double getTotalReal()       { return totalReal; }
    public String getFecha()           { return fecha; }
}
