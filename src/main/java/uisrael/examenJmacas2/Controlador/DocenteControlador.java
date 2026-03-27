package uisrael.examenJmacas2.Controlador;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uisrael.examenJmacas2.Modelo.Docente;
import uisrael.examenJmacas2.Servicio.DocenteServicio;
import uisrael.examenJmacas2.Servicio.impl.DocenteServicioImpl;

import java.util.List;

@RestController
@RequestMapping("/docente" )
@RequiredArgsConstructor
public class DocenteControlador {
    private final DocenteServicio servicio;

    //Guardar
    @PostMapping
    public Docente guardar(@RequestBody Docente docente){
        return servicio.guardar(docente);
    }
    // listar
    @GetMapping
    public List<Docente>listar(){
        return servicio.listar();
    }
    // buscar por id
    @GetMapping("/{id}")
    public Docente buscar(@PathVariable Long id){
        return servicio.buscarPorId(id);
    }
    // elimina
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
         servicio.eliminar(id);
    }
    //actualiza
    @PutMapping("/{id}")
    public Docente actualizar(@PathVariable Long id, @RequestBody Docente docente){
        return servicio.actualizar(id,docente);
    }


}
