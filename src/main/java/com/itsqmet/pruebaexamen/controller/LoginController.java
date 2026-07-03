package com.itsqmet.pruebaexamen.controller;

import com.itsqmet.pruebaexamen.model.Usuario;
import com.itsqmet.pruebaexamen.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // Renderiza login.html
    }

    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "register"; // Renderiza register.html
    }

    @PostMapping("/register")
    public String registrarUsuario(@ModelAttribute("usuario") Usuario usuario, Model model) {
        try {
            // CORRECCIÓN: Usar la variable de instancia en minúscula
            usuarioService.guardarUsuario(usuario);
            return "redirect:/login?registered=true";
        } catch (Exception e) {
            model.addAttribute("error", "El nombre de usuario ya existe.");
            return "register";
        }
    }
}