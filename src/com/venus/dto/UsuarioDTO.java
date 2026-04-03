package com.venus.dto;

/**
 * DTO - UsuarioDTO
 * Datos de un usuario para mostrar en la tabla de gestion de usuarios.
 * No incluye la clave hash por seguridad.
 */
public class UsuarioDTO {

    private int     id;
    private String  usuario;
    private String  rol;
    private String  nombre;
    private boolean activo;

    public UsuarioDTO(int id, String usuario, String rol, String nombre, boolean activo) {
        this.id      = id;
        this.usuario = usuario;
        this.rol     = rol;
        this.nombre  = nombre;
        this.activo  = activo;
    }

    // Getters
    public int     getId()      { return id; }
    public String  getUsuario() { return usuario; }
    public String  getRol()     { return rol; }
    public String  getNombre()  { return nombre; }
    public boolean isActivo()   { return activo; }
}
