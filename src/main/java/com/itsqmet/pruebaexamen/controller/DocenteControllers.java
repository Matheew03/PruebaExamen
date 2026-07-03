package com.itsqmet.pruebaexamen.controller;


import com.itsqmet.pruebaexamen.model.Curso;
import com.itsqmet.pruebaexamen.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/docente")
public class DocenteControllers {

    private final CursoService cursoService;

    public DocenteControllers(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        model.addAttribute("nuevoCurso", new Curso()); // Para el formulario de creación
        return "docente/cursos"; // Renderiza templates/docente/cursos.html
    }

    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute("nuevoCurso") Curso curso) {
        cursoService.guardarCurso(curso);
        return "redirect:/docente/cursos";
    }

    @GetMapping("/cursos/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return "redirect:/docente/cursos";
    }
}
