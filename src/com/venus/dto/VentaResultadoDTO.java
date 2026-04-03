package com.venus.dto;

/**
 * DTO - VentaResultadoDTO
 
 * Datos que lleva:
 *   - Nombre completo del cliente
 *   - Tipo del cliente (A, B, C o "Sin tipo")
 *   - Subtotal (valorUnit x cantidad)
 *   - Porcentaje de descuento aplicado
 *   - Valor del descuento en pesos
 *   - Total final a pagar
 */
public class VentaResultadoDTO {

    private String nombreCliente;
    private String tipoCliente;
    private double subtotal;
    private double descuentoPct;
    private double descuentoValor;
    private double totalReal;

    // Constructor con todos los datos
    public VentaResultadoDTO(String nombreCliente, String tipoCliente,
                              double subtotal, double descuentoPct,
                              double descuentoValor, double totalReal) {
        this.nombreCliente  = nombreCliente;
        this.tipoCliente    = tipoCliente;
        this.subtotal       = subtotal;
        this.descuentoPct   = descuentoPct;
        this.descuentoValor = descuentoValor;
        this.totalReal      = totalReal;
    }

    // Getters 
    public String getNombreCliente()  { return nombreCliente; }
    public String getTipoCliente()    { return tipoCliente; }
    public double getSubtotal()       { return subtotal; }
    public double getDescuentoPct()   { return descuentoPct; }
    public double getDescuentoValor() { return descuentoValor; }
    public double getTotalReal()      { return totalReal; }
}
