package pe.edu.upeu.tinoco.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.tinoco.dto.LineaResponse;
import pe.edu.upeu.tinoco.service.LineaService;
@RestController @RequestMapping("/api/v1/lineas") @RequiredArgsConstructor
public class LineaController {
    private final LineaService service;
    @GetMapping public List<LineaResponse> listar() { return service.listar(); }
}
