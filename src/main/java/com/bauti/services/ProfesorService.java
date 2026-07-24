package com.bauti.services;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.dtos.profesor.ProfesorRequestDto;
import com.bauti.dtos.profesor.ProfesorResponseDto;


public interface ProfesorService {
	
	Page<ProfesorResponseDto> obtenerProfesores(Pageable pageable);
	
	ProfesorResponseDto obtenerProfesorPorId(Integer id);
	
	boolean existePorIdProfesor(Integer id);
	
	ProfesorResponseDto registrarProfesor(ProfesorRequestDto profesor);
	
	ProfesorResponseDto actualizacionParcialProfesor(Integer id, ProfesorRequestDto profesor);
	
	ProfesorResponseDto borrarProfesor(Integer id); 
}

