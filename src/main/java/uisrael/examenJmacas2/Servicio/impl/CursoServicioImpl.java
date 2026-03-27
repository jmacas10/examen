package uisrael.examenJmacas2.Servicio.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Modelo.Docente;
import uisrael.examenJmacas2.Repositorio.CursoRepositorio;
import uisrael.examenJmacas2.Repositorio.DocenteRepositorio;
import uisrael.examenJmacas2.Servicio.CursoServicio;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoServicioImpl implements CursoServicio {
    private final CursoRepositorio repositorio;
    private final DocenteRepositorio repositorioDocente;

    // guardar
    @Override
    public Curso guardar (Curso curso){
           if(repositorio.findByNombre(curso.getNombre()).isPresent()){
            throw new RuntimeException("Curso ya existe");
                  }
        Docente docente=repositorioDocente.findById(curso.getDocente().getIdDocente()).orElseThrow(()-> new RuntimeException(("Docente no encotrado")));
           curso.setDocente(docente);

        return  repositorio.save(curso);
    }
    //listar
    @Override
    public List<Curso> listar(){
        return repositorio.findAll();
    }
    // buscar por id
    @Override
    public Curso buscarPorId(Long id){
        return repositorio.findById(id).orElse(null);
    }
    //eliminar
    @Override
    public void eliminar(Long id){
        repositorio.deleteById(id);
    }

    // actualizar
    @Override
    public Curso actualizar(Long id,Curso curso){
        //busca curso
    Curso cursoExiste=repositorio.findById(id).orElseThrow(() ->new RuntimeException("Curso no encontrado"));


        cursoExiste.setNombre(curso.getNombre());
        cursoExiste.setDescripcion(curso.getDescripcion());
        if(curso.getDocente()!=null){
            Long idDocente=curso.getDocente().getIdDocente();
            Docente docente=repositorioDocente.findById(idDocente).orElseThrow(()->new RuntimeException("Docente no existe"));
            cursoExiste.setDocente(docente);
        }
        cursoExiste.setDocente(curso.getDocente());

        return repositorio.save(cursoExiste);
    }
}

/*       @Column(unique = true)
    private String identificacion;
    private String nombres;
    private  String apellidos;
    private  String celular;
*/