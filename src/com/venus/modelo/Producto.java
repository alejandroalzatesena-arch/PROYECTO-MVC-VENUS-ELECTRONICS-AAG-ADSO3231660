package com.venus.modelo;

/**
 * MODELO - Clase Producto
 * Representa un producto del catalogo de la tienda.
 */
public class Producto {

    private int    id;
    private String nombre;
    private double valorUnitario;
    private int    stock;

    public Producto() {}

    public Producto(String nombre, double valorUnitario, int stock) {
        this.nombre        = nombre;
        this.valorUnitario = valorUnitario;
        this.stock         = stock;
    }

    // Getters
    public int    getId()            { return id; }
    public String getNombre()        { return nombre; }
    public double getValorUnitario() { return valorUnitario; }
    public int    getStock()         { return stock; }

    // Setters
    public void setId(int id)               { this.id = id; }
    public void setNombre(String nombre)    { this.nombre = nombre; }
    public void setValorUnitario(double v)  { this.valorUnitario = v; }
    public void setStock(int stock)         { this.stock = stock; }

    @Override
    public String toString() { return nombre; }
}
