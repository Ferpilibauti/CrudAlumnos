package com.bauti.Servicios.Impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bauti.Entidades.Alumno;
import com.bauti.Entidades.Comision;
import com.bauti.Entidades.Inscripcion;
import com.bauti.Repositorios.AlumnoRepository;
import com.bauti.Repositorios.ComisionRepository;
import com.bauti.Repositorios.InscripcionRepository;
import com.bauti.Servicios.InscripcionService;
import com.bauti.utilities.PaginacionUtil;

import jakarta.transaction.Transactional;

@Service
public class InscripcionServiceImpl implements InscripcionService{

	private InscripcionRepository repositorioInscripcion;
	private AlumnoRepository repositorioAlumno;
	private ComisionRepository repositorioComision;
	
	public InscripcionServiceImpl(InscripcionRepository repositorioInscripcion, 
								  AlumnoRepository repositorioAlumno,
								  ComisionRepository repositorioComision) {
		this.repositorioInscripcion = repositorioInscripcion;
		this.repositorioAlumno = repositorioAlumno;
		this.repositorioComision = repositorioComision;
	}

	@Override
	@Transactional
	public Inscripcion registrarInscripcion(Integer idAlumno, Integer idComision) {
		Alumno alumno = repositorioAlumno.findById(idAlumno)
				.orElseThrow(() -> new RuntimeException("Alumno no encontrado."));
		Comision comision = repositorioComision.findById(idComision)
				.orElseThrow(() -> new RuntimeException("Comision no encontrada."));
		Integer idMateria = comision.getMateria().getId();
		
		boolean yaInscripto = repositorioInscripcion.existsByAlumno_idAndComision_Materia_id(idAlumno, idMateria);
		
		if(yaInscripto) {
			throw new RuntimeException("El alumno ya estaba inscripto en esta materia");
		}
		
		Inscripcion nueva = new Inscripcion();
	    nueva.setAlumno(alumno);
	    nueva.setComision(comision);
	    nueva.setEstado("CURSANDO");
	    nueva.setNotaFinal(null);
	    
	    return repositorioInscripcion.save(nueva);
	}

	@Override
	public Page<Inscripcion> obtenerInscripcionesPorIdAlumno(Integer idAlumno, Pageable pageable) {
		
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		Page<Inscripcion> inscripciones = repositorioInscripcion.findByAlumno_Id(idAlumno, pageable);
		return inscripciones;
	}

	@Override
	public Page<Inscripcion> obtenerInscripcionesPorIdMateria(Integer idMateria, Pageable pageable) {
		
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		Page<Inscripcion> inscripciones = repositorioInscripcion.findByComision_Materia_Id(idMateria, pageable);
		return inscripciones;
	}

	@Override
	@Transactional
	public Inscripcion anularInscripcion(Integer idInscripcion) {
		Inscripcion borrable = repositorioInscripcion.findById(idInscripcion)
								.orElseThrow(() -> new RuntimeException("La inscripcion no existe."));
		if(borrable.getNotaFinal() != null) {
			throw new RuntimeException("No se puede anular una inscripcion que tiene nota final");
		}
		
		repositorioInscripcion.deleteById(idInscripcion);
		return borrable;
	}

}
