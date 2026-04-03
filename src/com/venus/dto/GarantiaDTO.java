package com.venus.dto;

/**
 * DTO - GarantiaDTO
 *
 * Representa una fila de la tabla de garantias en pantalla.
 * .
 */
public class GarantiaDTO {

    private int    id;
    private int    ventaId;
    private String productoNombre;
    private String fechaInicio;  
    private String fechaFin;     
    private int    meses;
    private String estado;       // "ACTIVA", "VENCIDA", "RECLAMADA"

    public GarantiaDTO(int id, int ventaId, String productoNombre,
                       String fechaInicio, String fechaFin,
                       int meses, String estado) {
        this.id             = id;
        this.ventaId        = ventaId;
        this.productoNombre = productoNombre;
        this.fechaInicio    = fechaInicio;
        this.fechaFin       = fechaFin;
        this.meses          = meses;
        this.estado         = estado;
    }

    // Getters
    public int    getId()             { return id; }
    public int    getVentaId()        { return ventaId; }
    public String getProductoNombre() { return productoNombre; }
    public String getFechaInicio()    { return fechaInicio; }
    public String getFechaFin()       { return fechaFin; }
    public int    getMeses()          { return meses; }
    public String getEstado()         { return estado; }
}
