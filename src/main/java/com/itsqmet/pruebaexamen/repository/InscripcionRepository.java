package com.itsqmet.pruebaexamen.repository;



import com.itsqmet.pruebaexamen.model.Inscripcion;
import com.itsqmet.pruebaexamen.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    List<Inscripcion> findByUsuario(Usuario usuario);
}
