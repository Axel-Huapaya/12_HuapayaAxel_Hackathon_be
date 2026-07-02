package Agropacayales.valleGrande.dto.request;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MatriculaRequestDto {
    private Integer idEstudiante, idCarrera, idSede, idPromotor;
    private String periodo;
    private BigDecimal montoPago;
    private List<Integer> idsCcd;
}
