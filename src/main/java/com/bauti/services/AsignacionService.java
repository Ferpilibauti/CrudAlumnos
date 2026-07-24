package com.bauti.services;

import java.util.List;

import com.bauti.dtos.asignacion.AsignacionRequestDto;
import com.bauti.dtos.asignacion.AsignacionResponseDto;
import com.bauti.dtos.comision.ComisionRequestDto;

public interface AsignacionService {
	
	List<AsignacionResponseDto> obtenerAsignacionesPorDocente(Integer idProfesor);
	
	List<AsignacionResponseDto> obtenerAsignacionesPorComision(Integer idComision);
	
	AsignacionResponseDto obtenerAsignacionPorId(Integer id);
	
	AsignacionResponseDto registrarAsignacion(AsignacionRequestDto asignacion);
	
	AsignacionResponseDto actualizacionParcialAsignacion(Integer id, ComisionRequestDto comision);
	
	AsignacionResponseDto borrarAsignacion(Integer id);
}