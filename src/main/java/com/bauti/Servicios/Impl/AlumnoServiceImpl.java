package com.bauti.Servicios.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bauti.Entidades.Alumno;
import com.bauti.Entidades.Inscripcion;
import com.bauti.Repositorios.AlumnoRepository;
import com.bauti.Servicios.AlumnoService;
import com.bauti.utilities.PaginacionUtil;

@Service
public class AlumnoServiceImpl implements AlumnoService {
	private AlumnoRepository repositorio;

	public AlumnoServiceImpl(AlumnoRepository repositorio) {
		this.repositorio = repositorio;
	}

	public Page<Alumno> obtenerAlumnos(Pageable pageable) {
		List<String> camposPermitidos = List.of("id", "nYAp", "historiaAcademica.id", "universidad");
	    PaginacionUtil.chequearParametros(pageable, camposPermitidos);
		Page<Alumno> alumnos = repositorio.findAll(pageable);
		return alumnos;
	}

	@Override
	public Optional<Alumno> obtenerAlumnoPorId(Integer id) {
		return repositorio.findById(id);
	}

	public boolean existePorIdAlumno(Integer id) {
		return this.repositorio.existsById(id);
	}

	@Override
	public void borrarAlumno(Integer id) {
		repositorio.deleteById(id);
	}

	@Override
	public Alumno registrarAlumno(String nYAp, String universidad) {
		if(nYAp == null || nYAp.trim().isEmpty() || universidad == null || universidad.trim().isEmpty()) {
			throw new RuntimeException("Ingrese valores validos.");
		}
		Alumno nuevo = new Alumno();
		nuevo.setHistoriaAcademica(new ArrayList<Inscripcion>());
		nuevo.setNYAp(nYAp);
		nuevo.setUniversidad(universidad);
		return repositorio.save(nuevo);
	}

	@Override
	public Alumno actualizacionParcialAlumno(Integer id, Alumno alumno) {
		alumno.setId(id);
		
		return repositorio.findById(id).map(alumnoExistente -> {
			Optional.ofNullable(alumno.getHistoriaAcademica()).ifPresent(alumnoExistente::setHistoriaAcademica);
			Optional.ofNullable(alumno.getNYAp()).ifPresent(alumnoExistente::setNYAp);
			Optional.ofNullable(alumno.getUniversidad()).ifPresent(alumnoExistente::setUniversidad);
			return repositorio.save(alumnoExistente);
		}).orElseThrow(() -> new RuntimeException("No existe este Alumno"));
	}

	@Override
	public List<Inscripcion> obtenerMateriasPorId(Integer id) {
		return this.repositorio.findById(id).map(alumnoExistente -> {
			return alumnoExistente.getHistoriaAcademica();
		}).orElseThrow(() -> new RuntimeException("No existe este Alumno"));
	}
}
