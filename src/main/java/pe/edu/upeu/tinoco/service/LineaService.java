package pe.edu.upeu.tinoco.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.tinoco.dto.LineaResponse;
import pe.edu.upeu.tinoco.repository.LineaRepository;
@Service @RequiredArgsConstructor @Transactional(readOnly=true)
public class LineaService {
    private final LineaRepository repository;
    public List<LineaResponse> listar() {
        return repository.findByActivoTrueOrderByNombreAsc().stream()
            .map(c->new LineaResponse(c.getId(),c.getNombre())).toList();
    }
}
