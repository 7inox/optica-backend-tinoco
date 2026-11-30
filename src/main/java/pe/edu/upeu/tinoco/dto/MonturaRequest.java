package pe.edu.upeu.tinoco.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import pe.edu.upeu.tinoco.entity.Material;
public record MonturaRequest(
    @NotBlank(message="El código es obligatorio")
    @Size(max=15, message="El código admite hasta 15 caracteres") String codigo,
    @NotBlank(message="El modelo es obligatorio")
    @Size(max=100, message="El modelo admite hasta 100 caracteres") String modelo,
    @NotNull(message="El material es obligatorio") Material material,
    @NotNull(message="El precio es obligatorio")
    @DecimalMin(value="0", inclusive=false, message="El precio debe ser mayor que 0")
    @Digits(integer=8, fraction=2, message="El precio admite hasta 8 enteros y 2 decimales") BigDecimal precio,
    @NotNull(message="El stock es obligatorio")
    @Min(value=0, message="El stock no puede ser negativo") Integer stock,
    @NotNull(message="La línea es obligatoria") Long lineaId
) {}
