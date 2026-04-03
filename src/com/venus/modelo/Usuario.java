package com.venus.modelo;

/**
 * MODELO - Clase Usuario
 * Representa un usuario del sistema (quien puede iniciar sesion).
 * Rol: ADMIN (acceso total) o VENDEDOR (acceso limitado).
 */
public class Usuario {

    private int    id;
    private String usuario;   // Nombre de usuario para login
    private String claveHash; // Contrasena encriptada con SHA-256
    private String rol;       // "ADMIN" o "VENDEDOR"
    private String nombre;    // Nombre real de la persona
    private boolean activo;

    public Usuario() {}

    public Usuario(String usuario, String claveHash, String rol, String nombre) {
        this.usuario   = usuario;
        this.claveHash = claveHash;
        this.rol       = rol;
        this.nombre    = nombre;
        this.activo    = true;
    }

    // Getters
    public int     getId()       { return id; }
    public String  getUsuario()  { return usuario; }
    public String  getClaveHash(){ return claveHash; }
    public String  getRol()      { return rol; }
    public String  getNombre()   { return nombre; }
    public boolean isActivo()    { return activo; }

    // Setters
    public void setId(int id)             { this.id = id; }
    public void setUsuario(String u)      { this.usuario = u; }
    public void setClaveHash(String c)    { this.claveHash = c; }
    public void setRol(String r)          { this.rol = r; }
    public void setNombre(String n)       { this.nombre = n; }
    public void setActivo(boolean a)      { this.activo = a; }

    public boolean esAdmin() { return "ADMIN".equals(rol); }
}
