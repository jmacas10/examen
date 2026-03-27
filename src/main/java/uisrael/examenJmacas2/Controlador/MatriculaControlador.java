package uisrael.examenJmacas2.Controlador;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uisrael.examenJmacas2.Modelo.Matricula;
import uisrael.examenJmacas2.Servicio.MatriculaServicio;
import uisrael.examenJmacas2.Servicio.impl.MatriculaServicioImpl;

import java.util.List;

@RestController
@RequestMapping("/matricula" )

@RequiredArgsConstructor
public class MatriculaControlador {
    private final MatriculaServicio servicio;
    //Guardar
    @PostMapping
    public Matricula guardar(@RequestBody Matricula matricula){
        return servicio.guardar(matricula);
    }
    // listar
    @GetMapping
    public List<Matricula>listar(){
        return servicio.listar();
    }
    // buscar por id
    @GetMapping("/{id}")
    public Matricula buscar(@PathVariable Long id){
        return servicio.buscarPorId(id);
    }
    // elimina
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         servicio.eliminar(id);
    }
    //actualiza
    @PutMapping("/{id}")
    public Matricula actualizar(@PathVariable Long id, @RequestBody Matricula matricula){
        return servicio.actualizar(id,matricula);
    }


}
