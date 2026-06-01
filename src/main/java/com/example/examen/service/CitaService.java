package com.example.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.examen.entity.Cita;
import com.example.examen.repository.CitaRepository;


@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    
    public List<Cita> listarTodos() {
        return citaRepository.findAll();
    }

   
    public Cita buscarPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> 
                new IllegalArgumentException("cita no encontrado con ID: " + id));
    }
  
    public Cita guardar(Cita cita) {
        return citaRepository.save(cita);
    }

    public void eliminar(Long id) {
        citaRepository.deleteById(id);
    }

  
}
