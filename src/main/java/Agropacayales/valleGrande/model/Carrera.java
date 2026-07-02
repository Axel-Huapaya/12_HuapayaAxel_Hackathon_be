package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity @Table(name="carreras") @Data
public class Carrera {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idCarrera;
    private String codigo, nombreCarrera;
    private Integer duracionSemestres;
    private BigDecimal inversionMatricula;
}
