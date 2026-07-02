package Agropacayales.valleGrande.service;
import Agropacayales.valleGrande.dto.request.MatriculaRequestDto;
import Agropacayales.valleGrande.model.MatriculaCabecera;
import java.util.List;

public interface MatriculaService {
    MatriculaCabecera registrar(MatriculaRequestDto req);
    List<MatriculaCabecera> listarActivas();
    void eliminarLogico(Integer id);
}
