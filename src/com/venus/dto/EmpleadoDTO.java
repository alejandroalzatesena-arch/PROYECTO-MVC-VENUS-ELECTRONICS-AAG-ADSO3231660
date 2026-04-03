package com.venus.dto;

/**
 * DTO - EmpleadoDTO
 *
 * Representa una fila de la tabla de empleados en pantalla.
 */
public class EmpleadoDTO {

    private int    id;
    private String nombre;
    private String apellido;
    private String cargo;
    private String telefono;
    private String email;
    private double salario;

    public EmpleadoDTO(int id, String nombre, String apellido, String cargo,
                       String telefono, String email, double salario) {
        this.id       = id;
        this.nombre   = nombre;
        this.apellido = apellido;
        this.cargo    = cargo;
        this.telefono = telefono;
        this.email    = email;
        this.salario  = salario;
    }

    // Getters
    public int    getId()       { return id; }
    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }
    public String getCargo()    { return cargo; }
    public String getTelefono() { return telefono; }
    public String getEmail()    { return email; }
    public double getSalario()  { return salario; }
}
