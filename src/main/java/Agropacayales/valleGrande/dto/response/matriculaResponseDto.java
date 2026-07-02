package Agropacayales.valleGrande.dto.response;

import lombok.Data;
import java.util.List;

// DTO para la respuesta de la matrícula
@Data
public class AssignmentCabeceraResponseDto {
    private Integer idMatricula;
    private String mensaje;
    private String nombreEstudiante;
    private List<String> cursosAsignadosConDocente; // Ej: "Matemáticas - Prof. Pérez"
}
