package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="carrera_curso_docente") @Data
public class CarreraCursoDocente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idCcd;

    @ManyToOne @JoinColumn(name="id_curso") private Curso curso;
    @ManyToOne @JoinColumn(name="id_carrera") private Carrera carrera;
    @ManyToOne @JoinColumn(name="id_docente") private Docente docente;
}
