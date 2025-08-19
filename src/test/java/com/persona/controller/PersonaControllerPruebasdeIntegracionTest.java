package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.persona.modelo.Persona;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasdeIntegracionTest {

	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		/*
		 * AGREGAR CONFIGURACION INICIAL ANTES DE CADA PRUEBA(OPCIONAL)
		 * POR EJEMPLO: LIMPIAR LA BD, CREAR DATOS DE PRUEBA, ETC...
		 */
	}
	
	
	@Test
	public void testListarPersonas() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		.andExpect(status().isOk()) //ESPERA EL CODIGO 200 OK
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray()) //ASEGURA QUE LA RESPUESTA SEA UN ARREGLO
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty()); //ASEGURA QUE LA RESPUESTA NO ESTE VACIA
	}
	
	@Test
	public void testAgregarPersona() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("ANGULAR CORREGIDO");
		persona.setTelefono("221");
		
		mockMvc.perform(MockMvcRequestBuilders
				.post("/personas")
				.contentType("application/json")
				.content("{\"nombre\":\"ANGULAR CORREGIDO\",\"telefono\":\"221\"}"))
		.andExpect(status().isCreated()) //ESPERA UN CODIGO 201 CREATED
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("ANGULAR CORREGIDO"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("221"));
	}
	
	@Test
	public void testgetPersonaById() throws Exception {
		//SIMULA QUE EXISTE LA PERSONA CON ID 164 EN LA BD
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/164"))
		//ESPERA CODIGO 200 OK
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(164));
	}
	
	@Test
	public void testModificarPersona() throws Exception {
		//SIMULA QUE EXISTE LA PERSONA CON ID 164 EN LA BD
		mockMvc.perform(MockMvcRequestBuilders
				.put("/personas/164")
				.contentType("application/json")
				.content("{\"nombre\":\"ANGULAR CORREGIDO\",\"telefono\":\"221\"}"))
		.andExpect(status().isCreated()) //ESPERA UN CODIGO 201 CREATED
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("ANGULAR CORREGIDO"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("221"));
	}
	
	@Test
	public void testeliminarPersona() throws Exception{
		//SIMULA QUE EXISTE LA PERSONA CON ID 164 EN LA BD
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/164"))
		//ESPERA UN CODIGO 200 CREATED
		.andExpect(status().isOk());
	}
}