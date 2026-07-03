package com.itsqmet.pruebaexamen.controller;

import com.itsqmet.pruebaexamen.model.Usuario;
import com.itsqmet.pruebaexamen.service.CursoService;
import com.itsqmet.pruebaexamen.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    private final CursoService cursoService;
    private final UsuarioService usuarioService;

    public EstudianteController(CursoService cursoService, UsuarioService usuarioService) {
        this.cursoService = cursoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/miscursos")
    public String misCursos(Model model, Principal principal) {
        // Obtenemos el usuario autenticado actualmente en la sesión web
        Usuario estudiante = usuarioService.buscarPorUsername(principal.getName());

        model.addAttribute("cursosDisponibles", cursoService.listarCursos());
        model.addAttribute("misInscripciones", cursoService.listarInscripcionesPorEstudiante(estudiante));
        return "estudiante/miscursos"; // Renderiza templates/estudiante/miscursos.html
    }

    // 🌟 CORREGIDO: Tenía @@ en lugar de @
    @PostMapping("/inscribir")
    public String inscribirEstudiante(@RequestParam("cursoId") Long cursoId, Principal principal) {
        Usuario estudiante = usuarioService.buscarPorUsername(principal.getName());
        try {
            cursoService.inscribirEstudiante(estudiante, cursoId);
            return "redirect:/estudiante/miscursos?success=true";
        } catch (RuntimeException e) {
            // Pasamos el mensaje exacto de la excepción a la URL en lugar de "true"
            return "redirect:/estudiante/miscursos?error=" + e.getMessage().replace(" ", "%20");
        }
    }
}