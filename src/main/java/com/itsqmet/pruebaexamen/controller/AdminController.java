package com.itsqmet.pruebaexamen.controller;


import com.itsqmet.pruebaexamen.service.UsuarioService;
import com.itsqmet.pruebaexamen.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UsuarioService usuarioService;
    private final CursoService cursoService;

    public AdminController(UsuarioService usuarioService, CursoService cursoService) {
        this.usuarioService = usuarioService;
        this.cursoService = cursoService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("cursos", cursoService.listarCursos());
        return "admin/dashboard"; // Renderiza templates/admin/dashboard.html
    }
}
