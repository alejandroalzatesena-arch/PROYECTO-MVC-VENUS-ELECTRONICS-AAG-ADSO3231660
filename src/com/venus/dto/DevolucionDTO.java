package com.venus.dto;

/**
 * DTO - DevolucionDTO
 *
 * Representa una fila de la tabla de devoluciones en pantalla.
 
 */
public class DevolucionDTO {

    private int    id;
    private int    ventaId;
    private String productoNombre;
    private String motivo;
    private double valorDevuelto;
    private String estado;  // "PENDIENTE", "APROBADA", "RECHAZADA"
    private String fecha;   

    public DevolucionDTO(int id, int ventaId, String productoNombre,
                         String motivo, double valorDevuelto,
                         String estado, String fecha) {
        this.id             = id;
        this.ventaId        = ventaId;
        this.productoNombre = productoNombre;
        this.motivo         = motivo;
        this.valorDevuelto  = valorDevuelto;
        this.estado         = estado;
        this.fecha          = fecha;
    }

    // Getters
    public int    getId()             { return id; }
    public int    getVentaId()        { return ventaId; }
    public String getProductoNombre() { return productoNombre; }
    public String getMotivo()         { return motivo; }
    public double getValorDevuelto()  { return valorDevuelto; }
    public String getEstado()         { return estado; }
    public String getFecha()          { return fecha; }
}
