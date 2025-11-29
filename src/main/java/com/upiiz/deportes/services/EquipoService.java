package com.upiiz.deportes.services;

import com.upiiz.deportes.entities.Equipo;
import com.upiiz.deportes.repositories.EquipoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    public List<Equipo> findAll() {
        return equipoRepository.findAll();
    }

    public Optional<Equipo> findById(Long id) {
        return equipoRepository.findById(id);
    }

    @Transactional
    public Equipo save(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    @Transactional
    public Equipo update(Long id, Equipo equipoDetails) {
        return equipoRepository.findById(id).map(equipo -> {
            equipo.setNombre(equipoDetails.getNombre());
            equipo.setCiudad(equipoDetails.getCiudad());
            equipo.setLiga(equipoDetails.getLiga());
            equipo.setEntrenador(equipoDetails.getEntrenador());
            return equipoRepository.save(equipo);
        }).orElse(null);
    }

    @Transactional
    public void delete(Long id) {
        equipoRepository.deleteById(id);
    }
}