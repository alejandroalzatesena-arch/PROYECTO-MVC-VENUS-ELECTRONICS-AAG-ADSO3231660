package com.venus.modelo;

/**
 * MODELO - Clase Empleado
 * Representa un empleado de la tienda.
 */
public class Empleado {

    private int    id;
    private String nombre;
    private String apellido;
    private String cargo;
    private String telefono;
    private String email;
    private double salario;

    public Empleado() {}

    public Empleado(String nombre, String apellido, String cargo,
                    String telefono, String email, double salario) {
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

    // Setters
    public void setId(int id)           { this.id = id; }
    public void setNombre(String n)     { this.nombre = n; }
    public void setApellido(String a)   { this.apellido = a; }
    public void setCargo(String c)      { this.cargo = c; }
    public void setTelefono(String t)   { this.telefono = t; }
    public void setEmail(String e)      { this.email = e; }
    public void setSalario(double s)    { this.salario = s; }

    public String getNombreCompleto() { return nombre + " " + apellido; }
}
