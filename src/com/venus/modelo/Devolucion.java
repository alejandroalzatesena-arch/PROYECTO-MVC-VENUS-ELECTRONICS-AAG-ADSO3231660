package com.venus.modelo;

import java.time.LocalDateTime;

/**
 * MODELO - Clase Devolucion
 * Representa una solicitud de devolucion de un producto.
 */
public class Devolucion {

    private int           id;
    private int           ventaId;
    private String        productoNombre;
    private String        motivo;
    private double        valorDevuelto;
    private String        estado;  // "PENDIENTE", "APROBADA", "RECHAZADA"
    private LocalDateTime fecha;

    public Devolucion() {}

    // Getters
    public int           getId()             { return id; }
    public int           getVentaId()        { return ventaId; }
    public String        getProductoNombre() { return productoNombre; }
    public String        getMotivo()         { return motivo; }
    public double        getValorDevuelto()  { return valorDevuelto; }
    public String        getEstado()         { return estado; }
    public LocalDateTime getFecha()          { return fecha; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setVentaId(int v)              { this.ventaId = v; }
    public void setProductoNombre(String p)    { this.productoNombre = p; }
    public void setMotivo(String m)            { this.motivo = m; }
    public void setValorDevuelto(double v)     { this.valorDevuelto = v; }
    public void setEstado(String e)            { this.estado = e; }
    public void setFecha(LocalDateTime f)      { this.fecha = f; }
}
