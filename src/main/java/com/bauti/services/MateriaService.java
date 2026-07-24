package com.bauti.services;

import java.util.List;

import com.bauti.dtos.materia.MateriaRequestDto;
import com.bauti.dtos.materia.MateriaResponseDto;

public interface MateriaService {
	List<MateriaResponseDto> obtenerMaterias();
	
	MateriaResponseDto obtenerMateriaPorId(Integer id);
	
	boolean existePorIdMateria(Integer id);
	
	MateriaResponseDto salvarMateria(MateriaRequestDto materia);
	
	MateriaResponseDto actualizacionParcialMateria(Integer id, MateriaRequestDto materia);
	
	void borrarMateria(Integer id);
}