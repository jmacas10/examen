package uisrael.examenJmacas2.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uisrael.examenJmacas2.Modelo.Estudiante;

import java.util.Optional;

public interface EstudianteRepositorio  extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByIdentificacion(String identificacion);
}
