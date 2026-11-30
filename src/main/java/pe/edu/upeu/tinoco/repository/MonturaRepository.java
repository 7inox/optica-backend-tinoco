package pe.edu.upeu.tinoco.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.tinoco.entity.Montura;
public interface MonturaRepository extends JpaRepository<Montura,Long> {
    boolean existsByCodigo(String codigo);
    boolean existsByCodigoAndIdNot(String codigo, Long id);
}
