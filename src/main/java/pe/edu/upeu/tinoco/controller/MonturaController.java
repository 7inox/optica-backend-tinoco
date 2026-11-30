package pe.edu.upeu.tinoco.controller;

import java.net.URI;
import java.util.List;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.tinoco.dto.*;
import pe.edu.upeu.tinoco.service.MonturaService;
@RestController @RequestMapping("/api/v1/monturas") @RequiredArgsConstructor
public class MonturaController {
    private final MonturaService service;
    @GetMapping
    public List<MonturaResponse> listar(@RequestParam(required=false) Long lineaId) { return service.listar(lineaId); }
    @GetMapping("/{id}")
    public MonturaResponse obtener(@PathVariable Long id) { return service.obtener(id); }
    @PostMapping
    public ResponseEntity<MonturaResponse> registrar(@Valid @RequestBody MonturaRequest r) {
        MonturaResponse p=service.registrar(r);
        return ResponseEntity.created(URI.create("/api/v1/monturas/"+p.id())).body(p);
    }
    @PutMapping("/{id}")
    public MonturaResponse editar(@PathVariable Long id,@Valid @RequestBody MonturaRequest r) { return service.editar(id,r); }

    @GetMapping("/stock-bajo")
    public List<MonturaResponse> stockBajo(@RequestParam(defaultValue="10") int minimo) { return service.stockBajo(minimo); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> baja(@PathVariable Long id) { service.darDeBaja(id); return ResponseEntity.noContent().build(); }

}
