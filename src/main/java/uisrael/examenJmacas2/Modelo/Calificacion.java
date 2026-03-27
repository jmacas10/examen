package uisrael.examenJmacas2.Modelo;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "tcalificacion")
public class Calificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCalificacion;
     @ManyToOne
    @JoinColumn(name = "matricula_id")
    private Matricula matricula;

     private Double deberes;
     private Double examen;
     private Double promedio;

}
