package pe.edu.upeu.tinoco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import pe.edu.upeu.tinoco.entity.Montura;
public interface MonturaRepository extends JpaRepository<Montura,Long> {
    boolean existsByCodigo(String codigo);
    boolean existsByCodigoAndIdNot(String codigo, Long id);
    @Query("select p from Montura p join fetch p.linea where (:lineaId is null or p.linea.id=:lineaId) order by p.id")
    List<Montura> listarPorLinea(Long lineaId);
    @Query("select p from Montura p join fetch p.linea where p.activo=true and p.stock < :minimo order by p.stock, p.id")
    List<Montura> stockBajo(int minimo);
}
