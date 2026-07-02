package Agropacayales.valleGrande.repository;
import Agropacayales.valleGrande.model.MatriculaCabecera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaCabeceraRepository extends JpaRepository<MatriculaCabecera, Integer> {
    boolean existsByEstudianteIdEstudianteAndCarreraIdCarreraAndPeriodoAndDeletedAtIsNull(
        Integer idEstudiante, Integer idCarrera, String periodo);
}
