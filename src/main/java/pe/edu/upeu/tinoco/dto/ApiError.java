package pe.edu.upeu.tinoco.dto;

import java.time.LocalDateTime;
import java.util.Map;
public record ApiError(LocalDateTime timestamp, int status, String mensaje,
                       String ruta, Map<String,String> campos) {}
