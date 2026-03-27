package uisrael.examenJmacas2.Servicio.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uisrael.examenJmacas2.Modelo.Calificacion;
import uisrael.examenJmacas2.Modelo.Matricula;
import uisrael.examenJmacas2.Repositorio.CalificacionRepositorio;
import uisrael.examenJmacas2.Repositorio.MatriculaRepositorio;
import uisrael.examenJmacas2.Servicio.CalificacionServicio;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CalificacionServicioImpl implements CalificacionServicio {
    private final CalificacionRepositorio repositorio;
    private final MatriculaRepositorio repositorioMatricula;

    // guardar
    @Override
    public Calificacion guardar(Calificacion calificacion) {
        if (calificacion.getDeberes() == null ||
                calificacion.getExamen() == null) {

            throw new RuntimeException("Debe enviar deber o examen");
        }

        Matricula matricula = repositorioMatricula.findById(calificacion.getMatricula().getIdMatricula()).orElseThrow(() ->
                new RuntimeException(("Matricula no encotrado")));

        calificacion.setMatricula(matricula);
        // calcula el promedio
        double promedio=(calificacion.getDeberes()+calificacion.getExamen())/2;

        calificacion.setPromedio(promedio);
        return repositorio.save(calificacion);
    }

    //listar
    @Override
    public List<Calificacion> listar() {
        return repositorio.findAll();
    }

    // buscar por id
    @Override
    public Calificacion buscarPorId(Long id) {
        return repositorio.findById(id).orElse(null);
    }

    //eliminar
    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }

    // actualizar
    @Override
    public Calificacion actualizar(Long id, Calificacion calificacion) {

        // Buscar en BD
        Calificacion calificacionExiste = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificacion no encontrada"));

        // Actualizar matrícula
        if (calificacion.getMatricula() != null && calificacion.getMatricula().getIdMatricula() != null) {
            Matricula matricula = repositorioMatricula
                    .findById(calificacion.getMatricula().getIdMatricula())
                    .orElseThrow(() -> new RuntimeException("Matricula no encontrada"));

            calificacionExiste.setMatricula(matricula);
        }

        //ACTUALIZAR notas
        if (calificacion.getDeberes() != null) {
            calificacionExiste.setDeberes(calificacion.getDeberes());
        }

        if (calificacion.getExamen() != null) {
            calificacionExiste.setExamen(calificacion.getExamen());
        }

        // CALCULAR con datos actualizados
        double promedio = (calificacionExiste.getDeberes() + calificacionExiste.getExamen()) / 2;

        calificacionExiste.setPromedio(promedio);

        // GUARDAR EL OBJETO CORRECTO
        return repositorio.save(calificacionExiste);
    }
}

