package com.bauti.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.dtos.comision.ComisionResponseDto;
import com.bauti.dtos.comision.ComisionRequestDto;


public interface ComisionService {
	
	public ComisionResponseDto registrarComision(ComisionRequestDto comision);
	
	public Page<ComisionResponseDto> obtenerComisionesMateria(Integer idMateria, Pageable pageable);
	
	public ComisionResponseDto obtenerComisionMateria(Integer idComision, Integer idMateria);
	
	public ComisionResponseDto actualizacionParcialComision(Integer id, ComisionRequestDto comision);
	
	public ComisionResponseDto borrarComision(Integer id);
}