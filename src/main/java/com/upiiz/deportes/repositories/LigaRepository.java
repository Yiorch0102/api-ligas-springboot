package com.upiiz.deportes.repositories;

import com.upiiz.deportes.entities.Liga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LigaRepository extends JpaRepository<Liga, Long> {

}