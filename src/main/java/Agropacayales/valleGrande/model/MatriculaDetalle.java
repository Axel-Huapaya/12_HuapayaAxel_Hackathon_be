package Agropacayales.valleGrande.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="Matriculas_Detalle") @Data
public class MatriculaDetalle {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idDetalle;

    @ManyToOne @JoinColumn(name="id_matricula") @JsonBackReference
    private MatriculaCabecera matricula;

    @ManyToOne @JoinColumn(name="id_ccd") private CarreraCursoDocente ccd;
    private String estadoCurso = "Registrado";
}
