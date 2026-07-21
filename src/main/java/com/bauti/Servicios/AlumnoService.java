package com.bauti.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.Entidades.Alumno;
import com.bauti.Entidades.Inscripcion;


public interface AlumnoService {
		
	Page<Alumno>  obtenerAlumnos(Pageable pageable);
	
	Optional<Alumno> obtenerAlumnoPorId(Integer id);
	
	boolean existePorIdAlumno(Integer id);
	
	Alumno registrarAlumno(String nYAp, String universidad);
	
	Alumno actualizacionParcialAlumno(Integer id, Alumno alumno);
	
	void borrarAlumno(Integer id); 
	
	List<Inscripcion> obtenerMateriasPorId(Integer id);
}
