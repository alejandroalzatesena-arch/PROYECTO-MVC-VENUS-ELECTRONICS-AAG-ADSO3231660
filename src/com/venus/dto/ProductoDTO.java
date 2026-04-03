package com.venus.dto;

/**
 * DTO - ProductoDTO
 *
 * Representa una fila de la tabla de productos en pantalla.
 * El controlador convierte cada Producto (modelo) en un ProductoDTO
 * antes de enviarlo a la vista.
 */
public class ProductoDTO {

    private int    id;
    private String nombre;
    private double valorUnitario;
    private int    stock;

    public ProductoDTO(int id, String nombre, double valorUnitario, int stock) {
        this.id            = id;
        this.nombre        = nombre;
        this.valorUnitario = valorUnitario;
        this.stock         = stock;
    }

    // Getters
    public int    getId()            { return id; }
    public String getNombre()        { return nombre; }
    public double getValorUnitario() { return valorUnitario; }
    public int    getStock()         { return stock; }
}
