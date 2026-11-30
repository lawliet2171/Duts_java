package com.uts.duts.modelo;

import java.time.LocalDateTime;

public class Usuario {

    private int id;
    private String nombre;
    private String codigo;
    private String correo;
    private String password;
    private String programa;
    private String rol;
    private LocalDateTime fechaRegistro;

    public Usuario() {
    }

    public Usuario(String nombre, String codigo, String correo, String password, String programa) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.correo = correo;
        this.password = password;
        this.programa = programa;
        this.rol = "USUARIO";
    }

    public boolean isAdmin() {
        return "ADMIN".equals(rol);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPrograma() { return programa; }
    public void setPrograma(String programa) { this.programa = programa; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
