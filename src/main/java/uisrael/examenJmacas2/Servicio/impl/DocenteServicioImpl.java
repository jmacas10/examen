package uisrael.examenJmacas2.Servicio.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uisrael.examenJmacas2.Modelo.Docente;
import uisrael.examenJmacas2.Repositorio.DocenteRepositorio;
import uisrael.examenJmacas2.Servicio.DocenteServicio;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteServicioImpl  implements DocenteServicio {
    private final DocenteRepositorio repositorio;

    // guardar
    @Override
    public Docente guardar (Docente docente){
   if(repositorio.findByIdentificacion(docente.getIdentificacion()).isPresent()){
    throw new RuntimeException("La identificacion ya existe");
          }

        return  repositorio.save(docente);
    }
    //listar
    @Override
    public List<Docente> listar(){
        return repositorio.findAll();
    }
    // buscar por id
    @Override
    public Docente buscarPorId(Long id){
        return repositorio.findById(id).orElse(null);
    }
    //eliminar
    @Override
    public void eliminar(Long id){
        repositorio.deleteById(id);
    }

    // actualizar
    @Override
    public Docente actualizar(Long id,Docente docente){
        //busca estudiante
    Docente docenteExiste=repositorio.findById(id).orElseThrow(() ->new RuntimeException("Docente no encontrado"));

    // valida que no cambie identificacion
        if(!docenteExiste.getIdentificacion().equals(docente.getIdentificacion())){
            if (repositorio.findByIdentificacion(docente.getIdentificacion()).isPresent()){
                throw new RuntimeException("La identificacion ya existe");
            }
        }
        docenteExiste.setIdentificacion(docente.getIdentificacion());
        docenteExiste.setNombres(docente.getNombres());
        docenteExiste.setApellidos(docente.getApellidos());
        docenteExiste.setCelular(docente.getCelular());
        return repositorio.save(docenteExiste);
    }
}

