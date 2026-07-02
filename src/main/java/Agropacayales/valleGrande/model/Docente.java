package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="docentes") @Data
public class Docente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idDocente;
    private String nombres, apellidos, especialidad, correo;
}
