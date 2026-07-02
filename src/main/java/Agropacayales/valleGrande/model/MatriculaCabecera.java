package Agropacayales.valleGrande.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="Matriculas_Cabecera") @Data
public class MatriculaCabecera {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer idMatricula;

    @ManyToOne @JoinColumn(name="id_estudiante") private Estudiante estudiante;
    @ManyToOne @JoinColumn(name="id_carrera") private Carrera carrera;
    @ManyToOne @JoinColumn(name="id_sede") private Sede sede;
    @ManyToOne @JoinColumn(name="id_promotor") private Promotor promotor;

    private String periodo;
    private BigDecimal montoPago;
    private LocalDateTime creadoAt = LocalDateTime.now();
    private LocalDateTime deletedAt;

    @OneToMany(mappedBy="matricula", cascade=CascadeType.ALL, orphanRemoval=true)
    @JsonManagedReference
    private List<MatriculaDetalle> detalles = new ArrayList<>();
}
