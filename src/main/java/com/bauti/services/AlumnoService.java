package com.bauti.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.dtos.alumno.AlumnoRequestDto;
import com.bauti.dtos.alumno.AlumnoResponseDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;


public interface AlumnoService {
		
	Page<AlumnoResponseDto> obtenerAlumnos(Pageable pageable);
	
	AlumnoResponseDto obtenerAlumnoPorId(Integer id);
	
	boolean existePorIdAlumno(Integer id);
	
	AlumnoResponseDto registrarAlumno(AlumnoRequestDto alumno);
	
	AlumnoResponseDto actualizacionParcialAlumno(Integer id, AlumnoRequestDto alumno);
	
	void borrarAlumno(Integer id); 
	
	List<InscripcionResponseDto> obtenerMateriasPorId(Integer id);
}
