package Agropacayales.valleGrande.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name="promotores") @Data
public class Promotor {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idPromotor;
    private String dni, nombre, apellido, correo;

    @ManyToOne @JoinColumn(name="id_sede_base")
    private Sede sedeBase;
}
