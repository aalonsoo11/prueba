package com.example.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.examen.entity.Doctor;
import com.example.examen.repository.DoctorRepository;


@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    
    public List<Doctor> listarTodos() {
        return doctorRepository.findAll();
    }

   
    public Doctor buscarPorId(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> 
                new IllegalArgumentException("Doctor no encontrado con ID: " + id));
    }
  
    public Doctor guardar(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public void eliminar(Long id) {
        doctorRepository.deleteById(id);
    }

  
}
