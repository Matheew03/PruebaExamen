package com.itsqmet.pruebaexamen.service;

import com.itsqmet.pruebaexamen.model.Curso;
import com.itsqmet.pruebaexamen.model.Inscripcion;
import com.itsqmet.pruebaexamen.model.Usuario;
import com.itsqmet.pruebaexamen.repository.CursoRepository;
import com.itsqmet.pruebaexamen.repository.InscripcionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final InscripcionRepository inscripcionRepository;

    public CursoService(CursoRepository cursoRepository, InscripcionRepository inscripcionRepository) {
        this.cursoRepository = cursoRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    // Métodos para Cursos
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso buscarCursoPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    // Modificá este método en CursoService.java
    public void eliminarCurso(Long id) {
        Curso curso = buscarCursoPorId(id);

        // 1. Buscamos y eliminamos primero todas las inscripciones vinculadas a este curso
        List<Inscripcion> inscripcionesDelCurso = inscripcionRepository.findAll();
        for (Inscripcion ins : inscripcionesDelCurso) {
            if (ins.getCurso().getId().equals(id)) {
                inscripcionRepository.delete(ins);
            }
        }

        // 2. Ahora que no hay dependencias, borramos el curso de forma segura
        cursoRepository.delete(curso);
    }

    // Lógica de Inscripción limpia (Sin Transactional)
    public void inscribirEstudiante(Usuario estudiante, Long cursoId) {
        Curso curso = buscarCursoPorId(cursoId);

        // 1. Validación de cupo
        if (curso.getCupo() <= 0) {
            throw new RuntimeException("No hay cupos disponibles en este curso.");
        }

        // 2. NUEVA VALIDACIÓN: Verificar si ya está inscrito en este curso específico
        List<Inscripcion> inscripcionesActuales = listarInscripcionesPorEstudiante(estudiante);
        for (Inscripcion ins : inscripcionesActuales) {
            if (ins.getCurso().getId().equals(cursoId)) {
                throw new RuntimeException("Ya te encuentras inscrito en este curso.");
            }
        }

        // 3. Crear y guardar la inscripción si pasó las validaciones
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setFecha(LocalDateTime.now());
        inscripcion.setUsuario(estudiante);
        inscripcion.setCurso(curso);
        inscripcionRepository.save(inscripcion);

        // 4. Modificar el cupo del curso al final
        curso.setCupo(curso.getCupo() - 1);
        cursoRepository.save(curso);
    }

    public List<Inscripcion> listarInscripcionesPorEstudiante(Usuario estudiante) {
        return inscripcionRepository.findByUsuario(estudiante);
    }
}