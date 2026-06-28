package com.allison.modelos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginUsuario {

    @NotBlank(message = "El nombre de usuario es obligatorio.")
    @Size(min = 3, max = 15, message = "El nombre de usuario debe tener entre 3 y 15 caracteres.")
    private String nombreUsuarioLogin;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String contrasenaLogin;

    // Constructor vacío
    public LoginUsuario() {}

    // Getters y Setters
    public String getNombreUsuarioLogin() {
        return nombreUsuarioLogin;
    }
    public void setNombreUsuarioLogin(String nombreUsuarioLogin) {
        this.nombreUsuarioLogin = nombreUsuarioLogin;
    }
    public String getContrasenaLogin() {
        return contrasenaLogin;
    }
    public void setContrasenaLogin(String contrasenaLogin) {
        this.contrasenaLogin = contrasenaLogin;
    }
}