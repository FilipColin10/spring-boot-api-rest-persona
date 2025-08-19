package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebasUnitarias {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private IPersonaService service;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	/*
	 * CONFIGURACIÓN DEL METODO TEST
	 */
	
	@TestConfiguration
	static class TestConfig{
		@Bean
		IPersonaService personaService() {
			return Mockito.mock(IPersonaService.class);
		}
	}
	
	/*
	 * TEST DEL RECURSO GET: listar
	 */
	@Test
	void testlisALLPersonas() throws Exception{
		Persona p1 = new Persona();
		p1.setId(164);
		p1.setNombre("ANGULAR CORREGIDO");
		p1.setTelefono("221");
		
		//Persona p2 = new Persona();
		//p1.setId(165);
		//p1.setNombre("FELIPE");
		//p1.setTelefono("01-800");
		
		Mockito.when(service.listPersonas()).thenReturn(Arrays.asList(p1));
		
		//PRUEBA UNITARIA: COMPRUEBA EL CORRECTO FUNCIONAMIENTO
		
		mockMvc.perform(get("/personas/listar")).andExpect(status().isOk())
		.andExpect(jsonPath("$[0].nombre").value("ANGULAR CORREGIDO"))
		.andExpect(jsonPath("$[0].telefono").value("221"));
		//.andExpect(jsonPath("$[1].nombre").value("FELIPE"))
		//.andExpect(jsonPath("$[1].telefono").value("01-800"));
	}
	/*
	 * TEST DEL RECURSO POST
	 */
	@Test
	void testAgregarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(164);
		p1.setNombre("ANGULAR CORREGIDO");
		p1.setTelefono("221");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(post("/personas")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.nombre").value("ANGULAR CORREGIDO"))
				.andExpect(jsonPath("$.telefono").value("221"));
	}
	/*
	 * TEST DEL RECURSO PUT
	 */
	@Test
	void testModificarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(164);
		p1.setNombre("ANGULAR CORREGIDO");
		p1.setTelefono("221");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(put("/personas/164")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.nombre").value("ANGULAR CORREGIDO"))
				.andExpect(jsonPath("$.telefono").value("221"));
	}
	/*
	 * TEST DEL RECURSO POST
	 */
	@Test
	void testgetPersonaById() throws Exception{
		Persona p1 = new Persona();
		p1.setId(164);
		p1.setNombre("ANGULAR CORREGIDO");
		p1.setTelefono("221");
		
		Mockito.when(service.getPersonaById(164)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(get("/personas/164"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nombre").value("ANGULAR CORREGIDO"))
				.andExpect(jsonPath("$.telefono").value("221"));
	}
	
	@Test
	void testgetPersonaByIdNotFound() throws Exception{
		Mockito.when(service.getPersonaById(1000)).thenReturn(Optional.empty());
		
		mockMvc.perform(get("/personas/1000"))
		.andExpect(status().isNotFound());
	}
	
	@Test
	void testeliminarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(164);
		p1.setNombre("ANGULAR CORREGIDO");
		p1.setTelefono("221");
		
		Mockito.when(service.getPersonaById(164)).thenReturn(Optional.of(p1));
		Mockito.doNothing().when(service).deletePersona(164);
		
		mockMvc.perform(delete("/personas/164"))
				.andExpect(status().isOk());
	}
	
	@Test
	void testeliminarPersonaNotFound() throws Exception{
		Mockito.when(service.getPersonaById(1000)).thenReturn(Optional.empty());
		
		mockMvc.perform(delete("/personas/1000"))
		.andExpect(status().isNotFound());
	}
}