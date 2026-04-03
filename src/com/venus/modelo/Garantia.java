package com.venus.modelo;

import java.time.LocalDate;

/**
 * MODELO - Clase Garantia
 * Representa la garantia de un producto vendido.
 */
public class Garantia {

    private int       id;
    private int       ventaId;
    private String    productoNombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int       meses;
    private String    descripcion;
    private String    estado;  // "ACTIVA", "VENCIDA", "RECLAMADA"

    public Garantia() {}

    // Getters
    public int       getId()             { return id; }
    public int       getVentaId()        { return ventaId; }
    public String    getProductoNombre() { return productoNombre; }
    public LocalDate getFechaInicio()    { return fechaInicio; }
    public LocalDate getFechaFin()       { return fechaFin; }
    public int       getMeses()          { return meses; }
    public String    getDescripcion()    { return descripcion; }
    public String    getEstado()         { return estado; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setVentaId(int v)              { this.ventaId = v; }
    public void setProductoNombre(String p)    { this.productoNombre = p; }
    public void setFechaInicio(LocalDate f)    { this.fechaInicio = f; }
    public void setFechaFin(LocalDate f)       { this.fechaFin = f; }
    public void setMeses(int m)                { this.meses = m; }
    public void setDescripcion(String d)       { this.descripcion = d; }
    public void setEstado(String e)            { this.estado = e; }
}
