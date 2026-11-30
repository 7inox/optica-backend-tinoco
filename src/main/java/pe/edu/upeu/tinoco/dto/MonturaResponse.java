package pe.edu.upeu.tinoco.dto;

import java.math.BigDecimal;
import pe.edu.upeu.tinoco.entity.Material;
public record MonturaResponse(Long id, String codigo, String modelo, Material material,
    BigDecimal precio, Integer stock, boolean activo, Long lineaId, String lineaNombre) {}
