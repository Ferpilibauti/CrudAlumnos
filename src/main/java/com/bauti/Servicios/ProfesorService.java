package com.bauti.Servicios;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.Entidades.Profesor;


public interface ProfesorService {
	
	Page<Profesor> obtenerProfesores(Pageable pageable);
	
	Profesor obtenerProfesorPorId(Integer id);
	
	boolean existePorIdProfesor(Integer id);
	
	Profesor registrarProfesor(String nYAp, String legajo);
	
	Profesor actualizacionParcialProfesor(Integer id, Profesor profesor);
	
	Profesor borrarProfesor(Integer id); 
}

