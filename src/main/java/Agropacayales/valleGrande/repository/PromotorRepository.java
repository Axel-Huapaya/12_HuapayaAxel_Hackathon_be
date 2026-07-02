package Agropacayales.valleGrande.repository;
import Agropacayales.valleGrande.model.Promotor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotorRepository extends JpaRepository<Promotor, Integer> {}
