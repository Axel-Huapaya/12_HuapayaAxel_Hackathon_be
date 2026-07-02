package Agropacayales.valleGrande.repository;
import Agropacayales.valleGrande.model.CarreraCursoDocente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarreraCursoDocenteRepository extends JpaRepository<CarreraCursoDocente, Integer> {}
