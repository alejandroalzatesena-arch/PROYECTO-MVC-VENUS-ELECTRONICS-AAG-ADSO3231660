package com.venus.modelo;

/**
 * MODELO - Clase Cliente
 * Representa un cliente de la tienda VenusElectronics.
 * Ahora incluye cedula para identificacion unica y busqueda rapida.
 */
public class Cliente {

    private int    id;
    private String cedula;    // Numero de cedula (identificador unico)
    private String nombre;
    private String apellido;
    private int    edad;
    private String telefono;
    private String tipo;      // "A", "B", "C" o null

    public Cliente() {}

    public Cliente(String cedula, String nombre, String apellido,
                   int edad, String telefono, String tipo) {
        this.cedula   = cedula;
        this.nombre   = nombre;
        this.apellido = apellido;
        this.edad     = edad;
        this.telefono = telefono;
        this.tipo     = tipo;
    }

    // Getters
    public int    getId()       { return id; }
    public String getCedula()   { return cedula; }
    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }
    public int    getEdad()     { return edad; }
    public String getTelefono() { return telefono; }
    public String getTipo()     { return tipo; }

    // Setters
    public void setId(int id)            { this.id = id; }
    public void setCedula(String c)      { this.cedula = c; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String ap)   { this.apellido = ap; }
    public void setEdad(int edad)        { this.edad = edad; }
    public void setTelefono(String tel)  { this.telefono = tel; }
    public void setTipo(String tipo)     { this.tipo = tipo; }

    public String getNombreCompleto() { return nombre + " " + apellido; }
}
