package com.ffeoe.ffeoe.controlador;

import com.ffeoe.ffeoe.dominio.Tecnologia;
import com.ffeoe.ffeoe.servicio.TecnologiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tecnologias")
@RequiredArgsConstructor
public class TecnologiaController {

    private final TecnologiaService tecnologiaService;

    @GetMapping
    public List<Tecnologia> getAll() {
        return tecnologiaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tecnologia> getById(@PathVariable Long id) {
        return tecnologiaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Tecnologia create(@RequestBody Tecnologia tecnologia) {
        return tecnologiaService.save(tecnologia);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tecnologia> update(@PathVariable Long id, @RequestBody Tecnologia tecnologia) {
        return tecnologiaService.findById(id)
                .map(existing -> {
                    tecnologia.setIdTecnologia(id);
                    return ResponseEntity.ok(tecnologiaService.save(tecnologia));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return tecnologiaService.findById(id)
                .map(existing -> {
                    tecnologiaService.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
