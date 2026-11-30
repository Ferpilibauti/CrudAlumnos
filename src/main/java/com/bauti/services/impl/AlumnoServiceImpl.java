package com.bauti.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.alumno.AlumnoRequestDto;
import com.bauti.dtos.alumno.AlumnoResponseDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;
import com.bauti.entities.Alumno;
import com.bauti.entities.Inscripcion;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.AlumnoMapper;
import com.bauti.mappers.InscripcionMapper;
import com.bauti.repositories.AlumnoRepository;
import com.bauti.services.AlumnoService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class AlumnoServiceImpl implements AlumnoService {
	private AlumnoRepository repositorio;
	private AlumnoMapper mapper;
	private InscripcionMapper inscripcionMapper;

	public AlumnoServiceImpl(AlumnoRepository repositorio, AlumnoMapper mapper, InscripcionMapper inscripcionMapper) {
		this.repositorio = repositorio;
		this.mapper = mapper;
		this.inscripcionMapper = inscripcionMapper;
	}

	public Page<AlumnoResponseDto> obtenerAlumnos(Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "nYAp", "historiaAcademica.id", "universidad");
	    PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		Page<Alumno> alumnosPage = repositorio.findAll(pageable);
		return alumnosPage.map(alumno -> mapper.toResponseDTO(alumno));
	}

	@Override
	public AlumnoResponseDto obtenerAlumnoPorId(Integer id) {
		return repositorio.findById(id).map(alumno -> mapper.toResponseDTO(alumno))
				.orElseThrow(() -> new ResourceNotFoundException("El alumno no existe."));
	}

	public boolean existePorIdAlumno(Integer id) {
		return this.repositorio.existsById(id);
	}

	@Transactional
	@Override
	public void borrarAlumno(Integer id) {
		repositorio.deleteById(id);
	}

	@Transactional
	@Override
	public AlumnoResponseDto registrarAlumno(AlumnoRequestDto alumno) {
		Alumno temp = mapper.toEntity(alumno);
		temp.setHistoriaAcademica(new ArrayList<Inscripcion>());
		Alumno nuevo = repositorio.save(temp);
		return mapper.toResponseDTO(nuevo);
	}

	@Transactional
	@Override
	public AlumnoResponseDto actualizacionParcialAlumno(Integer id, AlumnoRequestDto alumnoDTO) {
		return repositorio.findById(id).map(alumnoExistente -> {
			Optional.ofNullable(alumnoDTO.nYAp()).ifPresent(alumnoExistente::setNYAp);
			Optional.ofNullable(alumnoDTO.universidad()).ifPresent(alumnoExistente::setUniversidad);
			return mapper.toResponseDTO(repositorio.save(alumnoExistente));
		}).orElseThrow(() -> new ResourceNotFoundException("No existe este Alumno con el ID indicado."));
	}

	@Transactional(readOnly = true)
	@Override
	public List<InscripcionResponseDto> obtenerMateriasPorId(Integer id) {
		return this.repositorio.findById(id)
				.map(alumnoExistente -> 
					alumnoExistente.getHistoriaAcademica()
						.stream() 
						.map(inscripcionMapper::toResponseDTO) 
						.toList() 
				)
				.orElseThrow(() -> new ResourceNotFoundException("No existe este Alumno"));
	}
}
