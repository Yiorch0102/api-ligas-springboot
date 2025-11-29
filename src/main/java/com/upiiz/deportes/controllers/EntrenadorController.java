package com.upiiz.deportes.controllers;

import com.upiiz.deportes.entities.Entrenador;
import com.upiiz.deportes.services.EntrenadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    public EntrenadorController(EntrenadorService entrenadorService) {
        this.entrenadorService = entrenadorService;
    }

    @GetMapping
    public ResponseEntity<List<Entrenador>> listarEntrenadores() {
        return ResponseEntity.ok(entrenadorService.findAll());
    }

    @PostMapping
    public ResponseEntity<Entrenador> crearEntrenador(@RequestBody Entrenador entrenador) {
        return ResponseEntity.ok(entrenadorService.save(entrenador));
    }
}