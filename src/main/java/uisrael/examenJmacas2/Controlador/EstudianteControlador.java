package uisrael.examenJmacas2.Controlador;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uisrael.examenJmacas2.Modelo.Estudiante;
import uisrael.examenJmacas2.Servicio.EstudianteServicio;
import uisrael.examenJmacas2.Servicio.impl.EstudianteServicioImpl;

import java.util.List;

@RestController
@RequestMapping("/estudiante" )

@RequiredArgsConstructor
public class EstudianteControlador {
    private final EstudianteServicio servicio;

    //Guardar
    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante){
        return servicio.guardar(estudiante);
    }
    // listar
    @GetMapping
    public List<Estudiante>listar(){
        return servicio.listar();
    }
    // buscar por id
    @GetMapping("/{id}")
    public Estudiante buscar(@PathVariable Long id){
        return servicio.buscarPorId(id);
    }
    // elimina
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         servicio.eliminar(id);
    }
    //actualiza
    @PutMapping("/{id}")
    public Estudiante actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante){
        return servicio.actualizar(id,estudiante);
    }


}
