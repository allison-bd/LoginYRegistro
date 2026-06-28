package com.allison.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.allison.modelos.LoginUsuario;
import com.allison.modelos.Usuario;
import com.allison.servicios.ServicioUsuarios;

import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {

    @Autowired
    private ServicioUsuarios servicioUsuarios;

    // Mostrar el formulario de registro y login
    @GetMapping("/")
    public String index(Model modelo) {
        modelo.addAttribute("nuevoUsuario", new Usuario());
        modelo.addAttribute("loginUsuario", new LoginUsuario());
        return "index.jsp";
    }

    // Procesar el registro
    @PostMapping("/procesa/registro")
    public String procesarRegistro(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
                                   BindingResult resultado,
                                   Model modelo) {

        Usuario usuarioRegistrado = servicioUsuarios.registrarUsuario(nuevoUsuario, resultado);

        if (resultado.hasErrors()) {
            modelo.addAttribute("loginUsuario", new LoginUsuario());
            return "index.jsp";
        }

        return "redirect:/inicio";
    }

    // Procesar el login
    @PostMapping("/procesa/login")
    public String procesarLogin(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
                                BindingResult resultado,
                                Model modelo) {

        servicioUsuarios.validarLogin(resultado, loginUsuario);

        if (resultado.hasErrors()) {
            modelo.addAttribute("nuevoUsuario", new Usuario());
            return "index.jsp";
        }

        return "redirect:/inicio";
    }

    // Página de inicio después de login/registro exitoso
    @GetMapping("/inicio")
    public String inicio() {
        return "inicio.jsp";
    }
}