package uisrael.examenJmacas2.Modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tcurso")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCurso;
    private String nombre;
    private  String descripcion;
    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

}
