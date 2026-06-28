package com.allison.servicios;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.allison.modelos.LoginUsuario;
import com.allison.modelos.Usuario;
import com.allison.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {

    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    // Método para registrar un usuario
    public Usuario registrarUsuario(Usuario nuevoUsuario, BindingResult resultado) {

        // Validar que el nombre de usuario no esté duplicado
        Optional<Usuario> usuarioExistente = repositorioUsuarios.findByNombreUsuario(nuevoUsuario.getNombreUsuario());
        if (usuarioExistente.isPresent()) {
            resultado.rejectValue("nombreUsuario", "Duplicate", "Este nombre de usuario ya está en uso.");
        }

        // Validar que las contraseñas coincidan
        if (!nuevoUsuario.getContrasena().equals(nuevoUsuario.getConfirmacionContrasena())) {
            resultado.rejectValue("confirmacionContrasena", "Matches", "Las contraseñas no coinciden.");
        }

        // Si hay errores, devolver null
        if (resultado.hasErrors()) {
            return null;
        }

        // Si no hay errores, encriptar la contraseña y guardar
        String contrasenaEncriptada = BCrypt.hashpw(nuevoUsuario.getContrasena(), BCrypt.gensalt());
        nuevoUsuario.setContrasena(contrasenaEncriptada);
        return repositorioUsuarios.save(nuevoUsuario);
    }

    // Método para validar el login
    public BindingResult validarLogin(BindingResult resultado, LoginUsuario loginUsuario) {

        // Buscar el usuario por nombre de usuario
        Optional<Usuario> usuarioExistente = repositorioUsuarios.findByNombreUsuario(loginUsuario.getNombreUsuarioLogin());

        // Si el usuario no existe
        if (!usuarioExistente.isPresent()) {
            resultado.rejectValue("contrasenaLogin", "Missing", "Credenciales incorrectas.");
            return resultado;
        }

        // Si el usuario existe, comparar contraseñas
        Usuario usuario = usuarioExistente.get();
        if (!BCrypt.checkpw(loginUsuario.getContrasenaLogin(), usuario.getContrasena())) {
            resultado.rejectValue("contrasenaLogin", "Matches", "Credenciales incorrectas.");
        }

        return resultado;
    }

    // Método para buscar usuario por nombre de usuario
    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        Optional<Usuario> usuario = repositorioUsuarios.findByNombreUsuario(nombreUsuario);
        if (usuario.isPresent()) {
            return usuario.get();
        }
        return null;
    }
}