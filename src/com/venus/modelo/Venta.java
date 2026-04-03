package com.venus.modelo;

import java.time.LocalDateTime;

/**
 * MODELO - Clase Venta
 
 */
public class Venta {

    private int           id;
    private int           clienteId;
    private int           productoId;      // ID del producto del catalogo (0 si no aplica)
    private String        productoNombre;
    private double        valorUnitario;
    private int           cantidad;
    private double        subtotal;
    private double        descuentoPct;
    private double        descuentoValor;
    private double        totalReal;
    private LocalDateTime fecha;

    public Venta() {}

    // Getters
    public int           getId()             { return id; }
    public int           getClienteId()      { return clienteId; }
    public int           getProductoId()     { return productoId; }
    public String        getProductoNombre() { return productoNombre; }
    public double        getValorUnitario()  { return valorUnitario; }
    public int           getCantidad()       { return cantidad; }
    public double        getSubtotal()       { return subtotal; }
    public double        getDescuentoPct()   { return descuentoPct; }
    public double        getDescuentoValor() { return descuentoValor; }
    public double        getTotalReal()      { return totalReal; }
    public LocalDateTime getFecha()          { return fecha; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setClienteId(int cid)          { this.clienteId = cid; }
    public void setProductoId(int pid)         { this.productoId = pid; }
    public void setProductoNombre(String p)    { this.productoNombre = p; }
    public void setValorUnitario(double v)     { this.valorUnitario = v; }
    public void setCantidad(int c)             { this.cantidad = c; }
    public void setSubtotal(double s)          { this.subtotal = s; }
    public void setDescuentoPct(double pct)    { this.descuentoPct = pct; }
    public void setDescuentoValor(double val)  { this.descuentoValor = val; }
    public void setTotalReal(double t)         { this.totalReal = t; }
    public void setFecha(LocalDateTime f)      { this.fecha = f; }
}
