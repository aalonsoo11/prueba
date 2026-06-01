package com.example.examen.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.examen.entity.Doctor;
import com.example.examen.service.DoctorService;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/doctores")
public class DoctorController {


    @Autowired
    private DoctorService doctorService;

  
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("doctores", doctorService.listarTodos());
        return "doctores/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("Doctor", new Doctor());
        return "doctores/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("doctor") Doctor doctor,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "doctorres/form";
        }
        
      
        boolean esNuevo = doctor.getId() == null;
        doctorService.guardar(doctor);
        

        if (esNuevo) {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Doctor '" + doctor.getNombre() + "' creado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Doctor '" + doctor.getNombre() + "' actualizado correctamente.");
        }
        
        return "redirect:/doctores";
    }


   
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Doctor doctor = doctorService.buscarPorId(id);
        String nombreDoctor = doctor.getNombre();
        doctorService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito",
            "Doctor '" + nombreDoctor + "' eliminado correctamente.");
        return "redirect:/doctores";
    }
}
