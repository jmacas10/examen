package uisrael.examenJmacas2.Controlador;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Servicio.CursoServicio;
import uisrael.examenJmacas2.Servicio.impl.CursoServicioImpl;

import java.util.List;

@RestController
@RequestMapping("/curso" )
@RequiredArgsConstructor
public class CursoControlador {
    private final CursoServicio servicio;

    //Guardar
    @PostMapping
    public Curso guardar(@RequestBody Curso curso){
        return servicio.guardar(curso);
    }
    // listar
    @GetMapping
    public List<Curso>listar(){
        return servicio.listar();
    }
    // buscar por id
    @GetMapping("/{id}")
    public Curso buscar(@PathVariable Long id){
        return servicio.buscarPorId(id);
    }
    // elimina
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         servicio.eliminar(id);
    }
    //actualiza
    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable Long id, @RequestBody Curso curso){
        return servicio.actualizar(id,curso);
    }


}
