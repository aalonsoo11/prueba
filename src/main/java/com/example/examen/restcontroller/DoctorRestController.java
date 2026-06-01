package com.example.examen.restcontroller;

import com.example.examen.entity.Doctor;
import com.example.examen.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctores")
public class DoctorRestController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public List<Doctor> listarTodos() {
        return doctorService.listarTodos();
    }

    @PostMapping
    public Doctor crear(@RequestBody Doctor doctor) {
        return doctorService.guardar(doctor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> actualizar(@PathVariable Long id, @RequestBody Doctor doctorActualizado) {
        Doctor doctorExistente = doctorService.buscarPorId(id);
        
        if (doctorExistente != null) {
            doctorActualizado.setId(id);
            return ResponseEntity.ok(doctorService.guardar(doctorActualizado));
        }
        
        return ResponseEntity.notFound().build();
    }
}