package com.venus.dto;

/**
 * DTO - ClienteDTO
 * Datos del cliente para mostrar en pantalla.
*/
public class ClienteDTO {

    private int    id;
    private String cedula;
    private String nombreCompleto;
    private int    edad;
    private String telefono;
    private String tipo;

    public ClienteDTO(int id, String cedula, String nombreCompleto,
                      int edad, String telefono, String tipo) {
        this.id             = id;
        this.cedula         = cedula;
        this.nombreCompleto = nombreCompleto;
        this.edad           = edad;
        this.telefono       = telefono;
        this.tipo           = tipo;
    }

    // Getters
    public int    getId()             { return id; }
    public String getCedula()         { return cedula; }
    public String getNombreCompleto() { return nombreCompleto; }
    public int    getEdad()           { return edad; }
    public String getTelefono()       { return telefono; }
    public String getTipo()           { return tipo; }
}
