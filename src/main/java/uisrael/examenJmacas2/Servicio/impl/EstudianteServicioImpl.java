package uisrael.examenJmacas2.Servicio.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uisrael.examenJmacas2.Modelo.Estudiante;
import uisrael.examenJmacas2.Repositorio.EstudianteRepositorio;
import uisrael.examenJmacas2.Servicio.EstudianteServicio;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudianteServicioImpl implements EstudianteServicio {
    private final EstudianteRepositorio repositorio;

    // guardar
    @Override
    public Estudiante guardar (Estudiante estudiante){
   if(repositorio.findByIdentificacion(estudiante.getIdentificacion()).isPresent()){
    throw new RuntimeException("La identificacion ya existe");
          }
   //calcula edad
       // int edad= Period.between(estudiante.getFechaNacimiento(), LocalDate.now()).getYears();
        int edad=  new Date().getYear() - estudiante.getFechaNacimiento().getYear();
      estudiante.setEdad(edad);
        return  repositorio.save(estudiante);
    }
    //listar
    @Override
    public List<Estudiante> listar(){
        return repositorio.findAll();
    }
    // buscar por id
    @Override
    public Estudiante buscarPorId(Long id){
        return repositorio.findById(id).orElse(null);
    }
    //eliminar
    @Override
    public void eliminar(Long id){
        repositorio.deleteById(id);
    }

    // actualizar
    @Override
    public Estudiante actualizar(Long id,Estudiante estudiante){
        //busca estudiante
    Estudiante estudianteExiste=repositorio.findById(id).orElseThrow(() ->new RuntimeException("Estudiante no encontrado"));

    // valida que no cambie identificacion
        if(!estudianteExiste.getIdentificacion().equals(estudiante.getIdentificacion())){
            if (repositorio.findByIdentificacion(estudiante.getIdentificacion()).isPresent()){
                throw new RuntimeException("La identificacion ya existe");
            }
        }
        estudianteExiste.setIdentificacion(estudiante.getIdentificacion());
        estudianteExiste.setNombres(estudiante.getNombres());
        estudianteExiste.setApellidos(estudiante.getApellidos());
        estudianteExiste.setFechaNacimiento(estudiante.getFechaNacimiento());
        estudianteExiste.setFechaNacimiento(estudiante.getFechaNacimiento());
        // recalcula edad
       // int edad=Period.between(estudiante.getFechaNacimiento(),LocalDate.now()).getYears();
        int edad= new Date().getYear()-estudiante.getFechaNacimiento().getYear();
        estudianteExiste.setEdad(edad);
        estudianteExiste.setGenero(estudiante.getGenero());
        return repositorio.save(estudianteExiste);
    }
}

