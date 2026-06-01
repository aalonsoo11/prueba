	package com.example.examen.integration;

import static org.hamcrest.Matchers.hasItem;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.examen.entity.Cita;
import com.example.examen.entity.Doctor;
import com.example.examen.service.DoctorService;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test") // Utiliamos la configuracion de test en test/resources/ para usar H2 (test en memoria)
public class DoctorIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DoctorService doctorService; 
    
    @Test
    @DisplayName("Test 1: Flujo completo API REST")
    public void testFlujoCompletoAPI() throws Exception {
    	
    	//Creamos los objetos para probar en el test
        Doctor david = new Doctor("David", "Especialidad1", "645454982", "david@gamil.com", "consultorio1",1);
        Cita h1 = new Cita(1, "paula", "2025-12-20", "20:00", "Dolor de muela");

        // Guardar via REST
        mockMvc.perform(post("/api/doctores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(david)))
                .andExpect(status().isOk());

        // Listar via REST
        mockMvc.perform(get("/api/doctores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].nombre").value(hasItem("David")));
    }

   
    @Test
    @DisplayName("Test 2: Guardado directo Mark y Carry")
    public void testCreacionChuckYWilsonDirecto() {
        //Crear objetos
        Doctor Mark = new Doctor("Mark", "Especialidad1", "647484938", "mark@gmail.com", "consultorio1", 1);
        Doctor Carry = new Doctor("Carry", "Especialidad2", "474839483", "carry@gmail.com", "consultorio2", 2);

        // Guardar directamente usando el service (Capa MVC) va directo a la lógica de Spring
        Doctor guardadoMark = doctorService.guardar(Mark);
        Doctor guardadoCarry = doctorService.guardar(Carry);

        // Comprobar que se han generado id (están en la base de datos H2)
        assertNotNull(guardadoMark.getId(), "Mark deberia tener un ID asignado por H2");
        assertNotNull(guardadoCarry.getId(), "Carry deberia tener un ID asignado por H2");
        
        // Comprobar que ambos existen en el listado del servicio
        boolean existenAmbos = doctorService.listarTodos().stream()
                .anyMatch(n -> n.getNombre().equals("Mark")) &&
                doctorService.listarTodos().stream()
                .anyMatch(n -> n.getNombre().equals("Carry"));

        assert(existenAmbos);
    }
}