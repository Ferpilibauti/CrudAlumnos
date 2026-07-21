package com.bauti.Servicios;

import java.util.Optional;

import com.bauti.Entidades.Materia;

public interface MateriaService {
	Iterable<Materia> obtenerMaterias();
	
	Optional<Materia> obtenerMateriaPorId(Integer id);
	
	boolean existePorIdMateria(Integer id);
	
	Materia salvarMateria(Integer codigo, String nombre, Integer cargaHoraria);
	
	Materia actualizacionParcialMateria(Integer id, Materia materia);
	
	void borrarMateria(Integer id);
}