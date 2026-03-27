package uisrael.examenJmacas2.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uisrael.examenJmacas2.Modelo.Docente;
import uisrael.examenJmacas2.Modelo.Estudiante;

import java.util.Optional;

public interface DocenteRepositorio extends JpaRepository<Docente, Long> {
   
    Optional<Docente> findByIdentificacion(String identificacion);
}
