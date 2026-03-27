package uisrael.examenJmacas2.Modelo;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name = "testudiante")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEstudiante;
    @Column(unique = true)
    private String identificacion;

    private String nombres;
    private  String apellidos;
    private int edad;
    private  String genero;

    @Transient
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaNacimiento;

}
