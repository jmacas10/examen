package uisrael.examenJmacas2.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uisrael.examenJmacas2.Modelo.Calificacion;
import uisrael.examenJmacas2.Modelo.Matricula;

import java.util.Optional;

public interface CalificacionRepositorio extends JpaRepository<Calificacion, Long> {
   
    Optional<Calificacion> findById(Long idCalificacion);
}
