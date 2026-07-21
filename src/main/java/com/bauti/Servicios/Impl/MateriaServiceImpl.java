package com.bauti.Servicios.Impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bauti.Entidades.Materia;
import com.bauti.Repositorios.MateriaRepository;
import com.bauti.Servicios.MateriaService;


@Service
public class MateriaServiceImpl implements MateriaService{

	private MateriaRepository repositorio;
	
	public MateriaServiceImpl(MateriaRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Iterable<Materia> obtenerMaterias() {
		return repositorio.findAll();
	}

	@Override
	public Optional<Materia> obtenerMateriaPorId(Integer id) {
		return repositorio.findById(id);
	}

	@Override
	public boolean existePorIdMateria(Integer id) {
		return repositorio.existsById(id);
	}

	@Override
	public Materia salvarMateria(Integer codigo, String nombre, Integer cargaHoraria) {
		if(codigo < 0 || nombre.trim().isEmpty() || nombre == null || cargaHoraria < 0 || cargaHoraria > 8) {
			throw new RuntimeException("Los valores enviados son invalidos.");
		}
		if(repositorio.existsByCodigo(codigo)) {
			throw new RuntimeException("El codigo ya existe.");
		}
		Materia nueva = new Materia();
		nueva.setCargaHoraria(cargaHoraria);
		nueva.setCodigo(codigo);
		nueva.setNombre(nombre);
		
		return repositorio.save(nueva);
	}

	@Override
	public Materia actualizacionParcialMateria(Integer id, Materia materia) {
		materia.setId(id);
		return repositorio.findById(id).map(materiaExistente -> {
			Optional.ofNullable(materia.getCargaHoraria()).ifPresent(materiaExistente::setCargaHoraria);
			Optional.ofNullable(materia.getCodigo()).ifPresent(materiaExistente::setCodigo);
			Optional.ofNullable(materia.getNombre()).ifPresent(materiaExistente::setNombre);
			return repositorio.save(materiaExistente);
		}).orElseThrow(() -> new RuntimeException("No existe esta Materia"));
	}

	@Override
	public void borrarMateria(Integer id) {
		repositorio.deleteById(id);
	}

}
