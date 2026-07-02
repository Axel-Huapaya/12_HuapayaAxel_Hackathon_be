package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="cursos") @Data
public class Curso {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idCurso;
    private String codigo, nombreCurso;
    private Integer creditos;
}
