package uisrael.examenJmacas2.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Modelo.Docente;

import java.util.Optional;

public interface CursoRepositorio extends JpaRepository<Curso, Long> {
   
    Optional<Curso> findByNombre(String nombre);
}
