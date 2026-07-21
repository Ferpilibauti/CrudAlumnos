package com.bauti.Servicios.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bauti.Entidades.AsignacionDocente;
import com.bauti.Entidades.Comision;
import com.bauti.Entidades.Profesor;
import com.bauti.Repositorios.AsignacionRepository;
import com.bauti.Repositorios.ComisionRepository;
import com.bauti.Repositorios.ProfesorRepository;
import com.bauti.Servicios.AsignacionService;

import jakarta.transaction.Transactional;

@Service
public class AsignacionServiceImpl implements AsignacionService{

	@Autowired
	private AsignacionRepository repositorioAsignacion;
	@Autowired
	private ProfesorRepository repositorioProfesor;
	@Autowired
	private ComisionRepository repositorioComision;
	
	
	@Override
	public Iterable<AsignacionDocente> obtenerAsignacionesPorDocente(Integer idProfesor) {
		return repositorioAsignacion.findAllByProfesor_Id(idProfesor);
	}

	@Override
	public Iterable<AsignacionDocente> obtenerAsignacionesPorComision(Integer idComision) {
		return repositorioAsignacion.findAllByComision_Id(idComision);
	}

	@Override
	public AsignacionDocente obtenerAsignacionPorId(Integer id) {
		return repositorioAsignacion.findById(id)
								.orElseThrow(() -> new RuntimeException("No existe Asignacion con ese Id."));
	}

	//BUG Que pasa si el dato externo (profesor o comision) nuevo no existe? buscarla antes de ingresar datos
	@Override
	@Transactional
	public AsignacionDocente actualizacionParcialAsignacion(Integer id, Comision comision) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional
	public AsignacionDocente borrarAsignacion(Integer id) {
		AsignacionDocente asignacion = this.repositorioAsignacion.findById(id).orElseThrow(()-> new RuntimeException("No existe esta asignacion."));
		repositorioAsignacion.deleteById(id);
		return asignacion;
	}

	@Override
	@Transactional
	public AsignacionDocente registrarAsignacion(Integer idProfesor, Integer idComision, String cargo) {
		if(cargo.trim().isEmpty() || cargo == null)
			throw new RuntimeException("El cargo esta vacio");
		Comision comision = this.repositorioComision.findById(idComision).orElseThrow(()-> new RuntimeException("No existe esta comision."));
		Profesor docente = this.repositorioProfesor.findById(idProfesor).orElseThrow(()-> new RuntimeException("No existe este profesor."));
		if(repositorioAsignacion.existsByProfesor_IdAndComision_Id(idProfesor, idComision))
			throw new RuntimeException("La asignacion ya existe.");
		
		AsignacionDocente nuevo = new AsignacionDocente();
		nuevo.setCargo(cargo);
		nuevo.setProfesor(docente);
		nuevo.setComision(comision);
		nuevo = repositorioAsignacion.save(nuevo);
		return nuevo;
	}

	
}
