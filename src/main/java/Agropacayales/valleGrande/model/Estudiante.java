package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="estudiantes") @Data
public class Estudiante {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idEstudiante;
    private String dni, nombre, apellido, correo, telefono;
    private String estado = "Activo";
}
