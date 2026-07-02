package Agropacayales.valleGrande.repository;
import Agropacayales.valleGrande.model.MatriculaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaDetalleRepository extends JpaRepository<MatriculaDetalle, Integer> {}
