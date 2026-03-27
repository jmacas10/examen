package uisrael.examenJmacas2.Servicio.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Modelo.Estudiante;
import uisrael.examenJmacas2.Modelo.Matricula;
import uisrael.examenJmacas2.Repositorio.CursoRepositorio;
import uisrael.examenJmacas2.Repositorio.EstudianteRepositorio;
import uisrael.examenJmacas2.Repositorio.MatriculaRepositorio;
import uisrael.examenJmacas2.Servicio.MatriculaServicio;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaServicioImpl implements MatriculaServicio {
    private final MatriculaRepositorio repositorio;
    private final EstudianteRepositorio repositorioEstudiante;
    private  final CursoRepositorio repositorioCurso;

    // guardar
    @Override
    public Matricula guardar(Matricula matricula){
        if (matricula.getEstudiante() == null ||
                matricula.getEstudiante().getIdEstudiante() == null) {

            throw new RuntimeException("Debe enviar el ID del estudiante");
        }

        if (matricula.getCurso() == null ||
                matricula.getCurso().getIdCurso() == null) {

            throw new RuntimeException("Debe enviar el ID del curso");
        }
Estudiante estudiante=repositorioEstudiante.findById(matricula.getEstudiante().getIdEstudiante()).orElseThrow(()-> new RuntimeException(("Estudiante no encotrado")));
Curso curso=repositorioCurso.findById(matricula.getCurso().getIdCurso()).orElseThrow(()-> new RuntimeException(("Curso no encotrado")));


   matricula.setEstudiante(estudiante);
   matricula.setCurso(curso);

        return  repositorio.save(matricula);
    }
    //listar
    @Override
    public List<Matricula> listar(){
        return repositorio.findAll();
    }
    // buscar por id
    @Override
    public Matricula buscarPorId(Long id){
        return repositorio.findById(id).orElse(null);
    }
    //eliminar
    @Override
    public void eliminar(Long id){
        repositorio.deleteById(id);
    }

    // actualizar
    @Override
    public Matricula actualizar(Long id, Matricula matricula){

        // Buscar matrícula existente
        Matricula matriculaExiste = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula no encontrada"));

        // Actualizar fecha (si viene)
        if(matricula.getFechaMatricula() != null){
            matriculaExiste.setFechaMatricula(matricula.getFechaMatricula());
        }

        // Actualizar estudiante (si viene)
        if(matricula.getEstudiante() != null && matricula.getEstudiante().getIdEstudiante() != null){
            Estudiante estudiante = repositorioEstudiante
                    .findById(matricula.getEstudiante().getIdEstudiante())
                    .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

            matriculaExiste.setEstudiante(estudiante);
        }

        // Actualizar curso (si viene)
        if(matricula.getCurso() != null && matricula.getCurso().getIdCurso() != null){
            Curso curso = repositorioCurso
                    .findById(matricula.getCurso().getIdCurso())
                    .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

            matriculaExiste.setCurso(curso);
        }

        return repositorio.save(matriculaExiste);
    }

}

