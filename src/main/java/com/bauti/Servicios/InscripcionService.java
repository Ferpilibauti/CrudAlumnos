package com.bauti.Servicios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.Entidades.Inscripcion;

public interface InscripcionService {
	
	public Inscripcion registrarInscripcion(Integer idAlumno, Integer idComision);
	
	public Page<Inscripcion> obtenerInscripcionesPorIdAlumno(Integer idAlumno, Pageable pageable);
	
	public Page<Inscripcion> obtenerInscripcionesPorIdMateria(Integer idMateria, Pageable pageable);
	
	public Inscripcion anularInscripcion(Integer idInscripcion);
}