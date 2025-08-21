package com.zeti.modelo;

public class Usuario {
    private String nombre;
    private String usuario;
    private String contraseña;
    private String rol;

    // Constructor
    public Usuario(String nombre, String usuario, String contraseña, String rol) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getUsuario() { return usuario; }
    public String getContraseña() { return contraseña; }
    public String getRol() { return rol; }
}
