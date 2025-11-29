package com.upiiz.deportes.services;

import com.upiiz.deportes.entities.Jugador;
import com.upiiz.deportes.repositories.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public List<Jugador> findAll() {
        return jugadorRepository.findAll();
    }

    public Optional<Jugador> findById(Long id) {
        return jugadorRepository.findById(id);
    }

    @Transactional
    public Jugador save(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    @Transactional
    public Jugador update(Long id, Jugador jugadorDetails) {
        return jugadorRepository.findById(id).map(jugador -> {
            jugador.setNombre(jugadorDetails.getNombre());
            jugador.setNumero(jugadorDetails.getNumero());
            jugador.setPosicion(jugadorDetails.getPosicion());
            jugador.setEquipo(jugadorDetails.getEquipo());
            return jugadorRepository.save(jugador);
        }).orElse(null);
    }

    @Transactional
    public void delete(Long id) {
        jugadorRepository.deleteById(id);
    }
}