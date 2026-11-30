package com.bauti.services.impl;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.asignacion.AsignacionRequestDto;
import com.bauti.dtos.asignacion.AsignacionResponseDto;
import com.bauti.dtos.comision.ComisionRequestDto;
import com.bauti.entities.AsignacionDocente;
import com.bauti.entities.Comision;
import com.bauti.entities.Profesor;
import com.bauti.exceptions.DuplicatedResourceException;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.AsignacionMapper;
import com.bauti.repositories.AsignacionRepository;
import com.bauti.repositories.ComisionRepository;
import com.bauti.repositories.ProfesorRepository;
import com.bauti.services.AsignacionService;

@Service
public class AsignacionServiceImpl implements AsignacionService{

	
	private AsignacionRepository repositorioAsignacion;
	
	private ProfesorRepository repositorioProfesor;
	
	private ComisionRepository repositorioComision;
	
	private AsignacionMapper asignacionMapper;
	
	public AsignacionServiceImpl(AsignacionRepository repositorioAsignacion, ProfesorRepository repositorioProfesor,
			ComisionRepository repositorioComision, AsignacionMapper asignacionMapper) {
		super();
		this.repositorioAsignacion = repositorioAsignacion;
		this.repositorioProfesor = repositorioProfesor;
		this.repositorioComision = repositorioComision;
		this.asignacionMapper = asignacionMapper;
	}

	@Override
	public List<AsignacionResponseDto> obtenerAsignacionesPorDocente(Integer idProfesor) {
		return StreamSupport.stream(repositorioAsignacion.findAllByProfesor_Id(idProfesor).spliterator(), false)
				.map(asignacionMapper::toResponseDTO)
				.toList();
	}

	@Override
	public List<AsignacionResponseDto> obtenerAsignacionesPorComision(Integer idComision) {
		return StreamSupport.stream(repositorioAsignacion.findAllByComision_Id(idComision).spliterator(), false)
				.map(asignacionMapper::toResponseDTO)
				.toList();
	}

	@Override
	public AsignacionResponseDto obtenerAsignacionPorId(Integer id) {
		return asignacionMapper.toResponseDTO(repositorioAsignacion.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No existe Asignacion con ese Id."))); 
	}

	//BUG Que pasa si el dato externo (profesor o comision) nuevo no existe? buscarla antes de ingresar datos
	@Override
	@Transactional
	public AsignacionResponseDto actualizacionParcialAsignacion(Integer id, ComisionRequestDto comision) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional
	public AsignacionResponseDto borrarAsignacion(Integer id) {
		AsignacionDocente asignacion = this.repositorioAsignacion.findById(id).orElseThrow(()-> new RuntimeException("No existe esta asignacion."));
		repositorioAsignacion.deleteById(id);
		return asignacionMapper.toResponseDTO(asignacion);
	}

	@Override
	@Transactional
	public AsignacionResponseDto registrarAsignacion(AsignacionRequestDto asignacion) {
		Comision comision = this.repositorioComision.findById(asignacion.comisionId()).orElseThrow(()-> new ResourceNotFoundException("No existe esta comision."));
		Profesor docente = this.repositorioProfesor.findById(asignacion.profesorId()).orElseThrow(()-> new ResourceNotFoundException("No existe este profesor."));
		if(repositorioAsignacion.existsByProfesor_IdAndComision_Id(asignacion.profesorId(), asignacion.comisionId()))
			throw new DuplicatedResourceException("La asignacion ya existe.");
		
		AsignacionDocente nuevo = new AsignacionDocente();
		nuevo.setCargo(asignacion.cargo());
		nuevo.setProfesor(docente);
		nuevo.setComision(comision);
		nuevo = repositorioAsignacion.save(nuevo);
		return asignacionMapper.toResponseDTO(nuevo);
	}

	
}
