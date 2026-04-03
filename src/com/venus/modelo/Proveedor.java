package com.venus.modelo;

/**
 * MODELO - Clase Proveedor
 * Representa un proveedor de productos de la tienda.
 */
public class Proveedor {

    private int    id;
    private String nombre;
    private String contacto;
    private String telefono;
    private String email;
    private String direccion;

    public Proveedor() {}

    public Proveedor(String nombre, String contacto, String telefono,
                     String email, String direccion) {
        this.nombre    = nombre;
        this.contacto  = contacto;
        this.telefono  = telefono;
        this.email     = email;
        this.direccion = direccion;
    }

    // Getters
    public int    getId()        { return id; }
    public String getNombre()    { return nombre; }
    public String getContacto()  { return contacto; }
    public String getTelefono()  { return telefono; }
    public String getEmail()     { return email; }
    public String getDireccion() { return direccion; }

    // Setters
    public void setId(int id)              { this.id = id; }
    public void setNombre(String n)        { this.nombre = n; }
    public void setContacto(String c)      { this.contacto = c; }
    public void setTelefono(String t)      { this.telefono = t; }
    public void setEmail(String e)         { this.email = e; }
    public void setDireccion(String d)     { this.direccion = d; }

    @Override
    public String toString() { return nombre; }
}
