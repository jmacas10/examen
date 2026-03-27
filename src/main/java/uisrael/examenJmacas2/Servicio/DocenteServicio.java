package uisrael.examenJmacas2.Servicio;

import uisrael.examenJmacas2.Modelo.Docente;

import java.util.List;

public interface DocenteServicio {
    // guardar
    Docente guardar(Docente docente);

    //listar
    List<Docente> listar();

    // buscar por id
    Docente buscarPorId(Long id);

    //eliminar
    void eliminar(Long id);

    // actualizar
    Docente actualizar(Long id, Docente docente);
}
