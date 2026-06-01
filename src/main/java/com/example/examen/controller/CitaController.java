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

import com.example.examen.entity.Cita;
import com.example.examen.service.CitaService;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/citas")
public class CitaController {


    @Autowired
    private CitaService citaService;

  
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listarTodos());
        return "citas/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("Cita", new Cita());
        return "citas/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("cita") Cita cita,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "citas/form";
        }
        
      
        boolean esNuevo = cita.getId() == null;
        citaService.guardar(cita);
        

        if (esNuevo) {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Cita con '" + cita.getPaciente() + "' creado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Cita con '" + cita.getPaciente() + "' actualizado correctamente.");
        }
        
        return "redirect:/citas";
    }


   
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Cita cita = citaService.buscarPorId(id);
        String nombreDoctor = cita.getPaciente();
        citaService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito",
            "Cita '" + nombreDoctor + "' eliminado correctamente.");
        return "redirect:/citas";
    }
}
