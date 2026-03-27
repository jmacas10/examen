package uisrael.examenJmacas2.Servicio;

import uisrael.examenJmacas2.Modelo.Calificacion;

import java.util.List;

public interface CalificacionServicio {
    // guardar
    Calificacion guardar(Calificacion calificacion);

    //listar
    List<Calificacion> listar();

    // buscar por id
    Calificacion buscarPorId(Long id);

    //eliminar
    void eliminar(Long id);

    // actualizar
    Calificacion actualizar(Long id, Calificacion calificacion);
}
