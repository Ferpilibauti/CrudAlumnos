package com.bauti.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.profesor.ProfesorRequestDto;
import com.bauti.dtos.profesor.ProfesorResponseDto;
import com.bauti.entities.AsignacionDocente;
import com.bauti.entities.Profesor;
import com.bauti.exceptions.DuplicatedResourceException;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.ProfesorMapper;
import com.bauti.repositories.ProfesorRepository;
import com.bauti.services.ProfesorService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class ProfesorServiceImpl implements ProfesorService {

	private final ProfesorRepository repositorioProfesor;
	private final ProfesorMapper mapper;

	public ProfesorServiceImpl(ProfesorRepository repositorioProfesor, ProfesorMapper mapper) {
		this.repositorioProfesor = repositorioProfesor;
		this.mapper = mapper;
	}

	@Override
	public Page<ProfesorResponseDto> obtenerProfesores(Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "nYAp", "legajo");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		return repositorioProfesor.findAll(pageable).map(mapper::toResponseDTO);
	}

	@Override
	public ProfesorResponseDto obtenerProfesorPorId(Integer id) {
		return repositorioProfesor.findById(id)
				.map(mapper::toResponseDTO)
				.orElseThrow(() -> new ResourceNotFoundException("Este profesor no existe."));
	}

	@Override
	public boolean existePorIdProfesor(Integer id) {
		return repositorioProfesor.existsById(id);
	}

	@Override
	@Transactional
	public ProfesorResponseDto actualizacionParcialProfesor(Integer id, ProfesorRequestDto request) {
		return repositorioProfesor.findById(id).map(existente -> {
			Optional.ofNullable(request.nYAp()).ifPresent(existente::setnYAp);
			Optional.ofNullable(request.legajo()).ifPresent(existente::setLegajo);
			return mapper.toResponseDTO(repositorioProfesor.save(existente));
		}).orElseThrow(() -> new ResourceNotFoundException("Este profesor no existe."));
	}

	@Override
	@Transactional
	public ProfesorResponseDto borrarProfesor(Integer id) {
		Profesor aux = repositorioProfesor.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("El profesor no existe."));
		repositorioProfesor.deleteById(id);
		return mapper.toResponseDTO(aux);
	}

	@Override
	@Transactional
	public ProfesorResponseDto registrarProfesor(ProfesorRequestDto request) {
		if(repositorioProfesor.existsByLegajo(request.legajo()))
			throw new DuplicatedResourceException("Ya existe un profesor con este legajo.");
		
		Profesor nuevo = mapper.toEntity(request);
		nuevo.setAsignaciones(new ArrayList<AsignacionDocente>());
		
		return mapper.toResponseDTO(repositorioProfesor.save(nuevo));
	}
}