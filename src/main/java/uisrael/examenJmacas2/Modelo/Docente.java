package uisrael.examenJmacas2.Modelo;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "tdocente")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Docente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDocente;
    @Column(unique = true)
    private String identificacion;
    private String nombres;
    private  String apellidos;
    private  String celular;

}
