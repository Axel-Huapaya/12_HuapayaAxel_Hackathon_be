package Agropacayales.valleGrande.repository;
import Agropacayales.valleGrande.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
    Optional<Estudiante> findByDniOrCorreo(String dni, String correo);
}
