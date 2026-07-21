package com.bauti.Servicios.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bauti.Entidades.AsignacionDocente;
import com.bauti.Entidades.Profesor;
import com.bauti.Repositorios.ProfesorRepository;
import com.bauti.Servicios.ProfesorService;
import com.bauti.utilities.PaginacionUtil;

import jakarta.transaction.Transactional;

@Service
public class ProfesorServiceImpl implements ProfesorService{

	@Autowired
	private ProfesorRepository repositorioProfesor;
	@Override
	public Page<Profesor> obtenerProfesores(Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "nYAp", "legajo");
		PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		
		Page<Profesor> profesores = repositorioProfesor.findAll(pageable);
		return profesores;
	}

	@Override
	public Profesor obtenerProfesorPorId(Integer id) {
		return repositorioProfesor.findById(id).orElseThrow(() -> new RuntimeException("Este profesor no existe."));
	}

	@Override
	public boolean existePorIdProfesor(Integer id) {
		return repositorioProfesor.existsById(id);
	}

	@Override
	@Transactional
	public Profesor actualizacionParcialProfesor(Integer id, Profesor profesor) {
		return null;
	}

	@Override
	@Transactional
	public Profesor borrarProfesor(Integer id) {
		Profesor aux = repositorioProfesor.findById(id)
							.orElseThrow(() -> new RuntimeException("El profesor no existe."));
		repositorioProfesor.deleteById(id);
		return aux;
	}

	@Override
	@Transactional
	public Profesor registrarProfesor(String nYAp, String legajo) {
		if(repositorioProfesor.existsByLegajo(legajo))
			throw new RuntimeException("Ya existe un profesor con este legajo.");
		Profesor nuevo = new Profesor();
		
		nuevo.setLegajo(legajo);
		nuevo.setnYAp(nYAp);
		nuevo.setAsignaciones(new ArrayList<AsignacionDocente>());
		
		nuevo = repositorioProfesor.save(nuevo);
		return nuevo;
	}

}
