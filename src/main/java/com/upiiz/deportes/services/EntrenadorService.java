package com.upiiz.deportes.services;

import com.upiiz.deportes.entities.Entrenador;
import com.upiiz.deportes.repositories.EntrenadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Entrenador> findAll() {
        return entrenadorRepository.findAll();
    }

    public Optional<Entrenador> findById(Long id) {
        return entrenadorRepository.findById(id);
    }

    @Transactional
    public Entrenador save(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    @Transactional
    public Entrenador update(Long id, Entrenador entrenadorDetails) {
        return entrenadorRepository.findById(id).map(entrenador -> {
            entrenador.setNombre(entrenadorDetails.getNombre());
            entrenador.setExperiencia(entrenadorDetails.getExperiencia());
            entrenador.setNacionalidad(entrenadorDetails.getNacionalidad());
            return entrenadorRepository.save(entrenador);
        }).orElse(null);
    }

    @Transactional
    public void delete(Long id) {
        entrenadorRepository.deleteById(id);
    }
}