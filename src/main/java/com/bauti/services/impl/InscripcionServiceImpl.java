package com.bauti.services.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.inscripcion.InscripcionRequestDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;
import com.bauti.entities.Alumno;
import com.bauti.entities.Comision;
import com.bauti.entities.Inscripcion;
import com.bauti.exceptions.DuplicatedResourceException;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.InscripcionMapper;
import com.bauti.repositories.AlumnoRepository;
import com.bauti.repositories.ComisionRepository;
import com.bauti.repositories.InscripcionRepository;
import com.bauti.services.InscripcionService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class InscripcionServiceImpl implements InscripcionService {

	private final InscripcionRepository repositorioInscripcion;
	private final AlumnoRepository repositorioAlumno;
	private final ComisionRepository repositorioComision;
	private final InscripcionMapper mapper;
	
	public InscripcionServiceImpl(InscripcionRepository repositorioInscripcion, 
								  AlumnoRepository repositorioAlumno,
								  ComisionRepository repositorioComision,
								  InscripcionMapper mapper) {
		this.repositorioInscripcion = repositorioInscripcion;
		this.repositorioAlumno = repositorioAlumno;
		this.repositorioComision = repositorioComision;
		this.mapper = mapper;
	}

	@Override
	@Transactional
	public InscripcionResponseDto registrarInscripcion(InscripcionRequestDto request) {
		Alumno alumno = repositorioAlumno.findById(request.alumnoId())
				.orElseThrow(() -> new ResourceNotFoundException("Alumno no encontrado."));
		Comision comision = repositorioComision.findById(request.comisionId())
				.orElseThrow(() -> new ResourceNotFoundException("Comision no encontrada."));
		Integer idMateria = comision.getMateria().getId();
		
		boolean yaInscripto = repositorioInscripcion.existsByAlumno_idAndComision_Materia_id(request.alumnoId(), idMateria);
		
		if(yaInscripto) {
			throw new DuplicatedResourceException("El alumno ya estaba inscripto en esta materia");
		}
		
		Inscripcion nueva = new Inscripcion();
	    nueva.setAlumno(alumno);
	    nueva.setComision(comision);
	    nueva.setEstado("CURSANDO");
	    nueva.setNotaFinal(null);
	    
	    return mapper.toResponseDTO(repositorioInscripcion.save(nueva));
	}

	@Override
	public Page<InscripcionResponseDto> obtenerInscripcionesPorIdAlumno(Integer idAlumno, Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		return repositorioInscripcion.findByAlumno_Id(idAlumno, pageable).map(mapper::toResponseDTO);
	}

	@Override
	public Page<InscripcionResponseDto> obtenerInscripcionesPorIdMateria(Integer idMateria, Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		return repositorioInscripcion.findByComision_Materia_Id(idMateria, pageable).map(mapper::toResponseDTO);
	}

	@Override
	@Transactional
	public InscripcionResponseDto anularInscripcion(Integer idInscripcion) {
		Inscripcion borrable = repositorioInscripcion.findById(idInscripcion)
								.orElseThrow(() -> new ResourceNotFoundException("La inscripcion no existe."));
		if(borrable.getNotaFinal() != null) {
			throw new RuntimeException("No se puede anular una inscripcion que tiene nota final");
		}
		
		repositorioInscripcion.deleteById(idInscripcion);
		return mapper.toResponseDTO(borrable);
	}
}