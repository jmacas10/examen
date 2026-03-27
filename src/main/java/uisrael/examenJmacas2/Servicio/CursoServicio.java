package uisrael.examenJmacas2.Servicio;

import uisrael.examenJmacas2.Modelo.Curso;
import uisrael.examenJmacas2.Repositorio.CursoRepositorio;
import uisrael.examenJmacas2.Repositorio.DocenteRepositorio;

import java.util.List;

public interface CursoServicio {

    // guardar
    Curso guardar(Curso curso);

    //listar
    List<Curso> listar();

    // buscar por id
    Curso buscarPorId(Long id);

    //eliminar
    void eliminar(Long id);

    // actualizar
    Curso actualizar(Long id, Curso curso);
}
