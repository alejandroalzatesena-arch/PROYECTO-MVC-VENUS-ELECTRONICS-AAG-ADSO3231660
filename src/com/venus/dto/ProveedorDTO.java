package com.venus.dto;

/**
 * DTO - ProveedorDTO
 *
 * Representa una fila de la tabla de proveedores en pantalla.
 */
public class ProveedorDTO {

    private int    id;
    private String nombre;
    private String contacto;
    private String telefono;
    private String email;
    private String direccion;

    public ProveedorDTO(int id, String nombre, String contacto,
                        String telefono, String email, String direccion) {
        this.id        = id;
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
}
