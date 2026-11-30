package pe.edu.upeu.tinoco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.tinoco.entity.Linea;
public interface LineaRepository extends JpaRepository<Linea,Long> {
    java.util.List<Linea> findByActivoTrueOrderByNombreAsc();
}
