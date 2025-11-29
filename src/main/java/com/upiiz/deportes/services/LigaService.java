package com.upiiz.deportes.services;

import com.upiiz.deportes.entities.Liga;
import com.upiiz.deportes.repositories.LigaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LigaService {

    private final LigaRepository ligaRepository;

    public LigaService(LigaRepository ligaRepository) {
        this.ligaRepository = ligaRepository;
    }

    // Obtener todas las ligas
    public List<Liga> findAll() {
        return ligaRepository.findAll();
    }

    // Obtener por ID
    public Optional<Liga> findById(Long id) {
        return ligaRepository.findById(id);
    }

    // Guardar una nueva liga
    @Transactional
    public Liga save(Liga liga) {
        return ligaRepository.save(liga);
    }

    // Actualizar liga existente
    @Transactional
    public Liga update(Long id, Liga ligaDetails) {
        return ligaRepository.findById(id).map(liga -> {
            liga.setNombre(ligaDetails.getNombre());
            liga.setPais(ligaDetails.getPais());
            liga.setTemporada(ligaDetails.getTemporada());
            return ligaRepository.save(liga);
        }).orElse(null);
    }

    // Eliminar
    @Transactional
    public void delete(Long id) {
        ligaRepository.deleteById(id);
    }
}