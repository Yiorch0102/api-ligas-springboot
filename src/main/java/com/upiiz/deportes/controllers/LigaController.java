package com.upiiz.deportes.controllers;

import com.upiiz.deportes.entities.Liga;
import com.upiiz.deportes.services.LigaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ligas")
public class LigaController {

    private final LigaService ligaService;

    public LigaController(LigaService ligaService) {
        this.ligaService = ligaService;
    }

    @GetMapping
    public ResponseEntity<List<Liga>> listarLigas() {
        return ResponseEntity.ok(ligaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Liga> obtenerLiga(@PathVariable Long id) {
        return ligaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Liga> crearLiga(@RequestBody Liga liga) {
        return ResponseEntity.ok(ligaService.save(liga));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Liga> actualizarLiga(@PathVariable Long id, @RequestBody Liga liga) {
        Liga updated = ligaService.update(id, liga);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLiga(@PathVariable Long id) {
        ligaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}