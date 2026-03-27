package uisrael.examenJmacas2.Servicio;

import uisrael.examenJmacas2.Modelo.Matricula;

import java.util.List;

public interface MatriculaServicio {
    // guardar
    Matricula guardar(Matricula matricula);

    //listar
    List<Matricula> listar();

    // buscar por id
    Matricula buscarPorId(Long id);

    //eliminar
    void eliminar(Long id);

    // actualizar
    Matricula actualizar(Long id, Matricula matricula);
}
