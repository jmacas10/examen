package uisrael.examenJmacas2.Servicio;

import uisrael.examenJmacas2.Modelo.Estudiante;

import java.util.List;

public interface EstudianteServicio {
    // guardar
    Estudiante guardar(Estudiante estudiante);

    //listar
    List<Estudiante> listar();

    // buscar por id
    Estudiante buscarPorId(Long id);

    //eliminar
    void eliminar(Long id);

    // actualizar
    Estudiante actualizar(Long id, Estudiante estudiante);
}
