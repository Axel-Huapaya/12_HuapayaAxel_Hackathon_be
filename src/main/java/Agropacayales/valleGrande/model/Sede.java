package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="sedes") @Data
public class Sede {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idSede;
    private String codigo, nombre, ciudad;
}
