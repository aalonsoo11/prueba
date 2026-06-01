package com.example.examen.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // <-- Muy importante: usar @Controller, NO @RestController
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        // Esto redirigirá automáticamente a tu controlador de citas
        return "redirect:/citas"; 
        
        // (Nota: cambia "/citas" por la ruta exacta que use tu CitaController)
    }
}