package uisrael.examenJmacas2.Controlador;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uisrael.examenJmacas2.Modelo.Calificacion;
import uisrael.examenJmacas2.Servicio.CalificacionServicio;
import uisrael.examenJmacas2.Servicio.impl.CalificacionServicioImpl;

import java.util.List;

@RestController
@RequestMapping("/calificacion" )
@RequiredArgsConstructor
public class CalificacionControlador {
    private final CalificacionServicio servicio;

    //Guardar
    @PostMapping
    public Calificacion guardar(@RequestBody Calificacion calificacion){
        return servicio.guardar(calificacion);
    }
    // listar
    @GetMapping
    public List<Calificacion>listar(){
        return servicio.listar();
    }
    // buscar por id
    @GetMapping("/{id}")
    public Calificacion buscar(@PathVariable Long id){
        return servicio.buscarPorId(id);
    }
    // elimina
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         servicio.eliminar(id);
    }
    //actualiza
    @PutMapping("/{id}")
    public Calificacion actualizar(@PathVariable Long id, @RequestBody Calificacion calificacion){
        return servicio.actualizar(id,calificacion);
    }


}
