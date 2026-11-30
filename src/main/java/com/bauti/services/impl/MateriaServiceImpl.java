package com.bauti.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.materia.MateriaRequestDto;
import com.bauti.dtos.materia.MateriaResponseDto;
import com.bauti.entities.Materia;
import com.bauti.exceptions.DuplicatedResourceException;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.MateriaMapper;
import com.bauti.repositories.MateriaRepository;
import com.bauti.services.MateriaService;

@Service
public class MateriaServiceImpl implements MateriaService {

	private final MateriaRepository repositorio;
	private final MateriaMapper mapper;
	
	public MateriaServiceImpl(MateriaRepository repositorio, MateriaMapper mapper) {
		this.repositorio = repositorio;
		this.mapper = mapper;
	}

	@Override
	public List<MateriaResponseDto> obtenerMaterias() {
		return StreamSupport.stream(repositorio.findAll().spliterator(), false)
				.map(mapper::toResponseDTO)
				.toList();
	}

	@Override
	public MateriaResponseDto obtenerMateriaPorId(Integer id) {
		return repositorio.findById(id)
				.map(mapper::toResponseDTO)
				.orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada."));
	}

	@Override
	public boolean existePorIdMateria(Integer id) {
		return repositorio.existsById(id);
	}

	@Override
	@Transactional
	public MateriaResponseDto salvarMateria(MateriaRequestDto request) {
		if(repositorio.existsByCodigo(request.codigo())) {
			throw new DuplicatedResourceException("El codigo ya existe.");
		}
		Materia nueva = mapper.toEntity(request);
		return mapper.toResponseDTO(repositorio.save(nueva));
	}

	@Override
	@Transactional
	public MateriaResponseDto actualizacionParcialMateria(Integer id, MateriaRequestDto materia) {
		return repositorio.findById(id).map(materiaExistente -> {
			Optional.ofNullable(materia.cargaHoraria()).ifPresent(materiaExistente::setCargaHoraria);
			Optional.ofNullable(materia.codigo()).ifPresent(materiaExistente::setCodigo);
			Optional.ofNullable(materia.nombre()).ifPresent(materiaExistente::setNombre);
			return mapper.toResponseDTO(repositorio.save(materiaExistente));
		}).orElseThrow(() -> new ResourceNotFoundException("No existe esta Materia"));
	}

	@Override
	@Transactional
	public void borrarMateria(Integer id) {
		repositorio.deleteById(id);
	}
}