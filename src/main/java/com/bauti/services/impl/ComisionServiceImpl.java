package com.bauti.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bauti.dtos.comision.ComisionRequestDto;
import com.bauti.dtos.comision.ComisionResponseDto;
import com.bauti.entities.Comision;
import com.bauti.entities.Materia;
import com.bauti.exceptions.DuplicatedResourceException;
import com.bauti.exceptions.ResourceNotFoundException;
import com.bauti.mappers.ComisionMapper;
import com.bauti.repositories.ComisionRepository;
import com.bauti.repositories.MateriaRepository;
import com.bauti.services.ComisionService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class ComisionServiceImpl implements ComisionService{

	private ComisionRepository repositorioComision;
	private MateriaRepository repositorioMateria;
	private ComisionMapper comisionMapper;
	
	public ComisionServiceImpl(ComisionRepository repositorioComision, MateriaRepository repositorioMateria,
			ComisionMapper comisionMapper) {
		super();
		this.repositorioComision = repositorioComision;
		this.repositorioMateria = repositorioMateria;
		this.comisionMapper = comisionMapper;
	}


	@Override
	/// Falta Asignacion Docente
	@Transactional
	public ComisionResponseDto registrarComision(ComisionRequestDto comision) {
		Materia materia = repositorioMateria.findById(comision.materiaId())
									.orElseThrow(() -> new ResourceNotFoundException("La materia con id: " + comision.materiaId() + " no existe."));
		if(repositorioComision.existsByMateria_IdAndCicloLectivoAndCodigoHorarioComision(comision.materiaId(), comision.cicloLectivo(), comision.codigoHorarioComision())) {
			throw new DuplicatedResourceException("Ya existe la comision de la materia: " + comision.materiaId() + "con cicloLectivo: " + comision.cicloLectivo() + "y codigoHorario: " + comision.codigoHorarioComision());
		}
		Comision nueva = new Comision();
		nueva.setMateria(materia);
        nueva.setCicloLectivo(comision.cicloLectivo());
        nueva.setCodigoHorarioComision(comision.codigoHorarioComision());
        // Asignacion Docente
		return comisionMapper.toResponseDTO(repositorioComision.save(nueva));
	}


	@Override
	public Page<ComisionResponseDto> obtenerComisionesMateria(Integer idMateria, Pageable pageable) {
		
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
	    PaginacionUtil.chequearParametros(pageable, camposPermitidos);
	    
		Page<ComisionResponseDto> comisiones = repositorioComision.findAllByMateria_Id(idMateria, pageable).map(comision -> comisionMapper.toResponseDTO(comision));
		return comisiones;
	}

	@Override
	public ComisionResponseDto obtenerComisionMateria(Integer idComision, Integer idMateria) {
		return comisionMapper.toResponseDTO(repositorioComision.findByIdAndMateria_Id(idComision, idMateria)
				.orElseThrow(() -> new ResourceNotFoundException("La comision no existe.")));
	}

	@Override
	@Transactional
	public ComisionResponseDto actualizacionParcialComision(Integer id, ComisionRequestDto comision) {
		return repositorioComision.findById(id).map(comisionExistente -> {
			Optional.ofNullable(comision.cicloLectivo()).ifPresent(comisionExistente::setCicloLectivo);
			Optional.ofNullable(comision.codigoHorarioComision()).ifPresent(comisionExistente::setCodigoHorarioComision);
			Optional.ofNullable(comision.materiaId())
				.map(idMateria -> repositorioMateria.findById(idMateria)
						.orElseThrow(() -> new ResourceNotFoundException("La materia indicada no existe.")))
				.ifPresent(comisionExistente::setMateria);
			return comisionMapper.toResponseDTO(repositorioComision.save(comisionExistente));
			
		}).orElseThrow(() -> new ResourceNotFoundException("No existe esta Comisión con el ID indicado."));
	}

	@Override
	@Transactional
	public ComisionResponseDto borrarComision(Integer id) {
		Comision borrable = repositorioComision.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("La comision no existe."));
		repositorioComision.deleteById(id);
		return comisionMapper.toResponseDTO(borrable);
	}
}
