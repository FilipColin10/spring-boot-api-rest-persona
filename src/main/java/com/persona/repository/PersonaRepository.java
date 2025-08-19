package com.persona.repository;

import org.springframework.data.repository.CrudRepository;

import com.persona.modelo.Persona;

/*
 * INTEGER: OBJECT JAVA, CONVIERTE LOS DATOS BYTES = URI.
 * 
 */

public interface PersonaRepository extends CrudRepository<Persona, Integer>{
	
	
}
