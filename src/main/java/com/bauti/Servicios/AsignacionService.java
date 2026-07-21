package com.bauti.Servicios;

import com.bauti.Entidades.AsignacionDocente;
import com.bauti.Entidades.Comision;

public interface AsignacionService {
	
	Iterable<AsignacionDocente> obtenerAsignacionesPorDocente(Integer idProfesor);
	
	Iterable<AsignacionDocente> obtenerAsignacionesPorComision(Integer idComision);
	
	AsignacionDocente obtenerAsignacionPorId(Integer id);
	
	AsignacionDocente registrarAsignacion(Integer idProfesor, Integer idComision, String cargo);
	
	public AsignacionDocente actualizacionParcialAsignacion(Integer id, Comision comision);
	
	public AsignacionDocente borrarAsignacion(Integer id);
}