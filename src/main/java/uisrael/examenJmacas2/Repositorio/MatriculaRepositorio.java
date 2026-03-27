package uisrael.examenJmacas2.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Modelo.Matricula;

import java.util.Optional;

public interface MatriculaRepositorio extends JpaRepository<Matricula, Long> {
   
    Optional<Matricula> findByEstudiante(Long idEstudiante);
}
