package com.example.examen.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.examen.entity.Cita;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    
}
