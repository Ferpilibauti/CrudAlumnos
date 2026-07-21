package com.bauti.Servicios.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.bauti.Entidades.Comision;
import com.bauti.Entidades.Materia;
import com.bauti.Repositorios.ComisionRepository;
import com.bauti.Repositorios.MateriaRepository;
import com.bauti.Servicios.ComisionService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class ComisionServiceImpl implements ComisionService{

	@Autowired
	private ComisionRepository repositorioComision;
	@Autowired
	private MateriaRepository repositorioMateria;
	
	@Override
	/// Falta Asignacion Docente
	public Comision registrarComision(Integer idMateria, String cicloLectivo, Integer codigoHorarioComision) {
		if(cicloLectivo == null || cicloLectivo.trim().isEmpty()|| codigoHorarioComision == null) {
			throw new IllegalArgumentException("Enviar valores validos.");
		}
		Materia materia = repositorioMateria.findById(idMateria)
									.orElseThrow(() -> new RuntimeException("La materia con id: " + idMateria + " no existe."));
		if(repositorioComision.existsByMateria_IdAndCicloLectivoAndCodigoHorarioComision(idMateria, cicloLectivo, codigoHorarioComision)) {
			throw new RuntimeException("Ya existe la comision de la materia: " + idMateria + "con cicloLectivo: " + cicloLectivo + "y codigoHorario: " + codigoHorarioComision);
		}
		Comision nueva = new Comision();
		nueva.setMateria(materia);
        nueva.setCicloLectivo(cicloLectivo);
        nueva.setCodigoHorarioComision(codigoHorarioComision);
        // Asignacion Docente
		return repositorioComision.save(nueva);
	}


	@Override
	public Page<Comision> obtenerComisionesMateria(Integer idMateria, Pageable pageable) {
		
		List<String> camposPermitidos = List.of("id", "notaFinal", "estado", "alumno.id", "comision.id", "comision.cicloLectivo", "alumno.nYAp");
	    PaginacionUtil.chequearParametros(pageable, camposPermitidos);
	    
		Page<Comision> comisiones = repositorioComision.findAllByMateria_Id(idMateria, pageable);
		return comisiones;
	}

	@Override
	public Comision obtenerComisionMateria(Integer idComision, Integer idMateria) {
		return repositorioComision.findByIdAndMateria_Id(idComision, idMateria)
				.orElseThrow(() -> new RuntimeException("La comision no existe."));
	}

	//BUG Que pasa si la materia nueva no existe? buscarla antes de ingresar datos
	@Override
	public Comision actualizacionParcialComision(Integer id, Comision comision) {
		comision.setId(id);
		
		return repositorioComision.findById(id).map(comisionExistente -> {
			Optional.ofNullable(comision.getCicloLectivo()).ifPresent(comisionExistente::setCicloLectivo);
			Optional.ofNullable(comision.getCodigoHorarioComision()).ifPresent(comisionExistente::setCodigoHorarioComision);
			Optional.ofNullable(comision.getMateria()).ifPresent(comisionExistente::setMateria);
			return repositorioComision.save(comisionExistente);
		}).orElseThrow(() -> new RuntimeException("No existe esta comision."));
	}

	@Override
	public Comision borrarComision(Integer id) {
		Comision borrable = repositorioComision.findById(id)
				.orElseThrow(() -> new RuntimeException("La comision no existe."));
		repositorioComision.deleteById(id);
		return borrable;
	}
}
