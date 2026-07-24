package com.bauti.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.dtos.inscripcion.InscripcionRequestDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;

public interface InscripcionService {
	
	public InscripcionResponseDto registrarInscripcion(InscripcionRequestDto request);
	
	public Page<InscripcionResponseDto> obtenerInscripcionesPorIdAlumno(Integer idAlumno, Pageable pageable);
	
	public Page<InscripcionResponseDto> obtenerInscripcionesPorIdMateria(Integer idMateria, Pageable pageable);
	
	public InscripcionResponseDto anularInscripcion(Integer idInscripcion);
}